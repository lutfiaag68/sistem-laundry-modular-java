package app.data;

/**
 * Kelas entitas untuk merepresentasikan data Pelanggan.
 * Menerapkan prinsip Encapsulation dengan field private dan method public.
 */
public class Pelanggan {
    private int idPelanggan;
    private String nama;
    private String alamat;
    private String noHp;

    /**
     * Constructor untuk membuat objek Pelanggan baru.
     * 
     * @param idPelanggan ID unik pelanggan.
     * @param nama        Nama lengkap pelanggan.
     * @param alamat      Alamat pelanggan.
     * @param noHp        Nomor handphone pelanggan.
     */
    public Pelanggan(int idPelanggan, String nama, String alamat, String noHp) {
        this.idPelanggan = idPelanggan;
        this.nama = nama;
        this.alamat = alamat;
        this.noHp = noHp;
    }

    // Getter dan Setter
    public int getIdPelanggan() {
        return idPelanggan;
    }

    public void setIdPelanggan(int idPelanggan) {
        this.idPelanggan = idPelanggan;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    /**
     * Representasi String dari objek Pelanggan.
     * 
     * @return String berisi detail pelanggan.
     */
    @Override
    public String toString() {
        return "ID: " + idPelanggan + ", Nama: " + nama + ", No HP: " + noHp;
    }
}