package pertemuan8;

import java.util.Scanner;

public class Tugas1 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        System.out.println("Program menentukan nilai faktorial:");
        System.out.print("Masukkan nilai yang akan di faktorialkan:");
        int faktorial = s.nextInt();
        int hasil = 1;
        
        for(int i = faktorial; i >= 1; i--){
            hasil *= i;
        }
        
        System.out.println("Hasil nilai faktorial dari " + faktorial + " adalah " + hasil);
    }
}
