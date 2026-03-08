/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tugas_dpbo;
import java.util.Scanner;
/**
 *
 * @author timot
 */
public class Tugas_DPBO {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        ProdukManager manager = new ProdukManager(5);
        
        String x1 = scanner.nextLine(); //Laptop
        String y1 = scanner.nextLine(); //Mouse
        
        
        double x2 = scanner.nextDouble(); //15000000
        double y2 = scanner.nextDouble(); //150000
        
        
        int x3 = scanner.nextInt(); //10
        int y3 = scanner.nextInt(); //50
        
        
        manager.tambahProduk(new Produk(x1, x2, x3));
        manager.tambahProduk(new Produk(y1, y2, y3));
        
        manager.tampilkanSemuaProduk();
        
        manager.hitungTotalNilaiInventaris();
        
        String z1 = scanner.nextLine(); //Laptop Gaming
        double z2 = scanner.nextDouble(); //20000000
        int z3 = scanner.nextInt(); //5
        
        System.out.println("Memperbarui informasi produk ke-1.");
        Produk produkBaru = new Produk(z1, z2, z3);
        manager.perbaruiProduk(0, produkBaru);
        
        manager.tampilkanSemuaProduk();
        
        manager.hitungTotalNilaiInventaris();
        
        scanner.close();
    }
}
