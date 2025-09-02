/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nilai;

/**
 *
 * @author ANDHIKA SUBAGJA
 */
public class Nilai {
    String nim;
    String nama;
    int absen;
    int tugas;
    int uts;
    int uas;
    int nilaiAkhir; // Tidak dihitung

    // Constructor
    public Nilai(String nim, String nama, int absen, int tugas, int uts, int uas) {
        this.nim = nim;
        this.nama = nama;
        this.absen = absen;
        this.tugas = tugas;
        this.uts = uts;
        this.uas = uas;
        this.nilaiAkhir = 0; // Tidak dihitung
    }

    // Method untuk mencetak nilai
    public void cetakNilai() {
        System.out.printf("NIM               : %s\n", nim);
        System.out.printf("Nama              : %s\n", nama);
        System.out.printf("Nilai Absen [10%%] : %07d\n", absen);
        System.out.printf("Nilai Tugas [20%%] : %07d\n", tugas);
        System.out.printf("Nilai UTS   [30%%] : %07d\n", uts);
        System.out.printf("Nilai UAS   [40%%] : %07d\n", uas);
        System.out.printf("Nilai Akhir       : %07d\n", nilaiAkhir);
    }
}

    
    

