package nilai;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ANDHIKA SUBAGJA
 */

    public class DemoNilai {
    public static void main(String[] args) {
        // Data dummy
        String nim = "1234567";
        String nama = "Andhika Subagja";
        int absen = 80;
        int tugas = 75;
        int uts = 85;
        int uas = 90;

        // Buat objek dari class Nilai
        Nilai mahasiswa = new Nilai(nim, nama, absen, tugas, uts, uas);

        // Cetak hasil
        mahasiswa.cetakNilai();
    }
}


