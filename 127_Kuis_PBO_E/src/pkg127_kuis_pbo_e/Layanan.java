/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg127_kuis_pbo_e;

/**
 *
 * @author Lab Informatika
 */
public abstract class Layanan {
    private String kodeResi;
    private Tujuan tujuan;
    protected double beratPaket;
    
    public Layanan(String kodeResi, Tujuan tujuan, double beratPaket)
            throws DataTidakValidException {
        if(beratPaket <=0){
            throw new DataTidakValidException("Berat Paket tidak boleh <= 0");
        }
        if(!kodeResi.startsWith("EXP")){
            throw new DataTidakValidException("Kode Resi harus diawali dengan EXP");
        }
        this.kodeResi = kodeResi;
        this.tujuan = tujuan;
        this.beratPaket = beratPaket;
    }
    public String getKodeResi(){
        return kodeResi;
    }
    public Tujuan getTujuan(){
        return tujuan;
    }
    public abstract double hitungHarga();
}
