import java.util.ArrayList;
import java.util.Scanner;

/*
1. Extract method                               : membuat fungsi menu -> tampilkanMenu(), fungsi tambah laporan -> ajukanLaporan(), cek status -> cekStatusLaporan()
2. Rename method                                : mengubah variable pilih menjadi pilihan
3. Inline variable                              : Hapus variabel laporanBaru
4. Extract Superclass                           : Buat DataUmum dan jadikan Laporan subclass-nya
5. Replace Magic Number with Symbolic Constant  : ganti angka status (0) menjadi constant
6. Encapsulate Field                            : Jadikan field (nama, isi, status) menjadi private + getter
*/

class Laporan {
    public String nama;
    public String isi;
    public int status;

    public Laporan(String nama, String isi, int status) {
        this.nama = nama;
        this.isi = isi;
        this.status = status;
    }
}

public class PengaduanMasyarakat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Laporan> list = new ArrayList<>();

        while (true) {
            System.out.println("\n=== Sistem Pengaduan Masyarakat ===");
            System.out.println("1. Ajukan Laporan");
            System.out.println("2. Cek Daftar Laporan");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            int pilih = sc.nextInt();
            sc.nextLine();

            if (pilih == 1) {
                System.out.print("Masukkan nama anda: ");
                String nama = sc.nextLine();
                System.out.print("Masukkan isi laporan: ");
                String isi = sc.nextLine();
                Laporan laporanBaru = new Laporan(nama, isi, 0);
                list.add(laporanBaru);
                System.out.println("Laporan berhasil diajukan!");
            } else if (pilih == 2) {
                if (list.isEmpty()) {
                    System.out.println("Belum ada laporan!");
                } else {
                    System.out.println("\n=== Daftar Laporan ===");
                    for (int i = 0; i < list.size(); i++) {
                        Laporan lap = list.get(i);
                        System.out.println("[" + i + "] Nama: " + lap.nama + " | Isi: " + lap.isi + " | Status: " + lap.status);
                    }
                }
            } else if (pilih == 3) {
                System.out.println("Keluar dari sistem...");
                break;
            } else {
                System.out.println("Pilihan tidak valid!");
            }
        }
        sc.close();
    }
}
