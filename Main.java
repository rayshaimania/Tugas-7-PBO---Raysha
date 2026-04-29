import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Menggunakan Generic untuk tipe String
        Koleksi<String> nama = new Koleksi<>();
        nama.setData("Raysha Imania");

        // Menggunakan Generic untuk tipe Integer
        Koleksi<Integer> nilai = new Koleksi<>();
        nilai.setData(100);

        // Menampilkan data dari kelas Generic
        System.out.println("Nama: " + nama.getData());
        System.out.println("Nilai: " + nilai.getData());
        System.out.println("---------------------------");

        // Implementasi Collection (ArrayList)
        ArrayList<String> daftarMahasiswa = new ArrayList<>();
        daftarMahasiswa.add("Danty");
        daftarMahasiswa.add("Sahla");
        daftarMahasiswa.add("Afifah");

        System.out.println("Daftar Mahasiswa dari Collection:");
        for (String mhs : daftarMahasiswa) {
            System.out.println("- " + mhs);
        }
    }
}