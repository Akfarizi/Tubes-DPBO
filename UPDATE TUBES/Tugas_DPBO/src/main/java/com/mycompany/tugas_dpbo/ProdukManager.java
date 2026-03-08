/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugas_dpbo;
import java.text.NumberFormat;
import java.util.Locale;
/**
 *
 * @author timot
 */
public class ProdukManager {
    private Produk[] daftarProduk;
    private int jumlahProduk = 0;
    
    // Konstruktor dengan kapasitas array
    public ProdukManager(int kapasitas){
        daftarProduk = new Produk[kapasitas];
    }
    
    public void tambahProduk(Produk produk){
        if(jumlahProduk < daftarProduk.length){
            daftarProduk[jumlahProduk] = produk;
            jumlahProduk++;
            System.out.println("Produk berhasil ditambahkan.");
        } else {
            System.out.println("Array penuh, tidak bisa menambahkan produk.");
        }
    }
    
    // Memperbarui informasi produk berdasarkan indeks
    public void perbaruiProduk(int index, Produk produk){
        if(index >= 0 && index < jumlahProduk){
            daftarProduk[index] = produk;
            System.out.printf("Informasi produk berhasil diperbarui.\n");
        } else {
            System.out.printf("Silahkan masukkan indeks baru\n");
        }
    }
    
    // Menampilkan semua produk yang ada di dalam array
    public void tampilkanSemuaProduk(){
        Locale myIndonesianLocale = new Locale("in", "ID");
        NumberFormat formatter = NumberFormat.getCurrencyInstance(myIndonesianLocale);
        System.out.println("\nDaftar produk:");
        
        for(int i = 0; i < jumlahProduk; i++){
            System.out.printf("Produk ke-%d:\n", i + 1);
            daftarProduk[i].printInfo();
            System.out.printf("Nilai inventaris %s\n\n", formatter.format(daftarProduk[i].hitungNilaiInventaris()));
        }
    }
    
    // Menghitung total nilai inventaris dari semua produk
    public void hitungTotalNilaiInventaris(){
        Locale myIndonesianLocale = new Locale("in", "ID");
        NumberFormat formatter = NumberFormat.getCurrencyInstance(myIndonesianLocale);
        double totalNilai = 0.0;
        
        for(int i = 0; i < jumlahProduk; i++){
            totalNilai += daftarProduk[i].hitungNilaiInventaris();
        }
        System.out.printf("Total Nilai Inventaris %s\n\n", formatter.format(totalNilai));
    }
    
    protected void finalize()
    {
        daftarProduk = null;
    }
}


