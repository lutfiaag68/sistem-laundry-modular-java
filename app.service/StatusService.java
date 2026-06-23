package app.service;

import app.data.Transaksi;

/**
 * Service untuk mengelola logika bisnis terkait Status Laundry.
 */
public class StatusService {
    // Daftar status yang valid
    public static final String[] DAFTAR_STATUS = {
            "Diterima", "Dicuci", "Dikeringkan", "Disetrika", "Siap Diambil", "Selesai"
    };

    /**
     * Mengubah status sebuah transaksi.
     * 
     * @param transaksi  Transaksi yang akan diubah statusnya.
     * @param statusBaru Status baru untuk transaksi.
     * @return true jika berhasil, false jika status tidak valid.
     */
    public boolean ubahStatus(Transaksi transaksi, String statusBaru) {
        for (String statusValid : DAFTAR_STATUS) {
            if (statusValid.equalsIgnoreCase(statusBaru)) {
                transaksi.setStatus(statusBaru);
                return true;
            }
        }
        return false; // Status baru tidak valid
    }

    /**
     * Menampilkan status terkini dari sebuah transaksi.
     * 
     * @param transaksi Objek transaksi.
     * @return String berisi status transaksi.
     */
    public String tampilkanStatus(Transaksi transaksi) {
        return "Status untuk Transaksi ID " + transaksi.getIdTransaksi() + " adalah: " + transaksi.getStatus();
    }
}