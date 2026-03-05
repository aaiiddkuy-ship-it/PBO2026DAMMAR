/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Pertemuan2;

/**
 *
 * @author TUF
 */
public class Mahasiswa {
     public String nama;
    public String nim;
    public int umur;
    
     public void cetakBiodata(){
        System.out.println("====================");
        System.out.println("Nama: "+nama);
        System.out.println("NIM: "+nim);
        System.out.println("Umur: "+umur);
        System.out.println("====================");
    }
     
        public void sapa(String yangDiSapa){
        System.out.println("====================");
        System.out.println("Assalamualaikum "+yangDiSapa);
        System.out.println("Nama saya "+nama);
        System.out.println("====================");
    }
        
        
         public double nilaiAngka(double UAS, double UTS, double tugas, double kuis){
        double nilaiAkhir = 0.3*UAS+0.3*UTS+0.2*tugas+0.2*kuis;
        return nilaiAkhir;
    }
         
          public double nilaiAngka(double UAS, double UTS){
        double nilaiAkhir = 0.6*UAS+0.4*UTS;
        return nilaiAkhir;
    }
          

    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
}
