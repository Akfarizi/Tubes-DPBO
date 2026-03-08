/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.Aktivitas;

/**
 *
 * @author timot
 */
public class Diskusi extends Aktivitas
{
    private String ruang;
    private int waktuDiskusi;

    public Diskusi(String jadwal, int durasi, String status, String ruang, int waktuDiskusi)
    {
        super(jadwal, durasi, status);
        this.ruang = ruang;
        this.waktuDiskusi = waktuDiskusi;
    }

    public void MulaiDiskusi()
    {
        Aktivitas y = null;
        boolean x = y.MulaiAktivitas();
        if(x == true)
        {
            System.out.printf("Diskusi dilaksanakan tanggal %s, ruang %s, dan waktu %d jam\n", jadwal, ruang, waktuDiskusi);
        }
        else
        {
            System.out.println("Diskusi tidak dimulai");
        }
    }

    public void TutupDiskusi()
    {
        Aktivitas y = null;
        boolean x = y.SelesaiAktivitas();
        if(x == true)
        {
            System.out.printf("Diskusi berakhir pada tanggal %s, di ruang %s, dan waktu %d jam, dengan durasi selama %d\n", jadwal, ruang, waktuDiskusi, durasi);
        }
        else
        {
            System.out.println("Diskusi belum selesai");
        }
    }

    public void MenjawabPertanyaan()
    {
        System.out.printf("Selama %d jam, anda bisa menjawab pertanyaan", waktuDiskusi);
    }
}
