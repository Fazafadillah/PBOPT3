
package PBOP3;

import java.util.Scanner;

public class PercertakanNovel {
   public static void run(Scanner sc) {
        System.out.println("== Hitung Waktu Percetakan Novel ==");
        System.out.print("Masukkan jumlah novel yang akan dicetak: ");
        int jumlahNovel = readInt(sc);
        System.out.print("Masukkan jumlah lembar per novel: ");
        int lembarPerNovel = readInt(sc);

        long totalDetik = (long) jumlahNovel * (long) lembarPerNovel; // 1 lembar = 1 detik

        long detikPerMenit = 60;
        long detikPerJam = 3600;
        long detikPerHari = 86400;

        long hari = totalDetik / detikPerHari;
        long sisa = totalDetik % detikPerHari;
        long jam = sisa / detikPerJam;
        sisa = sisa % detikPerJam;
        long menit = sisa / detikPerMenit;
        long detik = sisa % detikPerMenit;

        System.out.println("\n--- Hasil ---");
        System.out.println("Total waktu yang dibutuhkan: " + totalDetik + " detik");
        System.out.println("Hasil konversi:");
        System.out.println(hari + " hari, " + jam + " jam, " + menit + " menit, " + detik + " detik");
    }

    private static int readInt(Scanner sc) {
        int val = -1;
        while (val < 0) {
            try {
                val = Integer.parseInt(sc.nextLine());
                if (val < 0) {
                    System.out.print("Masukan harus >= 0, coba lagi: ");
                }
            } catch (Exception e) {
                System.out.print("Input tidak valid, masukkan angka: ");
            }
        }
        return val;
    } 
}
