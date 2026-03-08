/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pembelajaran;

/**
 *
 * @author User
 */
public class Pembelajaran {
    private String kodeMataPelajaran;
    private String namaMataPelajaran;
    private String jenjangPendidikan;

    public String getKodeMataPelajaran() {
        return kodeMataPelajaran;
    }

    public void setKodeMataPelajaran(String kode) {
        this.kodeMataPelajaran = kode;
    }

    public String getNamaMataPelajaran() {
        return namaMataPelajaran;
    }

    public void setNamaMataPelajaran(String nama) {
        this.namaMataPelajaran = nama;
    }

    public String getJenjangPendidikan() {
        return jenjangPendidikan;
    }

    public void setJenjangPendidikan(String pendidikan) {
        this.jenjangPendidikan = pendidikan;
    }

    public void tampilkanInfo() {
        System.out.println("Kode Mata Pelajaran: " + kodeMataPelajaran);
        System.out.println("Nama Mata Pelajaran: " + namaMataPelajaran);
        System.out.println("Jenjang Pendidikan: " + jenjangPendidikan);
    }
}
