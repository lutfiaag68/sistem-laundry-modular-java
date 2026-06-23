package app.data;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Kelas entitas untuk merepresentasikan detail Pembayaran sebuah transaksi.
 */
public class Pembayaran {
    private int idPembayaran;
    private Transaksi transaksi;
    private double jumlahBayar;
    private String metodePembayaran;
    private LocalDateTime tanggalBayar;

    /**
     * Constructor untuk membuat objek Pembayaran baru.
     * 
     * @param idPembayaran     ID unik pembayaran.
     * @param transaksi        Objek transaksi yang dibayar.
     * @param jumlahBayar      Jumlah uang yang dibayarkan.
     * @param metodePembayaran Metode pembayaran (e.g., "Tunai", "QRIS").
     */
    public Pembayaran(int idPembayaran, Transaksi transaksi, double jumlahBayar, String metodePembayaran) {
        this.idPembayaran = idPembayaran;
        this.transaksi = transaksi;
        this.jumlahBayar = jumlahBayar;
        this.metodePembayaran = metodePembayaran;
        this.tanggalBayar = LocalDateTime.now(); // Waktu saat ini
    }

    // Getter dan Setter
    public int getIdPembayaran() {
        return idPembayaran;
    }

    public void setIdPembayaran(int idPembayaran) {
        this.idPembayaran = idPembayaran;
    }

    public Transaksi getTransaksi() {
        return transaksi;
    }

    public void setTransaksi(Transaksi transaksi) {
        this.transaksi = transaksi;
    }

    public double getJumlahBayar() {
        return jumlahBayar;
    }

    public void setJumlahBayar(double jumlahBayar) {
        this.jumlahBayar = jumlahBayar;
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }

    public void setMetodePembayaran(String metodePembayaran) {
        this.metodePembayaran = metodePembayaran;
    }

    public LocalDateTime getTanggalBayar() {
        return tanggalBayar;
    }

    public void setTanggalBayar(LocalDateTime tanggalBayar) {
        this.tanggalBayar = tanggalBayar;
    }

    /**
     * Representasi String dari objek Pembayaran.
     * 
     * @return String berisi detail pembayaran.
     */
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return "ID Pembayaran: " + idPembayaran +
                "\n  ID Transaksi: " + transaksi.getIdTransaksi() +
                "\n  Jumlah Bayar: Rp" + String.format("%,.0f", jumlahBayar) +
                "\n  Metode: " + metodePembayaran +
                "\n  Tanggal: " + tanggalBayar.format(formatter);
    }
}