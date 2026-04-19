// Ahmad Andira Alam 13020240339 18 April sabtu 21:06
import java.util.Scanner;
import java.util.Locale;

// Mendefinisikan class Mahasiswa
class Mahasiswa {
    // Atribut class
    String nama;
    String nim;
    int jumlahMK;
    int[] nilai; // Deklarasi array nilai

    // Constructor
    public Mahasiswa(String nama, String nim, int jumlahMK) {
        this.nama = nama;
        this.nim = nim;
        this.jumlahMK = jumlahMK;
        this.nilai = new int[jumlahMK]; // Instansiasi panjang array sesuai input
    }

    // Method untuk input nilai menggunakan perulangan
    public void inputNilai(Scanner sc) {
        for (int i = 0; i < jumlahMK; i++) {
            System.out.print("Nilai MK-" + (i + 1) + ": ");
            nilai[i] = sc.nextInt();
        }
    }

    // Method untuk menghitung rata-rata
    public double hitungRataRata() {
        int total = 0;
        for (int i = 0; i < jumlahMK; i++) {
            total += nilai[i];
        }
        return (double) total / jumlahMK; // Casting ke double agar hasil bagi akurat
    }

    // Method untuk menentukan grade huruf
    public char tentukanGrade() {
        double avg = hitungRataRata();
        if (avg >= 85) {
            return 'A';
        } else if (avg >= 75) {
            return 'B';
        } else if (avg >= 60) {
            return 'C';
        } else {
            return 'D';
        }
    }

    // Method boolean untuk status kelulusan
    public boolean cekLulus() {
        return hitungRataRata() >= 60.0;
    }

    // Method untuk mencetak rapor akhir
    public void tampilRapor() {
        System.out.println("\n=== RAPOR ===");
        System.out.println("Nama  : " + nama);
        System.out.println("NIM   : " + nim);
        System.out.println("Nilai:");
        
        // Loop untuk mencetak semua elemen array
        for (int i = 0; i < jumlahMK; i++) {
            System.out.println("  MK-" + (i + 1) + " : " + nilai[i]);
        }
        
        // Cetak kalkulasi
        // Locale.US digunakan agar desimal menggunakan titik (.), bukan koma (,)
        System.out.printf(Locale.US, "Rata  : %.2f\n", hitungRataRata());
        System.out.println("Grade : " + tentukanGrade());
        System.out.println("Lulus : " + cekLulus());
    }
}

// Class utama untuk menjalankan program
public class DataMahasiswa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input Data Awal
        System.out.print("Nama   : ");
        String nama = sc.nextLine(); // nextLine() agar bisa membaca spasi (Budi Santoso)

        System.out.print("NIM    : ");
        String nim = sc.nextLine();

        System.out.print("Jml MK : ");
        int jumlahMK = sc.nextInt();

        // Pembuatan Objek
        Mahasiswa mhs = new Mahasiswa(nama, nim, jumlahMK);

        // Memanggil method untuk input elemen array nilai
        mhs.inputNilai(sc);

        // Memanggil method untuk memproses dan mencetak hasil
        mhs.tampilRapor();

        sc.close();
    }
}