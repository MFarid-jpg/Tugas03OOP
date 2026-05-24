package com.mycompany.tugas03oop; 

public class Tugas03OOP { 

    public static void main(String[] args) {
        
        // Objek 1: Menggunakan Constructor Kosong
        System.out.println("=== PENGUJIAN OBJECT 1 ===");
        Mahasiswa mhs1 = new Mahasiswa();
        // Menguji method DELETE (tanpa nilai balik)
        mhs1.deleteDataMahasiswa("21010001"); 

        // Objek 2: Menggunakan Constructor Sebagian
        System.out.println("\n=== PENGUJIAN OBJECT 2 ===");
        Mahasiswa mhs2 = new Mahasiswa("21010002", "Budi Santoso");
        // Menguji method READ (dengan nilai balik String)
        String statusRead = mhs2.getDataMahasiswa("21010002");
        System.out.println("Status: " + statusRead);

        // Objek 3: Menggunakan Constructor Lengkap
        System.out.println("\n=== PENGUJIAN OBJECT 3 ===");
        Mahasiswa mhs3 = new Mahasiswa("21010003", "Andi Permana", 85.5);
        // Menguji method CREATE (tanpa nilai balik)
        mhs3.insertDataMahasiswa();
        
        // Menguji method UPDATE (dengan nilai balik boolean)
        boolean statusUpdate = mhs3.updateNilaiMahasiswa();
        System.out.println("Apakah update berhasil? " + statusUpdate);
    }
}