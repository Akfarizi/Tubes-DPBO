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

public class JadwalPelajar extends Jadwal {
    private int idPelajar;
    private String namaPelajar;
    private List<String> schedule;

    public JadwalPelajar(int tanggal, String bulan, int tahun, String hari, String kelas, String mataPelajaran, int idPelajar, String namaPelajar) {
        super(tanggal, bulan, tahun, hari, kelas, mataPelajaran);
        this.idPelajar = idPelajar;
        this.namaPelajar = namaPelajar;
    }
    
    public void initializeSchedule()
    {
        // Sementara, agak bingung buat yang ini
        schedule = new ArrayList<>();
        schedule.add(4, "Senin");
        schedule.add(0, "Selasa");
        schedule.add(3, "Rabu");
        schedule.add(5, "Kamis");
        schedule.add(2, "Jumat");
        schedule.add(1, "Sabtu");
    }

    public String getPelajarInfo() {
        return "ID Pelajar: " + idPelajar + ", Nama: " + namaPelajar;
    }
    
    public void cekKetersediaan() {
        UserPelajar up = null;
        UserTutor ut = null;
        System.out.println("Memeriksa ketersediaan pelajar...");
        up.memilihTutor(ut.getNama());
        if(schedule.isEmpty())
        {
            up.menghubungiViaChat();
            up.melakukanPembayaran(20000);
            konfirmasiPesanan();
        }
        else
        {
            System.out.println("Tutor tidak tersedia");
        }
    }

    public void konfirmasiPesanan() {
        System.out.println("Pesanan pelajar dikonfirmasi.");
    }
}

