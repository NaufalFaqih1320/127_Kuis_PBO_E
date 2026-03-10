/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg127_kuis_pbo_e;

/**
 *
 * @author Lab Informatika
 */
public class LayananInstan extends Layanan implements LayananPremium{
    public LayananInstan(String kodeResi, Tujuan tujuan, double beratPaket)
            throws DataTidakValidException {
        super(kodeResi, tujuan, beratPaket);
    }
    
    @Override
    public double hitungHarga(){
        return beratPaket * 30000;
    }
    
    @Override
    public String getEstimasiWaktu(){
        return "1 Hari Sampai";
    }
}
