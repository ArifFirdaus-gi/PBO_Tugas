package pertemuan7;

public class Tugas4 {
    public static void main(String[] args) {
        SumpahPemuda sp = new SumpahPemuda();
        
        System.out.println("Pertama:");
        System.out.println(sp.teks);
        sp.sumpah1();
        System.out.println("Kedua:");
        System.out.println(sp.teks);
        sp.sumpah2();
        System.out.println("Ketiga:");
        System.out.println(sp.teks);
        sp.sumpah3();
    }
    
}

class SumpahPemuda{
    String teks = "Kami putra dan putri Indonesia";
    
    void sumpah1(){
        System.out.println("mengaku bertumpah darah yang satu, Tanah Indonesia");
    }
    void sumpah2(){
        System.out.println("mengaku berbangsa yang satu, Bangsa Indonesia");
    }
    void sumpah3(){
        System.out.println("menjunjung bahasa persatuan, Bahasa Indonesia");
    }
}
