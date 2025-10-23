
package PBOP3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        while (true) {
            System.out.println("===== MENU PRAKTIKUM PBO =====");
            System.out.println("1. Hitung Gaji Bersih");
            System.out.println("2. Hitung Pembelanjaan");
            System.out.println("3. Perbandingan Scanner & BufferedReader (contoh)");
            System.out.println("4. Hitung Gaya Sentripetal");
            System.out.println("5. Hitung Total Buah (BufferedReader)");
            System.out.println("6. Hitung Selisih Waktu");
            System.out.println("7. Hitung Waktu Percetakan Novel");
            System.out.println("8. Hitung Waktu");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            String pilihan = sc.nextLine().trim();
            System.out.println();
            try {
                switch (pilihan) {
                    case "1":
                        GajiBersih.run(sc);
                        break;
                    case "2":
                        Pembelanjaan.run(br);
                        break;
                    case "3":
                        ScannerVsBufferedReader.run(sc, br);
                        break;
                    case "4":
                        GayaSentripetal.run(sc);
                        break;
                    case "5":
                        Buah.run(br);
                        break;
                    case "6":
                        SelisihWaktu.run(sc);
                        break;
                    case "7":
                        PercertakanNovel.run(sc);
                        break;
                    case "8":
                        Waktu.run(sc);
                        break;   
                    case "0":
                        System.out.println("Keluar. Sampai jumpa!");
                        sc.close();
                        return;
                    default:
                        System.out.println("Pilihan tidak valid. Coba lagi.");
                }
            } catch (Exception e) {
                System.out.println("Terjadi error: " + e.getMessage());
            }
            System.out.println("\n--- Tekan Enter untuk kembali ke menu ---");
            try { System.in.read(); } catch (Exception e) {}
            System.out.println();
        }
    }
}
