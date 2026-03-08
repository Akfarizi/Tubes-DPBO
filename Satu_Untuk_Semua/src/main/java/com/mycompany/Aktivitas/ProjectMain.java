/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.Aktivitas;
import regis.login.*;
import com.mycompany.classjadwal.*;
import com.mycompany.datadiri.*;
import com.mycompany.pembelajaran.*;
import com.mycompany.transaksi.*;
import java.util.Scanner;
/**
 *
 * @author timot
 */
public class ProjectMain {

    public static void main(String[] args) {
        
        // Registrasi pengguna baru
        Registrasi regUser = new Registrasi("1", "", "", "");
        System.out.println("Melakukan Registrasi:");
        regUser.register("newUser", "54321", "new@example.com");
        System.out.println("Username: " + regUser.getUsername());
        System.out.println("Email: " + regUser.getEmail());

        System.out.println("");

        // Login pengguna
        Login loginUser = new Login("1", "newUser", "54321");
        System.out.println("Melakukan Login:");
        System.out.println("Login Berhasil: " + loginUser.login("newUser", "54321")); // Output true
        System.out.println("Login Gagal: " + loginUser.login("newUser", "wrongPassword")); // Output false
        
        // Create instances of the classes
        DataDiri1 dataDiri = new DataDiri1();
        UserPelajar userPelajar = new UserPelajar();
        UserTutor userTutor = new UserTutor();

        // Example usage
        dataDiri.mengisiBioData(dataDiri);

        userPelajar.memilihTutor("Tutor Name");
        userPelajar.menghubungiViaChat();
        userPelajar.melakukanPembayaran(1000);

        userTutor.menerimaPesanan("Pesan");
        userTutor.menolakPesanan("Pesan");
        userTutor.melakukanPenjadwalan();
        
        JadwalTutor tutor = new JadwalTutor(5, "Desember", 2024, "Kamis", "12A", "Matematika", 101, "Budi", 4.5f);
        System.out.println(tutor.getTutorInfo());
        tutor.cekKetersediaan();
        tutor.konfirmasiPesanan();

        
        JadwalPelajar pelajar = new JadwalPelajar(5, "Desember", 2024, "Kamis", "12A", "Matematika", 201, "Andi");
        System.out.println(pelajar.getPelajarInfo());
        pelajar.cekKetersediaan();
        pelajar.konfirmasiPesanan();
        
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan Jenjang Pendidikan (SD/SMP/SMA/SMK/Kuliah): ");
        String jenjang = scanner.nextLine().toUpperCase();

        Pembelajaran pembelajaran = new Pembelajaran();
        pembelajaran.setJenjangPendidikan(jenjang);

        LatihanSoal latihanSoal = null;
        Materi materi = new Materi();

        switch (jenjang) {
            case "SD":
                pembelajaran.setNamaMataPelajaran("Matematika Dasar");
                pembelajaran.setKodeMataPelajaran("MATH-SD");
                materi.setJudulMateri("Penjumlahan dan Pengurangan");
                materi.setIsiMateri("Dasar penjumlahan dan pengurangan untuk kelas SD.");
                materi.setSumberReferensi("Buku SD Matematika Dasar");

                latihanSoal = new LatihanSoal();
                latihanSoal.setKodeSoal("SOAL-SD-01");
                latihanSoal.setPertanyaan("Berapakah 2 + 2?");
                latihanSoal.setPilihanJawaban("A. 3\nB. 4\nC. 5");
                latihanSoal.setKunciJawaban("B");
                break;

            case "SMP":
                pembelajaran.setNamaMataPelajaran("Fisika Dasar");
                pembelajaran.setKodeMataPelajaran("PHYS-SMP");
                materi.setJudulMateri("Hukum Newton");
                materi.setIsiMateri("Penjelasan dasar tentang hukum Newton 1, 2, dan 3.");
                materi.setSumberReferensi("Buku SMP Fisika Dasar");

                latihanSoal = new LatihanSoal();
                latihanSoal.setKodeSoal("SOAL-SMP-01");
                latihanSoal.setPertanyaan("Apa hukum Newton 1?");
                latihanSoal.setPilihanJawaban("A. Gaya = Massa x Percepatan\nB. Benda diam akan tetap diam\nC. Setiap aksi ada reaksi");
                latihanSoal.setKunciJawaban("B");
                break;

            case "SMA":
                pembelajaran.setNamaMataPelajaran("Kimia");
                pembelajaran.setKodeMataPelajaran("CHEM-SMA");
                materi.setJudulMateri("Ikatan Kimia");
                materi.setIsiMateri("Penjelasan tentang ikatan ionik dan kovalen.");
                materi.setSumberReferensi("Buku SMA Kimia");

                latihanSoal = new LatihanSoal();
                latihanSoal.setKodeSoal("SOAL-SMA-01");
                latihanSoal.setPertanyaan("Ikatan ionik terjadi karena?");
                latihanSoal.setPilihanJawaban("A. Transfer elektron\nB. Berbagi elektron\nC. Tidak ada elektron");
                latihanSoal.setKunciJawaban("A");
                break;

            case "SMK":
                pembelajaran.setNamaMataPelajaran("Pemrograman Dasar");
                pembelajaran.setKodeMataPelajaran("CS-SMK");
                materi.setJudulMateri("Algoritma dan Flowchart");
                materi.setIsiMateri("Penjelasan tentang cara membuat algoritma dan flowchart.");
                materi.setSumberReferensi("Buku SMK Pemrograman Dasar");

                latihanSoal = new LatihanSoal();
                latihanSoal.setKodeSoal("SOAL-SMK-01");
                latihanSoal.setPertanyaan("Apa simbol untuk proses dalam flowchart?");
                latihanSoal.setPilihanJawaban("A. Persegi Panjang\nB. Lingkaran\nC. Belah Ketupat");
                latihanSoal.setKunciJawaban("A");
                break;

            case "KULIAH":
                pembelajaran.setNamaMataPelajaran("Pemrograman Berorientasi Objek");
                pembelajaran.setKodeMataPelajaran("CS-UNI");
                materi.setJudulMateri("Konsep Dasar OOP");
                materi.setIsiMateri("Penjelasan tentang class, object, inheritance, dan polymorphism.");
                materi.setSumberReferensi("Buku Java Programming");

                latihanSoal = new LatihanSoal();
                latihanSoal.setKodeSoal("SOAL-UNI-01");
                latihanSoal.setPertanyaan("Apa itu Polymorphism?");
                latihanSoal.setPilihanJawaban("A. Kemampuan objek berubah bentuk\nB. Pewarisan sifat\nC. Pengkapsulan data");
                latihanSoal.setKunciJawaban("A");
                break;

            default:
                System.out.println("Jenjang pendidikan tidak dikenali.");
                scanner.close();
                return;
        }

        System.out.println("\n--- Informasi Pembelajaran ---");
        pembelajaran.tampilkanInfo();

        System.out.println("\n--- Materi ---");
        materi.tampilkanMateri();

        System.out.println("\n--- Latihan Soal ---");
        System.out.println("Pertanyaan: " + latihanSoal.getPertanyaan());
        System.out.println("Pilihan Jawaban:\n" + latihanSoal.getPilihanJawaban());
        System.out.print("Masukkan Jawaban Anda: ");
        String jawabanUser = scanner.nextLine();
        latihanSoal.periksaJawaban(jawabanUser);

        scanner.close();
        
        Pembayaran pembayaran = new Pembayaran(500000, "pending", "Nadya", "Tutor A", "bukti123.png");
        pembayaran.memesanDosen();
        pembayaran.melakukanPembayaran();
        pembayaran.pembayaranDiterima();
        pembayaran.mendapatBuktiBayar();
        System.out.println("Status Pembayaran: " + pembayaran.lihatStatus());

        // Contoh transaksi refund
        Refund refund = new Refund(500000, "sukses", "Pengajuan refund karena kelas batal.", "Nadya");
        refund.membuatSuratPengajuanRefund();
        refund.dapatUangKembali();
    }
}