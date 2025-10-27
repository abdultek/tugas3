package After;

/**
 * Kelas DataUmum berfungsi sebagai kelas dasar (superclass)
 * yang menyimpan data umum berupa nama pelapor dan isi laporan.
 * <p>
 * Kelas ini digunakan oleh kelas turunan seperti {@link Laporan}.
 * </p>
 *
 * @author
 * @version 1.0
 */
public class DataUmum {
    private String nama;
    private String isi;

    /**
     * Konstruktor untuk membuat objek DataUmum.
     *
     * @param nama nama pelapor
     * @param isi  isi laporan
     */
    public DataUmum(String nama, String isi) {
        this.setNama(nama);
        this.setIsi(isi);
    }

    /**
     * Mengambil nama pelapor.
     *
     * @return nama pelapor
     */
    public String getNama() {
        return nama;
    }

    /**
     * Mengatur nama pelapor.
     *
     * @param nama nama pelapor
     */
    public void setNama(String nama) {
        this.nama = nama;
    }

    /**
     * Mengambil isi laporan.
     *
     * @return isi laporan
     */
    public String getIsi() {
        return isi;
    }

    /**
     * Mengatur isi laporan.
     *
     * @param isi isi laporan
     */
    public void setIsi(String isi) {
        this.isi = isi;
    }
}
