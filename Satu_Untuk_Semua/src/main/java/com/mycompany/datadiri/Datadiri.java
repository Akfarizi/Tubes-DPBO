/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.datadiri;
/**
 *
 * @author hp
 */
public class Datadiri 
{
    private String nama;
    private String dataLahir;
    private int alamat;
    private char golonganDarah;
    private String jenisKelamin;
    private String umur;

    public Datadiri(String nama, String dataLahir, int alamat, char golonganDarah, String jenisKelamin, String umur) {
        this.nama = nama;
        this.dataLahir = dataLahir;
        this.alamat = alamat;
        this.golonganDarah = golonganDarah;
        this.jenisKelamin = jenisKelamin;
        this.umur = umur;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getDataLahir() {
        return dataLahir;
    }

    public void setDataLahir(String dataLahir) {
        this.dataLahir = dataLahir;
    }

    public int getAlamat() {
        return alamat;
    }

    public void setAlamat(int alamat) {
        this.alamat = alamat;
    }

    public char getGolonganDarah() {
        return golonganDarah;
    }

    public void setGolonganDarah(char golonganDarah) {
        this.golonganDarah = golonganDarah;
    }

    public String getJenisKelamin() {
        return jenisKelamin;
    }

    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }

    public String getUmur() {
        return umur;
    }

    public void setUmur(String umur) {
        this.umur = umur;
    }
    
    public void mengisiBioData(Datadiri dataDiri) {
        dataDiri.setNama(nama); 
        dataDiri.setDataLahir(dataLahir); 
        dataDiri.setAlamat(alamat); 
        dataDiri.setGolonganDarah(golonganDarah); 
        dataDiri.setJenisKelamin(jenisKelamin); 
        dataDiri.setUmur(umur);
        System.out.println("Biodata filled");
    }
}

