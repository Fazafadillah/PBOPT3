
package PBOP3;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Scanner;

public class ScannerVsBufferedReader {
      public static void run(Scanner sc, BufferedReader br) {
        System.out.println("== Contoh Scanner vs BufferedReader ==");
        System.out.println("Contoh 1: Scanner (membaca int dan string)");
        System.out.print("Masukkan usia (Scanner): ");
        int usia = Integer.parseInt(sc.nextLine());
        System.out.print("Masukkan hobi (Scanner): ");
        String hobi = sc.nextLine();
        System.out.println("Hasil (Scanner): usia=" + usia + ", hobi=" + hobi);

        System.out.println("\nContoh 2: BufferedReader (membaca baris penuh)");
        try {
            System.out.print("Masukkan usia (BufferedReader): ");
            String usiaStr = br.readLine();
            System.out.print("Masukkan hobi (BufferedReader): ");
            String hobiBR = br.readLine();
            System.out.println("Hasil (BufferedReader): usia=" + usiaStr + ", hobi=" + hobiBR);
        } catch (IOException e) {
            System.out.println("Error membaca BufferedReader: " + e.getMessage());
        }

        System.out.println("\nKeterangan singkat:");
        System.out.println("- Scanner: mudah parse tipe primitif (nextInt, nextDouble), namun perlu hati-hati saat mixing nextInt() dan nextLine().");
        System.out.println("- BufferedReader: cepat membaca baris panjang, tapi perlu manual parsing (Integer.parseInt, dsb).");
    }
}
