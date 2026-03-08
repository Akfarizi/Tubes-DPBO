/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.Aktivitas;

/**
 *
 * @author timot
 */
public class Konsultasi extends Aktivitas
{
    private String nama;
    private String tempat;

    public Konsultasi(String jadwal, int durasi, String status, String nama, String tempat)
    {
        super(jadwal, durasi, status);
        this.nama = nama;
        this.tempat = tempat;
    }

    public String getNama() 
    {
        return nama;
    }

    public void MelakukanPenjadwalan()
    {
        System.out.printf("Jadwal konsultasi: %s, durasi: % d\n", jadwal, durasi);
    }

    public void MengaturTempat()
    {
        System.out.printf("Tempat konsultasi: %s\n", tempat);
    }

    public void MenentukanTutor()
    {
        System.out.printf("Tutor yang akan dijadwalkan: %s\n", nama);
    }

    public void MenentukanTopik()
    {
        System.out.printf("Membahas tentang menghadapi ujian");
    }
}
