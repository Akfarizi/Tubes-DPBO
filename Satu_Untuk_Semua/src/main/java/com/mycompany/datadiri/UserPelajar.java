/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.datadiri;
import com.mycompany.transaksi.*;
/**
 *
 * @author hp
 */
public class UserPelajar extends Datadiri{
    private String sekolah;
    private String course;
    private String tutor;

    public UserPelajar(String nama, String dataLahir, int alamat, char golonganDarah, String jenisKelamin, String umur, String sekolah, String course, String tutor) {
        super(nama, dataLahir, alamat, golonganDarah, jenisKelamin, umur);
        this.sekolah = sekolah;
        this.course = course;
        this.tutor = tutor;
    }
    
    public String getSekolah() {
        return sekolah;
    }

    public void memilihTutor(String tutor) {
        this.tutor = tutor;
        System.out.println("Tutor chosen: " + tutor);
    }

    public void menghubungiViaChat() {
        System.out.println("Chatting with tutor");
    }

    public void melakukanPembayaran(int uang) 
    {
        Pembayaran pr = null;
        pr.melakukanPembayaran();
        if(pr.prosesTransaksi() == true && pr.lihatStatus().equals("Sukses"))
        {
            pr.pembayaranDiterima();
            pr.memesanDosen();
            pr.mendapatBuktiBayar();
        }
        else
        {
            pr.pembayaranDitolak();
        }
    }
}