package app.ui;

import java.util.Scanner;
import app.data.Pelanggan;
import app.service.LaundryService;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        LaundryService service = new LaundryService();

        int pilih;

        do {

            System.out.println("\n=== SISTEM LAUNDRY ===");
            System.out.println("1. Tambah Data Laundry");
            System.out.println("2. Lihat Data Laundry");
            System.out.println("3. Keluar");
            System.out.print("Pilih Menu : ");
            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {

                case 1:

                    System.out.print("Nama Pelanggan : ");
                    String nama = input.nextLine();

                    System.out.print("Berat Cucian (kg) : ");
                    double berat = input.nextDouble();
                    input.nextLine();

                    Pelanggan pelanggan =
                            new Pelanggan(nama, berat);

                    service.tambahLaundry(pelanggan);

                    System.out.println("Data berhasil ditambahkan!");
                    break;

                case 2:

                    service.tampilkanLaundry();
                    break;

                case 3:

                    System.out.println("Terima kasih.");
                    break;

                default:

                    System.out.println("Menu tidak tersedia!");
            }

        } while (pilih != 3);

        input.close();
    }
}