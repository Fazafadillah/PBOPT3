/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PBOP3;

import java.util.Scanner;

public class GayaSentripetal {
    public static void run(Scanner sc) {
        System.out.println("== Hitung Gaya Sentripetal ==");
        System.out.print("Masukkan massa m (kg): ");
        double m = Double.parseDouble(sc.nextLine());
        System.out.print("Masukkan kecepatan v (m/s): ");
        double v = Double.parseDouble(sc.nextLine());
        System.out.print("Masukkan jari-jari r (m): ");
        double r = Double.parseDouble(sc.nextLine());

        if (r == 0) {
            System.out.println("Jari-jari r tidak boleh 0.");
            return;
        }

        double F = m * v * v / r;
        System.out.printf("Gaya sentripetal F = %.4f N (Newton)%n", F);
    }
}
