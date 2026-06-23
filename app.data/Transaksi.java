package app.data;

/**
 * Kelas entitas untuk merepresentasikan Transaksi laundry.
 * Menghubungkan Pelanggan, Layanan, dan detail transaksi.
 */
public class Transaksi {
    private int idTransaksi;
    private Pelanggan pelanggan;
    private Layanan layanan;
    private double berat;
    private double totalHarga;
    private String status;

    /**
     * Constructor untuk membuat objek Transaksi baru.
     * 
     * @param idTransaksi ID unik transaksi.
     * @param pelanggan   Objek pelanggan yang melakukan transaksi.
     * @param layanan     Objek layanan yang dipilih.
     * @param berat       Berat cucian dalam kg.
     */
    public Transaksi(int idTransaksi, Pelanggan pelanggan, Layanan layanan, double berat) {
        this.idTransaksi = idTransaksi;
        this.pelanggan = pelanggan;
        this.layanan = layanan;
        this.berat = berat;
        this.status = "Diterima"; // Status awal
    }

    // Getter dan Setter
    public int getIdTransaksi() {
        return idTransaksi;
    }

    public void setIdTransaksi(int idTransaksi) {
        this.idTransaksi = idTransaksi;
    }

    public Pelanggan getPelanggan() {
        return pelanggan;
    }

    public void setPelanggan(Pelanggan pelanggan) {
        this.pelanggan = pelanggan;
    }

    public Layanan getLayanan() {
        return layanan;
    }

    public void setLayanan(Layanan layanan) {
        this.layanan = layanan;
    }

    public double getBerat() {
        return berat;
    }

    public void setBerat(double berat) {
        this.berat = berat;
    }

    public double getTotalHarga() {
        return totalHarga;
    }

    public void setTotalHarga(double totalHarga) {
        this.totalHarga = totalHarga;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Representasi String dari objek Transaksi.
     * 
     * @return String berisi detail transaksi.
     */
    @Override
    public String toString() {
        return "ID Transaksi: " + idTransaksi +
                "\n  Pelanggan: " + pelanggan.getNama() +
                "\n  Layanan: " + layanan.getNamaLayanan() +
                "\n  Berat: " + berat + " kg" +
                "\n  Total Harga: Rp" + String.format("%,.0f", totalHarga) +
                "\n  Status: " + status;
    }
}