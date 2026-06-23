package app.data;

/**
 * Kelas entitas untuk merepresentasikan jenis Layanan yang tersedia.
 */
public class Layanan {
    private int idLayanan;
    private String namaLayanan;
    private double hargaPerKg;

    /**
     * Constructor untuk membuat objek Layanan baru.
     * 
     * @param idLayanan   ID unik layanan.
     * @param namaLayanan Nama layanan (e.g., "Cuci Setrika").
     * @param hargaPerKg  Harga layanan per kilogram.
     */
    public Layanan(int idLayanan, String namaLayanan, double hargaPerKg) {
        this.idLayanan = idLayanan;
        this.namaLayanan = namaLayanan;
        this.hargaPerKg = hargaPerKg;
    }

    // Getter dan Setter
    public int getIdLayanan() {
        return idLayanan;
    }

    public void setIdLayanan(int idLayanan) {
        this.idLayanan = idLayanan;
    }

    public String getNamaLayanan() {
        return namaLayanan;
    }

    public void setNamaLayanan(String namaLayanan) {
        this.namaLayanan = namaLayanan;
    }

    public double getHargaPerKg() {
        return hargaPerKg;
    }

    public void setHargaPerKg(double hargaPerKg) {
        this.hargaPerKg = hargaPerKg;
    }

    /**
     * Representasi String dari objek Layanan.
     * 
     * @return String berisi detail layanan.
     */
    @Override
    public String toString() {
        return "ID: " + idLayanan + ", Layanan: " + namaLayanan + ", Harga/kg: Rp" + String.format("%,.0f", hargaPerKg);
    }
}