/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg127_kuis_pbo_e;

/**
 *
 * @author Lab Informatika
 */
public class Tujuan {
    private String jalan;
    private String kota;
    private String kodePos;
    
    public Tujuan(String jalan, String kota, String kodePos){
        this.jalan = jalan;
        this.kota = kota;
        this.kodePos = kodePos;
    }
    
    public String getDetailTujuan(){
        return jalan + ", " + kota + " - KodePos: " + kodePos;
    }
}
