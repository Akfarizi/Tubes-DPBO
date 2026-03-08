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
public class Produk {
    private String namaProduk;
    private double harga;
    private int stok;
    
    public Produk(String namaProduk, double harga, int stok){
        this.namaProduk = namaProduk;
        this.harga = harga;
        this.stok = stok;
    }
    
    public String getNamaProduk(){
        return namaProduk;
    }
    
    public void setNamaProduk(String namaProduk){
        this.namaProduk = namaProduk;
    }
    
    public double getHarga(){
        return harga;
    }
    
    public void setHarga(double harga){
        this.harga = harga;
    }
    
    public int getStok(){
        return stok;
    }
    
    public void setStok(int stok){
        this.stok = stok;
    }
    
    // Method untuk mencetak informasi produk
    public void printInfo(){
        Locale myIndonesianLocale = new Locale("in", "ID");
        NumberFormat formatter = NumberFormat.getCurrencyInstance(myIndonesianLocale);
        System.out.printf("Nama Produk: %s\n", namaProduk);
        System.out.printf("Harga: %s\n", formatter.format(harga));
        System.out.printf("Stok: %d unit\n", stok);
    }
    
    // Method untuk menghitung nilai inventaris (harga * stok)
    public double hitungNilaiInventaris(){
        return harga * stok;
    }
    
    
    @Override
    protected void finalize(){
        stok = 0;
        harga = 0.0;
        namaProduk = null;
    }
}