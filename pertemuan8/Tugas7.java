package pertemuan8;

public class Tugas7 {
    public static void main(String[] args) {
        Angka a1= new Angka(6);
        a1.change(a1);
    }
}

class Angka{
    int bilangan;
    Angka(int bilangan){
        this.bilangan = bilangan;
    }
    void change(Angka a){
        for(int i = 0; i < 5; i++){
            if(i == 0){
                System.out.println(bilangan + " ");
            }else{
                System.out.println((bilangan *= 2) + " ");
            }
        }
    }
}

