/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.classjadwal;

/**
 *
 * @author Akfarizi
 */
class ClassJadwal {
    public static void main(String[] args) {
        
        JadwalTutor tutor = new JadwalTutor(5, "Desember", 2024, "Kamis", "12A", "Matematika", 101, "Budi", 4.5f);
        System.out.println(tutor.getTutorInfo());
        tutor.cekKetersediaan();
        tutor.konfirmasiPesanan();

         
        JadwalPelajar pelajar = new JadwalPelajar(5, "Desember", 2024, "Kamis", "12A", "Matematika", 201, "Andi");
        System.out.println(pelajar.getPelajarInfo());
        pelajar.cekKetersediaan();
        pelajar.konfirmasiPesanan();
    }
}
