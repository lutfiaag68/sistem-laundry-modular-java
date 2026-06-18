package app.service;

import app.data.Pelanggan;
import java.util.ArrayList;

public class LaundryService {

    ArrayList<Pelanggan> data = new ArrayList<>();

    public void tambahLaundry(Pelanggan pelanggan) {
        data.add(pelanggan);
    }

    public void tampilkanLaundry() {

        if (data.isEmpty()) {
            System.out.println("Belum ada data laundry.");
            return;
        }

        System.out.println("\n=== DATA LAUNDRY ===");

        for (Pelanggan p : data) {

            double total = p.berat * 7000;

            System.out.println("Nama  : " + p.nama);
            System.out.println("Berat : " + p.berat + " Kg");
            System.out.println("Total : Rp " + total);
            System.out.println("--------------------");
        }
    }
}