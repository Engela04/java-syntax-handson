package Taks1;

public class NamingConvention {
    public static void main(String[] args) {

        String namaLengkapMahasiswa ="Engela Kristin Taebenu";
        String nimMahasiswa ="2482010";
        double ipkMahasiswa =3.65;
        boolean statusAktifKuliah = true;
        String alamatMahasiswa = "Perumahan villa pertiwi,jln ephorbia blok i2 no.10 cilodong kota depok";
        int jumlahSks =22;

        // Tampilkan semua data
        System.out.println("=== DATA MAHASISWA ==");
        System.out.println("Nama Lengkap :"+namaLengkapMahasiswa);
        System.out.println("NIM          :"+nimMahasiswa);
        System.out.println("IPK          :"+ipkMahasiswa);
        System.out.println("Status kuliah:"+(statusAktifKuliah?"Aktif":"Tidak Aktif"));
        System.out.println("Jumlah SKS   :"+jumlahSks);


    }
}

