// Ahmad Andira Alam 13020240339 19 April Ahad 20:39
import java.util.Scanner;

// Definisi Class Buah sebagai cetak biru objek
class Buah {
    String nama;
    double harga;
    int stok;

    // Konstruktor untuk inisialisasi atribut
    public Buah(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    // Mengambil informasi produk untuk katalog
    public String getInfo() {
        // %,.0f digunakan untuk membuat format ribuan dengan koma (15,000)
        return String.format("%-8s Rp %,7.0f (stok:%d kg)", nama, harga, stok);
    }

    // Cek ketersediaan stok dan kurangi jika cukup
    public boolean tersedia(int qty) {
        if (qty <= stok) {
            stok -= qty; // Update stok di dalam objek
            return true;
        }
        return false;
    }

    // Hitung subtotal pembelian
    public double hitungTotal(int qty) {
        return harga * qty;
    }
}

public class TokoBuah {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Inisialisasi Array of Objects (3 elemen)
        Buah[] katalog = new Buah[3];
        katalog[0] = new Buah("Apel", 15000, 10);
        katalog[1] = new Buah("Jeruk", 12000, 8);
        katalog[2] = new Buah("Mangga", 20000, 5);

        // Menampilkan katalog (for loop)
        for (int i = 0; i < katalog.length; i++) {
            System.out.println((i + 1) + ". " + katalog[i].getInfo());
        }

        double totalBelanja = 0;
        int pilih = -1;

        // Loop transaksi (berhenti jika input 0)
        while (true) {
            System.out.print("\nPilih (0=stop): ");
            pilih = sc.nextInt();

            if (pilih == 0) break; // Berhenti sesuai pseudocode

            System.out.print("Jumlah(kg): ");
            int qty = sc.nextInt();

            // Validasi input nomor produk (1-3)
            if (pilih >= 1 && pilih <= 3) {
                // Panggil method tersedia() dari objek di dalam array
                if (katalog[pilih - 1].tersedia(qty)) {
                    double subTotal = katalog[pilih - 1].hitungTotal(qty);
                    totalBelanja += subTotal;
                    System.out.println("OK +Rp" + (int)subTotal);
                } else {
                    System.out.println("Stok tidak cukup!");
                }
            } else {
                System.out.println("Pilihan tidak valid.");
            }
        }

        // Tampilkan total belanja akhir
        System.out.println("Total: Rp" + (int)totalBelanja);
        
        sc.close();
    }
}