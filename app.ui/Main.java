package app.ui;

/**
 * Kelas utama (entry point) dari aplikasi.
 * Tugasnya hanya untuk memulai dashboard aplikasi.
 */
public class Main {
    public static void main(String[] args) {
        Dashboard dashboard = new Dashboard();
        dashboard.run();
    }
}