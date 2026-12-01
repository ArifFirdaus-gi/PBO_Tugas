package pertemuan8;

import java.util.Scanner;

public class Tugas3 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Program mengubah bilangan bulat - bilangan biner:");
        System.out.print("Masukkan bilangan bulat: ");
        int bulat = s.nextInt();
        
        String biner = "";
        
        if(bulat % 2 == 0){
            biner = "0";
        }else{  
            while(bulat > 0){
                biner = (bulat % 2) + biner;
                bulat /= 2;
            }
        }
        System.out.println("Bilangan Binernya: " + biner);
    }
    
    
}
