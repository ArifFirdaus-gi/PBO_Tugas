package pertemuan8;

import java.util.Scanner;

public class Tugas4 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Program Kasir:");
        Pesanan p1 = new Pesanan();
        p1.harga = s.nextInt();
        p1.jumlahBarang = s.nextInt();
        p1.diskon = s.nextInt();
        
        if(p1.diskon == 0){
            if(p1.jumlahBarang == 0){
                p1.hitungHasil(p1.harga);
            }else{
                p1.hitungHasil(p1.harga, p1.jumlahBarang);
            }
        }else{
            p1.hitungHasil(p1.harga, p1.jumlahBarang, p1.diskon);
        }
    }
}

class Pesanan{
    int harga, jumlahBarang, diskon;
    
    void hitungHasil(int harga, int jumlahBarang, int diskon){
        double hasil = (harga * jumlahBarang) * diskon / 100;
        
        System.out.println("Harga yang harus dibayar: " + hasil);
    }
    void hitungHasil(int harga, int jumlahBarang){
        double hasil = (harga * jumlahBarang);
        
        System.out.println("Harga yang harus dibayar: " + hasil);    
    }
    void hitungHasil(int harga){
        double hasil = harga;
        
        System.out.println("Harga yang harus dibayar: " + hasil);
    }
}
