
package PBOP3;

import java.util.Scanner;

public class SelisihWaktu {
    public static void run(Scanner sc) {
        System.out.println("== Hitung Selisih Waktu ==");
        System.out.println("Masukkan waktu pertama:");
        int h1 = readInt(sc, "Jam (0-23): ");
        int m1 = readInt(sc, "Menit (0-59): ");
        int s1 = readInt(sc, "Detik (0-59): ");

        System.out.println("Masukkan waktu kedua:");
        int h2 = readInt(sc, "Jam (0-23): ");
        int m2 = readInt(sc, "Menit (0-59): ");
        int s2 = readInt(sc, "Detik (0-59): ");

        int total1 = h1 * 3600 + m1 * 60 + s1;
        int total2 = h2 * 3600 + m2 * 60 + s2;
        int diff = Math.abs(total1 - total2);

        int dh = diff / 3600;
        int rem = diff % 3600;
        int dm = rem / 60;
        int ds = rem % 60;

        System.out.printf("Selisih waktu: %02d:%02d:%02d (hh:mm:ss)%n", dh, dm, ds);
    }

    private static int readInt(Scanner sc, String prompt) {
        int x = -1;
        while (x < 0) {
            System.out.print(prompt);
            try {
                x = Integer.parseInt(sc.nextLine());
                if (x < 0) {
                    System.out.println("Masukan harus >= 0");
                }
            } catch (Exception e) {
                System.out.println("Input tidak valid, masukkan angka.");
            }
        }
        return x;
    }
}
