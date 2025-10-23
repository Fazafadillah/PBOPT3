/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PBOP3;

import java.io.BufferedReader;
import java.io.IOException;

public class Buah {
    public static void run(BufferedReader br) throws IOException {
        System.out.println("== Hitung Total Buah (BufferedReader) ==");
        System.out.println("Kasus contoh: Mangga dibeli 70 pcs, Jambu diberikan ke 4 tetangga masing-masing 30 pcs, 15 mangga busuk dikembalikan.");
        System.out.print("Masukkan jumlah mangga yang dibeli (contoh 70): ");
        int manggaBeli = Integer.parseInt(br.readLine());
        System.out.print("Masukkan jumlah mangga yang busuk/dikembalikan (contoh 15): ");
        int manggaBusuk = Integer.parseInt(br.readLine());
        System.out.print("Masukkan jumlah tetangga yang diberi jambu (contoh 4): ");
        int tetangga = Integer.parseInt(br.readLine());
        System.out.print("Masukkan jumlah jambu per tetangga (contoh 30): ");
        int jambuPerTetangga = Integer.parseInt(br.readLine());

        int manggaAkhir = manggaBeli - manggaBusuk;
        if (manggaAkhir < 0) manggaAkhir = 0;
        int totalJambu = tetangga * jambuPerTetangga;
        int totalBuah = manggaAkhir + totalJambu;

        System.out.println("\n--- Hasil ---");
        System.out.println("Mangga dibeli       : " + manggaBeli);
        System.out.println("Mangga dikembalikan : " + manggaBusuk);
        System.out.println("Mangga tersisa      : " + manggaAkhir);
        System.out.println("Total jambu         : " + totalJambu);
        System.out.println("Total buah akhir    : " + totalBuah);
    }
}
