
package PBOP3;

import java.io.BufferedReader;
import java.io.IOException;


public class Pembelanjaan {
    public static void run(BufferedReader br) throws IOException {
        System.out.println("== Hitung Pembelanjaan (BufferedReader) ==");
        System.out.print("Masukkan Nama Pembeli: ");
        String nama = br.readLine();
        System.out.print("Masukkan Total Belanja (angka): ");
        double totalBelanja = Double.parseDouble(br.readLine());
        System.out.print("Masukkan Diskon (%) (contoh 10 untuk 10%): ");
        double diskonPct = Double.parseDouble(br.readLine());

        double diskonRp = totalBelanja * (diskonPct / 100.0);
        double totalAfterDiscount = totalBelanja - diskonRp;

        System.out.print("Masukkan Jumlah Bayar (uang yang dibayarkan): ");
        double bayar = Double.parseDouble(br.readLine());
        double kembalian = bayar - totalAfterDiscount;

        System.out.println("\n--- Rincian Pembelanjaan ---");
        System.out.println("Nama        : " + nama);
        System.out.printf("Total Belanja: %.2f%n", totalBelanja);
        System.out.printf("Diskon (%.2f%%) : %.2f%n", diskonPct, diskonRp);
        System.out.printf("Total setelah diskon: %.2f%n", totalAfterDiscount);
        System.out.printf("Bayar       : %.2f%n", bayar);
        System.out.printf("Kembalian   : %.2f%n", kembalian < 0 ? 0.0 : kembalian);
    } 
}
