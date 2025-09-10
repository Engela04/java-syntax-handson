package Taks4;

import java.util.Scanner;

public class BiodataMahasiswa {
    public static void main(String[] agrs){
        Scanner scanner= new Scanner(System.in);

        System.out.println("=== INPUT BIODATA MAHASISWA ===");

        //Input data munggunakan method Scanner yang tepat
        System.out.println("Nama Lengkap: ");
        String nama = scanner.nextLine();

        System.out.println("NIM: ");
        String nim = scanner.nextLine();

        System.out.print("Umur: ");
        int umur = scanner.nextInt();

        System.out.print("IPK: ");
        double ipk = scanner.nextDouble();

        System.out.print("Tinggi badan: ");
        float tinggiBadan = scanner.nextFloat();

        System.out.println("Status Aktif (true/false): ");
        boolean statusAktif = scanner.nextBoolean();

        System.out.print("Semester saat ini: ");
        int semester = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Jurusan: ");
        String jurusan = scanner.nextLine();

        System.out.print("Tahun Masuk: ");
        int tahunMasuk = scanner.nextInt();

        //Output biodata lengkap
        System.out.println("\n=== BIODATA LENGKAP ===");
        System.out.println("Nama     :"+nama);
        System.out.println("NIM     :"+nim);
        System.out.println("Umur     :"+umur +"tahun");
        System.out.println("IPK     :"+ipk);
        System.out.println("Tinggi     :"+tinggiBadan +"cm");
        System.out.println("Status    : " + (statusAktif ? "Aktif" : "Tidak Aktif"));
        System.out.println("Semester     :"+semester);
        System.out.println("Jurusan     :"+jurusan);
        System.out.println("Tahun Masuk     :"+tahunMasuk);

        scanner.close();
    }
}
