package pertemuan8;

import java.util.Scanner;

public class Tugas2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in); 
        System.out.println("Program nilai berpangkat:");
        System.out.print("Nilai: ");
        int nilai = s.nextInt();
        
        System.out.print("Nilai pangkat: ");
        int pangkat = s.nextInt();
        int hasil = 0;
        
        for(int i = 1; i <= pangkat; i++){
            if(hasil == 0){
                hasil = nilai;
            }else{
                hasil *= nilai;
            }
        }
        
        System.out.println("Nilai " + nilai + " dengan pangkat " + pangkat);
        System.out.println("Hasilnya adalah " + hasil);
    }
}
