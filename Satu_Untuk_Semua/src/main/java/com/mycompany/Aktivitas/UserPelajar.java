/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.Aktivitas;
import com.mycompany.datadiri.*;
/**
 *
 * @author timot
 */
public class UserPelajar 
{
    private String sekolah;
    private String course;
    private String tutor;

    public void memilihTutor(String tutor) {
        this.tutor = tutor;
        System.out.println("Tutor chosen: " + tutor);
    }

    public void menghubungiViaChat() {
        System.out.println("Chatting with tutor");
    }

    public void melakukanPembayaran(int uang) {
        System.out.println("Payment of " + uang + " made");
    }
}
