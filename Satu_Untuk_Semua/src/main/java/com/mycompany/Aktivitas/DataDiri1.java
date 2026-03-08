/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.Aktivitas;
import java.io.*;
/**
 *
 * @author timot
 */
public class DataDiri1 
{
    private String nama;
    private String dataLahir;
    private int alamat;
    private char golonganDarah;
    private String jenisKelamin;
    private String umur;

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setDataLahir(String dataLahir) {
        this.dataLahir = dataLahir;
    }

    public void setAlamat(int alamat) {
        this.alamat = alamat;
    }

    public void setGolonganDarah(char golonganDarah) {
        this.golonganDarah = golonganDarah;
    }

    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }

    public void setUmur(String umur) {
        this.umur = umur;
    }
    
    public void mengisiBioData(DataDiri1 dataDiri) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        try {
            dataDiri.setNama(br.readLine()); 
            dataDiri.setDataLahir(br.readLine()); 
            dataDiri.setAlamat(br.read());
            dataDiri.setGolonganDarah((char)br.read());
            dataDiri.setJenisKelamin(br.readLine()); 
            dataDiri.setUmur(br.readLine());
        } 
        catch (IOException e) 
        {
            System.err.printf("Ada kesalahan saat input golongan darah: %s\n", e.getMessage());
        } 
        System.out.println("Biodata filled");
    }
}
