package pertemuan7;

import java.util.Scanner;

public class Tugas3 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Masukkan Tanggal: ");
        int tanggal = s.nextInt();
        
        System.out.println("Pilih Bulan: ");
        System.out.println("1. Januari");
        System.out.println("2. Febriari");
        System.out.println("3. Maret");
        System.out.println("4. April");
        System.out.println("5. Mei");
        System.out.println("6. Juni");
        System.out.println("7. Juli");
        System.out.println("8. Agustus");
        System.out.println("9. September");
        System.out.println("10. Oktober");
        System.out.println("11. November");
        System.out.println("12. Desember");
        System.out.print("Masukkan Bulan: ");
        int bulan = s.nextInt();
        bulan *= 100;
        
        int hasil = bulan + tanggal;
        
        System.out.println("Hasil Akhirnya: " + hasil);
    }
}
