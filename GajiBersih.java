
package PBOP3;

import java.util.Scanner;

public class GajiBersih {
    public static void run(Scanner sc) {
        System.out.println("== Hitung Gaji Bersih ==");
        System.out.print("Masukkan Nomor Induk Karyawan: ");
        String nid = sc.nextLine();
        System.out.print("Masukkan Nama Karyawan: ");
        String nama = sc.nextLine();
        System.out.print("Masukkan Alamat Karyawan: ");
        String alamat = sc.nextLine();
        System.out.print("Masukkan Jabatan: ");
        String jabatan = sc.nextLine();

        System.out.print("Gaji Pokok (angka): ");
        double gajiPokok = Double.parseDouble(sc.nextLine());
        System.out.print("Tunjangan Jabatan (angka): ");
        double tunjJabatan = Double.parseDouble(sc.nextLine());
        System.out.print("Tunjangan Istri (angka): ");
        double tunjIstri = Double.parseDouble(sc.nextLine());
        System.out.print("Tunjangan Anak (angka): ");
        double tunjAnak = Double.parseDouble(sc.nextLine());

        double totalGaji = gajiPokok + tunjJabatan + tunjIstri + tunjAnak;
        double pajak = 0.10 * totalGaji; // 10%
        double gajiBersih = totalGaji - pajak;

        System.out.println("\n--- Hasil Perhitungan ---");
        System.out.println("NIK     : " + nid);
        System.out.println("Nama    : " + nama);
        System.out.println("Alamat  : " + alamat);
        System.out.println("Jabatan : " + jabatan);
        System.out.printf("Total Gaji     : %.2f%n", totalGaji);
        System.out.printf("Pajak (10%%)    : %.2f%n", pajak);
        System.out.printf("Gaji Bersih    : %.2f%n", gajiBersih);
    }
}
