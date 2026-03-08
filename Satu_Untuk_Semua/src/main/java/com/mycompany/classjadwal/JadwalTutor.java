/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classjadwal;
import com.mycompany.datadiri.*;
import java.util.*;
/**
 *
 * @author Akfarizi
 */

public class JadwalTutor extends Jadwal {
    private int idTutor;
    private String namaTutor;
    private float rating;
    private List<String> schedule;

    public JadwalTutor(int tanggal, String bulan, int tahun, String hari, String kelas, String mataPelajaran, int idTutor, String namaTutor, float rating) {
        super(tanggal, bulan, tahun, hari, kelas, mataPelajaran);
        this.idTutor = idTutor;
        this.namaTutor = namaTutor;
        this.rating = rating;
    }

    public int getIdTutor() 
    {
        return idTutor;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    public String getTutorInfo() {
        return "ID Tutor: " + idTutor + ", Nama: " + namaTutor + ", Rating: " + rating;
    }
    
    public void initializeSchedule()
    {
        // Sementara, agak bingung yang ini
        schedule = new ArrayList<>();
        schedule.add(4, "Senin");
        schedule.add(3, "Rabu");
        schedule.add(5, "Kamis");
        schedule.add(1, "Sabtu");
    }

    public void cekKetersediaan() {
        UserTutor ut = null;
        System.out.println("Memeriksa ketersediaan tutor...");
        if(schedule.isEmpty())
        {
            ut.menerimaPesanan(namaTutor);
            konfirmasiPesanan();
            ut.melakukanPenjadwalan();
            ut.menjalankanTutoring();
        }
        else
        {
            ut.menolakPesanan(namaTutor);
        }
    }

    public void konfirmasiPesanan() {
        System.out.println("Pesanan diterima.");
    }
}
