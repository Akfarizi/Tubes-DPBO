/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classjadwal;

/**
 *
 * @author Akfarizi
 */

class JadwalTutor extends Jadwal {
    private int idTutor;
    private String namaTutor;
    private float rating;

    public JadwalTutor(int tanggal, String bulan, int tahun, String hari, String kelas, String mataPelajaran, int idTutor, String namaTutor, float rating) {
        super(tanggal, bulan, tahun, hari, kelas, mataPelajaran);
        this.idTutor = idTutor;
        this.namaTutor = namaTutor;
        this.rating = rating;
    }

    public int getIdTutor() {
        return idTutor;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    public String getTutorInfo() {
        return "ID Tutor: " + idTutor + ", Nama: " + namaTutor + ", Rating: " + rating;
    }

    public void cekKetersediaan() {
        System.out.println("Memeriksa ketersediaan tutor...");
    }

    public void konfirmasiPesanan() {
        System.out.println("Pesanan tutor dikonfirmasi.");
    }
}
