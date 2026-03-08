/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classjadwal;

/**
 *
 * @author Akfarizi
 */

class JadwalPelajar extends Jadwal {
    private int idPelajar;
    private String namaPelajar;

    public JadwalPelajar(int tanggal, String bulan, int tahun, String hari, String kelas, String mataPelajaran, int idPelajar, String namaPelajar) {
        super(tanggal, bulan, tahun, hari, kelas, mataPelajaran);
        this.idPelajar = idPelajar;
        this.namaPelajar = namaPelajar;
    }

    public String getPelajarInfo() {
        return "ID Pelajar: " + idPelajar + ", Nama: " + namaPelajar;
    }

    public void cekKetersediaan() {
        System.out.println("Memeriksa ketersediaan pelajar...");
    }

    public void konfirmasiPesanan() {
        System.out.println("Pesanan pelajar dikonfirmasi.");
    }
}

