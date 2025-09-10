package Taks2;
import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== KALKULATOR SEDERHANA ===");

        //Input dua angka
        System.out.print("Masukan angka pertama: ");
        double angka1 = scanner.nextDouble();

        System.out.print("Masukan angka kedua: ");
        double angka2 = scanner.nextDouble();

        //Hitung dan tampilakan hasil oprerasi matematika
        double penjumlahan = angka1 + angka2;
        double pengurangan = angka1 - angka2;
        double perkalian = angka1 * angka2;
        Double pembagian = (angka2 != 0) ? (angka1 / angka2) : null;
        Double modulus = (angka2 != 0) ? (angka1 % angka2) : null;

        //Tampilkan hasil dengan format yang rapi
        System.out.println("\n=== HASIL PERHITUNGAN ===");
        System.out.printf("Penjumlahan (%.4f + %.4f) =%.4f%n", angka1, angka2, penjumlahan);
        System.out.printf("pengurangan(%.4f - %.4f) =%.4f%n", angka1, angka2, pengurangan);
        System.out.printf("perkalian(%.4f * %.4f) =%.4f%n", angka1, angka2, perkalian);

        if (pembagian != null) {
            System.out.printf("pembagian(%4f/%4f)= %.4f%n", angka1, angka2, pembagian);
        } else {
            System.out.printf("pembagian = %.4f /%.4f) = tidak terdefinisi (pembagi 0)%n", angka1, angka2);
        }
        if (modulus != null) {
            System.out.printf("Modulus(%4f%% %.4f)=%.4f%n", angka1, angka2, modulus);
        } else {
            System.out.printf("Modulus (%4f%% %.4f)= tidak terdefinisi (pembagi 0)%n", angka1, angka2);
        }


        scanner.close();
     }
    }


