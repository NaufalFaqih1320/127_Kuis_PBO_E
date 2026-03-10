/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg127_kuis_pbo_e;

/**
 *
 * @author Lab Informatika
 */
import java.util.Scanner;
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        Layanan[] daftar = new Layanan[100];
        int jumlah = 0;
        int nomorLayanan = 1;
        
        String lanjut = "y";
        
        while (lanjut.equalsIgnoreCase("y")) {
            try {
                System.out.println("\n--- Input Layanan Ke-" + nomorLayanan + " ---");
                
                System.out.println("Kode Resi (Awali 'EXP')      : ");
                String kode = input.nextLine();
                
                System.out.println("Alamat Jalan                 : ");
                String jalan = input.nextLine();
                
                System.out.println("Alamat Kota                  : ");
                String kota = input.nextLine();
                
                System.out.println("Alamat KodePos               : ");
                String kodePos = input.nextLine();
                
                System.out.println("Berat Paket (kg)             : ");
                double harga = input.nextDouble();
                
                System.out.println("Layanan (1=Re, 2=VIP, 3=Ins) : ");
                int kelas = input.nextInt();
                input.nextLine();
                
                Tujuan tujuan = new Tujuan(jalan, kota, kodePos);
                Layanan layanan = null;
                
                if(kelas == 1){
                    layanan = new LayananReguler(kode, tujuan, harga);
                }
                else if(kelas == 2){
                    layanan = new LayananVIP(kode, tujuan, harga);
                }
                else if(kelas == 3){
                    layanan = new LayananInstan(kode, tujuan, harga);
                }
                
                daftar[jumlah++] = layanan;
                nomorLayanan++;
                
                System.out.println("[INFO] Layanan berhasil dibuat.");
            } 
            catch (DataTidakValidException e) {
                System.out.println("\n[DITOLAK] " + e.getMessage());
                input.nextLine();
            } 
            catch (Exception e) {
                System.out.println("\n[ERROR SYSTEM] Input berat paket harus berupa angka!");
                input.nextLine();
            }
        
            System.out.println("\nCetak Layanan lain? (y/n): ");
            lanjut = input.nextLine();
        }
        
        System.out.println("\n==================================");
        System.out.println("        REKAPITULASI LAYANAN      ");
        System.out.println("==================================");
        
        if(jumlah == 0){
            System.out.println("Bekum ada Layanan yang dibuat.");
        }
        else{
            for (int i = 0; i < jumlah; i++) {
                Layanan l = daftar[i];
                
                System.out.println("\nKode Resi    : " + l.getKodeResi());
                System.out.println("Tujuan       : " +
                        l.getTujuan().getDetailTujuan());
                System.out.println("Total Harga  : Rp " + l.hitungHarga());
                
                if(l instanceof LayananPremium){
                    LayananPremium p = (LayananPremium) l;
                    System.out.println("Estimasi     : " + p.getEstimasiWaktu());
                }
                
                System.out.println("------------------------------------");
            }
        }
        
        System.out.println("\nSesi diakhiri.");
    }
}
