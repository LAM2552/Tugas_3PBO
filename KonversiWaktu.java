// Ahmad Andira Alam 13020240339 19 April Ahad 22:01

import java.util.Scanner;

public class KonversiWaktu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Membaca input dari user
        System.out.print("Total detik: ");
        long totalDetik = scanner.nextLong();

        // LANGKAH b: Menghitung sisa detik saat ini
        long detikSekarang = totalDetik % 60;
        
        // LANGKAH c: Menghitung total menit keseluruhan
        long totalMenit = totalDetik / 60;
        
        // LANGKAH d: Menghitung sisa menit saat ini
        long menitSekarang = totalMenit % 60;
        
        // LANGKAH e: Menghitung total jam keseluruhan
        long totalJam = totalMenit / 60;
        
        // LANGKAH f: Menghitung sisa jam saat ini (dalam format 24 jam)
        long jamSekarang = totalJam % 24;

        // Memformat output agar selalu menampilkan 2 digit (contoh: 01:01:01)
        String waktuFormatted = String.format("%02d:%02d:%02d", jamSekarang, menitSekarang, detikSekarang);

        // Menampilkan output sesuai dengan gambar pertama
        System.out.println("====================");
        System.out.println("Waktu: " + waktuFormatted);
        System.out.println("====================");
        System.out.println();
        System.out.println("Total Detik   : " + totalDetik);
        System.out.println("detikSaat ini : " + detikSekarang);
        System.out.println("menitSaat ini : " + menitSekarang);
        System.out.println("jamSaat ini   : " + jamSekarang);

        scanner.close();
    }
}