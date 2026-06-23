package app.service;

import app.data.Pembayaran;
import app.data.Transaksi;
import java.util.ArrayList;
import java.util.List;

/**
 * Service untuk mengelola logika bisnis terkait Pembayaran.
 */
public class PembayaranService {
    private static final List<Pembayaran> pembayaranList = new ArrayList<>();
    private static int nextPembayaranId = 1;

    /**
     * Memproses pembayaran untuk sebuah transaksi.
     * 
     * @param transaksi        Transaksi yang akan dibayar.
     * @param jumlahBayar      Jumlah uang yang dibayarkan.
     * @param metodePembayaran Metode pembayaran (Tunai/QRIS).
     * @return String berisi pesan hasil proses pembayaran.
     */
    public String prosesPembayaran(Transaksi transaksi, double jumlahBayar, String metodePembayaran) {
        if (transaksi.getStatus().equals("Selesai")) {
            return "Transaksi ini sudah lunas.";
        }
        if (jumlahBayar < transaksi.getTotalHarga()) {
            return "Jumlah pembayaran kurang.";
        }

        Pembayaran pembayaran = new Pembayaran(nextPembayaranId++, transaksi, jumlahBayar, metodePembayaran);
        pembayaranList.add(pembayaran);

        // Ubah status transaksi menjadi Selesai setelah pembayaran berhasil
        StatusService statusService = new StatusService();
        statusService.ubahStatus(transaksi, "Selesai");

        double kembalian = jumlahBayar - transaksi.getTotalHarga();
        return "Pembayaran berhasil! Kembalian: Rp" + String.format("%,.0f", kembalian) + "\n" + cetakStruk(pembayaran);
    }

    /**
     * Menghasilkan string struk pembayaran.
     * 
     * @param pembayaran Objek pembayaran yang akan dicetak.
     * @return String format struk.
     */
    public String cetakStruk(Pembayaran pembayaran) {
        Transaksi t = pembayaran.getTransaksi();
        return "\n--- STRUK PEMBAYARAN ---\n" +
                "ID Transaksi: " + t.getIdTransaksi() + "\n" +
                "Pelanggan: " + t.getPelanggan().getNama() + "\n" +
                "Total Tagihan: Rp" + String.format("%,.0f", t.getTotalHarga()) + "\n" +
                "Jumlah Bayar: Rp" + String.format("%,.0f", pembayaran.getJumlahBayar()) + "\n" +
                "Metode: " + pembayaran.getMetodePembayaran() + "\n" +
                "Tanggal: " + pembayaran.getTanggalBayar() + "\n" +
                "------------------------";
    }

    /**
     * Menampilkan semua data pembayaran.
     * 
     * @return List dari semua objek Pembayaran.
     */
    public List<Pembayaran> tampilkanPembayaran() {
        return new ArrayList<>(pembayaranList);
    }
}