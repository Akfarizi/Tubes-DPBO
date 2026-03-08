/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.Aktivitas;

/**
 *
 * @author timot
 */
public class UserTutor 
{
    private String tempatBekerja;
    private String pengalaman;
    private String kemampuan;

    public void menerimaPesanan(String pesan) {
        System.out.println("Pesanan received: " + pesan);
    }

    public void menolakPesanan(String pesan) {
        System.out.println("Pesanan declined: " + pesan);
    }

    public void melakukanPenjadwalan() {
        System.out.println("Scheduling a session");
    }
}
