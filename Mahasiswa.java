package com.mycompany.tugas03oop; // Pastikan tulisan package ini sama dengan di laptopmu

public class Mahasiswa {
    // --- ATRIBUT ---
    private String npm;
    private String nama;
    private double nilaiAkhir;

    // --- 3 CONSTRUCTOR ---

    // 1. Constructor Kosong
    public Mahasiswa() {
    }

    // 2. Constructor Sebagian (Hanya nama dan NPM)
    public Mahasiswa(String npm, String nama) {
        this.npm = npm;
        this.nama = nama;
    }

    // 3. Constructor Lengkap
    public Mahasiswa(String npm, String nama, double nilaiAkhir) {
        this.npm = npm;
        this.nama = nama;
        this.nilaiAkhir = nilaiAkhir;
    }

    // --- METHOD CRUD DENGAN & TANPA NILAI BALIK ---

    // 1. CREATE (Tanpa Nilai Balik / void)
    public void insertDataMahasiswa() {
        String sql = "INSERT INTO tabel_nilai (npm, nama, nilai_akhir) VALUES ('" 
                   + this.npm + "', '" + this.nama + "', " + this.nilaiAkhir + ")";
        
        System.out.println(">> Eksekusi SQL CREATE:");
        System.out.println(sql);
    }

    // 2. READ (Dengan Nilai Balik berupa String)
    public String getDataMahasiswa(String cariNpm) {
        String sql = "SELECT * FROM tabel_nilai WHERE npm = '" + cariNpm + "'";
        
        System.out.println("\n>> Eksekusi SQL READ:");
        System.out.println(sql);
        
        return "Pencarian untuk NPM " + cariNpm + " selesai dieksekusi.";
    }

    // 3. UPDATE (Dengan Nilai Balik berupa boolean)
    public boolean updateNilaiMahasiswa() {
        String sql = "UPDATE tabel_nilai SET nilai_akhir = " + this.nilaiAkhir 
                   + " WHERE npm = '" + this.npm + "'";
        
        System.out.println("\n>> Eksekusi SQL UPDATE:");
        System.out.println(sql);
        
        return true; // Mengindikasikan proses update berhasil
    }

    // 4. DELETE (Tanpa Nilai Balik / void)
    public void deleteDataMahasiswa(String targetNpm) {
        String sql = "DELETE FROM tabel_nilai WHERE npm = '" + targetNpm + "'";
        
        System.out.println("\n>> Eksekusi SQL DELETE:");
        System.out.println(sql);
    }
}