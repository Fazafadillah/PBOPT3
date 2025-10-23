package PBOP3;

import java.util.Scanner;

public class Waktu {
    private int jam, menit, detik, total;

    // Constructor kosong
    public Waktu() {
        this.jam = 0;
        this.menit = 0;
        this.detik = 0;
        this.total = 0;
    }

    // Constructor dari total detik
    public Waktu(int total) {
        this.total = total;
        this.jam = total / 3600;
        int sisa = total % 3600;
        this.menit = sisa / 60;
        this.detik = sisa % 60;
    }

    // Constructor dari jam, menit, detik
    public Waktu(int jam, int menit, int detik) {
        this.jam = jam;
        this.menit = menit;
        this.detik = detik;
        this.total = totalWaktu(jam, menit, detik);
    }

    // Method hitung total detik
    public int totalWaktu(int jam, int menit, int detik) {
        return (jam * 3600) + (menit * 60) + detik;
    }

    // Method tampil
    public void tampil() {
        System.out.println("Waktu: " + jam + " jam, " + menit + " menit, " + detik + " detik");
        System.out.println("Total dalam detik: " + total);
    }

    // =========================
    // METHOD UNTUK DIPANGGIL DARI MAIN
    // =========================
    public static void run(Scanner sc) {
        System.out.println("=== Program Konversi dan Total Waktu ===");

        System.out.print("Masukkan jam: ");
        int jam = sc.nextInt();

        System.out.print("Masukkan menit: ");
        int menit = sc.nextInt();

        System.out.print("Masukkan detik: ");
        int detik = sc.nextInt();

        // Buat objek waktu berdasarkan jam, menit, detik
        Waktu waktu1 = new Waktu(jam, menit, detik);
        System.out.println("\nHasil konversi dari jam, menit, detik:");
        waktu1.tampil();

        // Input total detik dan tampilkan hasil konversinya
        System.out.print("\nMasukkan total detik untuk dikonversi ke jam: ");
        int total = sc.nextInt();
        Waktu waktu2 = new Waktu(total);

        System.out.println("\nHasil konversi dari total detik:");
        waktu2.tampil();

        sc.nextLine(); // bersihkan buffer
    }
}
