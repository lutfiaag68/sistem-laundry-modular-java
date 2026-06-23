package app.ui;

import app.data.Layanan;
import app.data.Pelanggan;
import app.data.Transaksi;
import app.service.LaundryService;
import app.service.PembayaranService;
import app.service.StatusService;

import java.util.List;
import java.util.Scanner;

/**
 * Kelas yang menangani semua interaksi dengan pengguna melalui console.
 * Bertindak sebagai "wajah" dari aplikasi.
 */
public class Dashboard {
    private final Scanner scanner;
    private final LaundryService laundryService;
    private final PembayaranService pembayaranService;
    private final StatusService statusService;

    public Dashboard() {
        this.scanner = new Scanner(System.in);
        this.laundryService = new LaundryService();
        this.pembayaranService = new PembayaranService();
        this.statusService = new StatusService();
    }

    /**
     * Menjalankan loop utama aplikasi.
     */
    public void run() {
        // Inisialisasi data awal untuk demo
        laundryService.tambahLayanan("Cuci Setrika", 7000);
        laundryService.tambahLayanan("Cuci Kering", 5000);
        laundryService.tambahLayanan("Setrika Saja", 4000);

        boolean isRunning = true;
        while (isRunning) {
            tampilkanMenuUtama();
            System.out.print("Pilih menu: ");
            int pilihan = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (pilihan) {
                case 1:
                    handleTambahPelanggan();
                    break;
                case 2:
                    handleTambahLayanan();
                    break;
                case 3:
                    handleInputTransaksi();
                    break;
                case 4:
                    handleUpdateStatus();
                    break;
                case 5:
                    handlePembayaran();
                    break;
                case 6:
                    handleTampilkanData();
                    break;
                case 7:
                    isRunning = false;
                    System.out.println("Terima kasih telah menggunakan aplikasi.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
        scanner.close();
    }

    private void tampilkanMenuUtama() {
        System.out.println("\n=== SISTEM MANAJEMEN LAUNDRY ===");
        System.out.println("1. Tambah Pelanggan");
        System.out.println("2. Tambah Layanan");
        System.out.println("3. Input Transaksi");
        System.out.println("4. Update Status Laundry");
        System.out.println("5. Pembayaran");
        System.out.println("6. Tampilkan Data");
        System.out.println("7. Keluar");
    }

    private void handleTambahPelanggan() {
        System.out.println("\n--- Tambah Pelanggan ---");
        System.out.print("Nama: ");
        String nama = scanner.nextLine();
        System.out.print("Alamat: ");
        String alamat = scanner.nextLine();
        System.out.print("No HP: ");
        String noHp = scanner.nextLine();

        laundryService.tambahPelanggan(nama, alamat, noHp);
        System.out.println("Pelanggan berhasil ditambahkan!");
    }

    private void handleTambahLayanan() {
        System.out.println("\n--- Tambah Layanan ---");
        System.out.print("Nama Layanan: ");
        String nama = scanner.nextLine();
        System.out.print("Harga per Kg: ");
        double harga = scanner.nextDouble();
        scanner.nextLine();

        laundryService.tambahLayanan(nama, harga);
        System.out.println("Layanan berhasil ditambahkan!");
    }

    private void handleInputTransaksi() {
        System.out.println("\n--- Input Transaksi ---");
        List<Pelanggan> pelangganList = laundryService.getAllPelanggan();
        List<Layanan> layananList = laundryService.getAllLayanan();

        if (pelangganList.isEmpty() || layananList.isEmpty()) {
            System.out.println("Data Pelanggan atau Layanan masih kosong. Silakan tambahkan terlebih dahulu.");
            return;
        }

        System.out.println("Pilih Pelanggan:");
        pelangganList.forEach(p -> System.out.println(p)); // Perbaikan: Menggunakan lambda
        System.out.print("ID Pelanggan: ");
        int idPelanggan = scanner.nextInt();
        Pelanggan pelanggan = laundryService.getPelangganById(idPelanggan);

        System.out.println("\nPilih Layanan:");
        layananList.forEach(l -> System.out.println(l)); // Perbaikan: Menggunakan lambda
        System.out.print("ID Layanan: ");
        int idLayanan = scanner.nextInt();
        Layanan layanan = laundryService.getLayananById(idLayanan);

        System.out.print("Berat Cucian (kg): ");
        double berat = scanner.nextDouble();
        scanner.nextLine();

        if (pelanggan != null && layanan != null) {
            Transaksi transaksi = laundryService.tambahTransaksi(pelanggan, layanan, berat);
            System.out.println("Transaksi berhasil ditambahkan!");
            System.out.println(transaksi);
        } else {
            System.out.println("ID Pelanggan atau Layanan tidak ditemukan.");
        }
    }

    private void handleUpdateStatus() {
        System.out.println("\n--- Update Status Laundry ---");
        System.out.print("Masukkan ID Transaksi: ");
        int idTransaksi = scanner.nextInt();
        scanner.nextLine();
        Transaksi transaksi = laundryService.getTransaksiById(idTransaksi);

        if (transaksi != null) {
            System.out.println("Status saat ini: " + transaksi.getStatus());
            System.out.println("Pilih status baru:");
            for (int i = 0; i < StatusService.DAFTAR_STATUS.length; i++) {
                System.out.println((i + 1) + ". " + StatusService.DAFTAR_STATUS[i]);
            }
            System.out.print("Pilihan: ");
            int pilihanStatus = scanner.nextInt();
            scanner.nextLine();

            if (pilihanStatus > 0 && pilihanStatus <= StatusService.DAFTAR_STATUS.length) {
                String statusBaru = StatusService.DAFTAR_STATUS[pilihanStatus - 1];
                statusService.ubahStatus(transaksi, statusBaru);
                System.out.println("Status berhasil diubah menjadi: " + statusBaru);
            } else {
                System.out.println("Pilihan status tidak valid.");
            }
        } else {
            System.out.println("Transaksi tidak ditemukan.");
        }
    }

    private void handlePembayaran() {
        System.out.println("\n--- Pembayaran ---");
        System.out.print("Masukkan ID Transaksi: ");
        int idTransaksi = scanner.nextInt();
        scanner.nextLine();
        Transaksi transaksi = laundryService.getTransaksiById(idTransaksi);

        if (transaksi != null) {
            System.out.println("Total Tagihan: Rp" + String.format("%,.0f", transaksi.getTotalHarga()));
            System.out.print("Metode Pembayaran (1. Tunai, 2. QRIS): ");
            int metodePilihan = scanner.nextInt();
            String metode = (metodePilihan == 2) ? "QRIS" : "Tunai";
            System.out.print("Jumlah Bayar: Rp");
            double jumlahBayar = scanner.nextDouble();
            scanner.nextLine();

            String hasil = pembayaranService.prosesPembayaran(transaksi, jumlahBayar, metode);
            System.out.println(hasil);
        } else {
            System.out.println("Transaksi tidak ditemukan.");
        }
    }

    private void handleTampilkanData() {
        System.out.println("\n--- Tampilkan Data ---");
        System.out.println("1. Data Pelanggan");
        System.out.println("2. Data Layanan");
        System.out.println("3. Data Transaksi");
        System.out.println("4. Data Pembayaran");
        System.out.print("Pilihan: ");
        int pilihan = scanner.nextInt();
        scanner.nextLine();

        switch (pilihan) {
            case 1:
                System.out.println("\n-- Data Pelanggan --");
                laundryService.getAllPelanggan().forEach(p -> System.out.println(p));
                break;
            case 2:
                System.out.println("\n-- Data Layanan --");
                laundryService.getAllLayanan().forEach(l -> System.out.println(l));
                break;
            case 3:
                System.out.println("\n-- Data Transaksi --");
                laundryService.tampilkanTransaksi().forEach(t -> System.out.println(t + "\n"));
                break;
            case 4:
                System.out.println("\n-- Data Pembayaran --");
                pembayaranService.tampilkanPembayaran().forEach(p -> System.out.println(p + "\n"));
                break;
            default:
                System.out.println("Pilihan tidak valid.");
        }
    }
}