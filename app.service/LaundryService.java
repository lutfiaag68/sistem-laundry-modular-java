package app.service;

import app.data.Layanan;
import app.data.Pelanggan;
import app.data.Transaksi;
import java.util.ArrayList;
import java.util.List;

/**
 * Service untuk mengelola logika bisnis terkait Transaksi, Pelanggan, dan
 * Layanan.
 */
public class LaundryService {
    // Simulasi database menggunakan ArrayList
    private static final List<Transaksi> transaksiList = new ArrayList<>();
    private static final List<Pelanggan> pelangganList = new ArrayList<>();
    private static final List<Layanan> layananList = new ArrayList<>();

    private static int nextTransaksiId = 1;
    private static int nextPelangganId = 1;
    private static int nextLayananId = 1;

    // --- Manajemen Pelanggan ---
    public Pelanggan tambahPelanggan(String nama, String alamat, String noHp) {
        Pelanggan pelanggan = new Pelanggan(nextPelangganId++, nama, alamat, noHp);
        pelangganList.add(pelanggan);
        return pelanggan;
    }

    public List<Pelanggan> getAllPelanggan() {
        return new ArrayList<>(pelangganList);
    }

    public Pelanggan getPelangganById(int id) {
        for (Pelanggan p : pelangganList) {
            if (p.getIdPelanggan() == id)
                return p;
        }
        return null;
    }

    // --- Manajemen Layanan ---
    public Layanan tambahLayanan(String nama, double harga) {
        Layanan layanan = new Layanan(nextLayananId++, nama, harga);
        layananList.add(layanan);
        return layanan;
    }

    public List<Layanan> getAllLayanan() {
        return new ArrayList<>(layananList);
    }

    public Layanan getLayananById(int id) {
        for (Layanan l : layananList) {
            if (l.getIdLayanan() == id)
                return l;
        }
        return null;
    }

    // --- Manajemen Transaksi ---
    public Transaksi tambahTransaksi(Pelanggan pelanggan, Layanan layanan, double berat) {
        Transaksi transaksi = new Transaksi(nextTransaksiId++, pelanggan, layanan, berat);
        double totalHarga = hitungTotalHarga(berat, layanan);
        transaksi.setTotalHarga(totalHarga);
        transaksiList.add(transaksi);
        return transaksi;
    }

    public List<Transaksi> tampilkanTransaksi() {
        return new ArrayList<>(transaksiList);
    }

    public Transaksi getTransaksiById(int id) {
        for (Transaksi t : transaksiList) {
            if (t.getIdTransaksi() == id) {
                return t;
            }
        }
        return null;
    }

    private double hitungTotalHarga(double berat, Layanan layanan) {
        return berat * layanan.getHargaPerKg();
    }
}