package pertemuan7;

public class Tugas2 {
    public static void main(String[] args) {
        PersegiPanjang pl = new PersegiPanjang();
        pl.hitungKeliling(5, 3);
    }
}

class PersegiPanjang{
    int p, l;
    
    void hitungKeliling(int p, int l){
        this.p = p;
        this.l = l;
        
        System.out.println("Keliling Persegi Panjang: " + ((2 * p) + (2 * l)));
    }
}