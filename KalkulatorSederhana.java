// Ahmad Andira Alam 13020240339 18 April sabtu 19:21
import java.util.Scanner;

class Kalkulator {
    double angka1;
    double angka2;
    char operator;

    public Kalkulator(double angka1, double angka2, char operator) {
        this.angka1 = angka1;
        this.angka2 = angka2;
        this.operator = operator;
    }

    public double tambah() { return angka1 + angka2; }
    public double kurang() { return angka1 - angka2; }
    public double kali() { return angka1 * angka2; }
    public double bagi() { return angka1 / angka2; }
}

public class KalkulatorSederhana {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double hasil;
        char lagi;

        do {
            // Menyesuaikan spasi prompt agar sejajar seperti di gambar
            System.out.print("Angka 1   : ");
            double a1 = scanner.nextDouble();

            System.out.print("Angka 2   : ");
            double a2 = scanner.nextDouble();

            System.out.print("Operator : ");
            char op = scanner.next().charAt(0);

            Kalkulator k = new Kalkulator(a1, a2, op);
            hasil = 0; // Reset nilai hasil ke 0 tiap kali mulai hitungan baru

            switch (op) {
                case '+':
                    hasil = k.tambah();
                    break;
                case '-':
                    hasil = k.kurang();
                    break;
                case '*':
                    hasil = k.kali();
                    break;
                case '/':
                    if (a2 == 0) {
                        System.out.println("Error: pembagian dengan nol!");
                        // Tidak memanggil k.bagi() agar tidak error, hasil tetap 0.00
                    } else {
                        hasil = k.bagi();
                    }
                    break;
                default:
                    System.out.println("Error: Operator tidak dikenal!");
            }

            // Menambahkan kata "Hasil:" dan \n\n untuk jarak baris kosong
            System.out.printf("Hasil: %.2f %c %.2f = %.2f\n\n", a1, op, a2, hasil);

            System.out.print("Hitung lagi? (y/n): ");
            lagi = scanner.next().toLowerCase().charAt(0);
            
            // Memberikan jarak baris kosong ganda sebelum iterasi berikutnya atau sebelum program selesai
            System.out.println("\n"); 

        } while (lagi == 'y');

        scanner.close();
        System.out.println("Program selesai.");
    }
}