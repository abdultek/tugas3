package After;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Kelas {@code Laporan} merepresentasikan laporan pengaduan masyarakat.
 * <p>
 * Kelas ini merupakan turunan dari {@link DataUmum} dan memiliki atribut tambahan berupa status laporan.
 * </p>
 *
 * @author
 * @version 1.0
 */
class Laporan extends DataUmum {
    private int status;

    /**
     * Membuat objek laporan baru.
     *
     * @param nama   nama pelapor
     * @param isi    isi laporan
     * @param status status laporan (misalnya: 0 = baru)
     */
    public Laporan(String nama, String isi, int status) {
        super(nama, isi);
        this.setStatus(status);
    }

    /**
     * Mengambil status laporan.
     *
     * @return status laporan
     */
    public int getStatus() {
        return status;
    }

    /**
     * Mengatur status laporan.
     *
     * @param status status laporan (misalnya: 0 = baru)
     */
    public void setStatus(int status) {
        this.status = status;
    }
}

/**
 * Kelas utama {@code PengaduanMasyarakat} digunakan untuk menjalankan
 * sistem pengaduan masyarakat berbasis teks sederhana.
 * <p>
 * Program ini memungkinkan pengguna untuk:
 * </p>
 * <ul>
 *   <li>Mengajukan laporan baru</li>
 *   <li>Melihat daftar laporan yang telah diajukan</li>
 *   <li>Keluar dari sistem</li>
 * </ul>
 *
 * <p>
 * Data laporan disimpan sementara dalam {@link ArrayList}
 * selama program berjalan.
 * </p>
 *
 * @author
 * @version 1.0
 */
public class PengaduanMasyarakat {

    /** Status laporan baru (default = 0). */
    public static final int BARU = 0;

    /**
     * Metode utama yang menjalankan program pengaduan masyarakat.
     *
     * @param args argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Laporan> list = new ArrayList<>();

        while (true) {
            int pilih = getPilih(sc);

            if (pilih == 1) {
                ajukanLaporan(sc, list);
            } else if (pilih == 2) {
                cekStatusLaporan(list);
            } else if (pilih == 3) {
                System.out.println("Keluar dari sistem...");
                break;
            } else {
                System.out.println("Pilihan tidak valid!");
            }
        }
        sc.close();
    }

    private static int getPilih(Scanner sc) {
        System.out.println("\n=== Sistem Pengaduan Masyarakat ===");
        System.out.println("1. Ajukan Laporan");
        System.out.println("2. Cek Daftar Laporan");
        System.out.println("3. Keluar");
        System.out.print("Pilih menu: ");
        int pilih = sc.nextInt();
        sc.nextLine(); // membersihkan newline
        return pilih;
    }

    /**
     * Menampilkan daftar laporan yang telah diajukan oleh pengguna.
     *
     * @param list daftar laporan yang tersimpan
     */
    private static void cekStatusLaporan(ArrayList<Laporan> list) {
        if (list.isEmpty()) {
            System.out.println("Belum ada laporan!");
        } else {
            System.out.println("\n=== Daftar Laporan ===");
            for (int i = 0; i < list.size(); i++) {
                Laporan lap = list.get(i);
                System.out.println("[" + i + "] Nama: " + lap.getNama() +
                        " | Isi: " + lap.getIsi() +
                        " | Status: " + lap.getStatus());
            }
        }
    }

    /**
     * Mengajukan laporan baru berdasarkan input pengguna.
     *
     * @param sc   objek Scanner untuk membaca input pengguna
     * @param list daftar laporan yang tersimpan
     */
    private static void ajukanLaporan(Scanner sc, ArrayList<Laporan> list) {
        System.out.print("Masukkan nama anda: ");
        String nama = sc.nextLine();
        System.out.print("Masukkan isi laporan: ");
        String isi = sc.nextLine();
        list.add(new Laporan(nama, isi, BARU));
        System.out.println("Laporan berhasil diajukan!");
    }

    /**
     * Menampilkan menu utama dan membaca pilihan pengguna.
     *
     * @param sc objek Scanner untuk membaca input pengguna
     * @return angka yang mewakili pilihan menu
     */
}
