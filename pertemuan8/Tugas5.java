package pertemuan8;

public class Tugas5 {
    public static void main(String[] args) {
        System.out.println("Program menghitung luas bidang hitam:");
        PersegiPanjang pp = new PersegiPanjang();
        pp.pSeluruh = 10;
        pp.lSeluruh = 5;
        pp.pPutih = 8;
        pp.lPutih = 4;
        pp.luasHitam(pp.pSeluruh, pp.lSeluruh, pp.pPutih, pp.lPutih);
    }
    
    
}

class PersegiPanjang{
    int pSeluruh, lSeluruh, pPutih, lPutih;
    
    void luasHitam(int pSeluruh, int lSeluruh, int pPutih, int lPutih){
        int luasSeluruh = pSeluruh * lSeluruh;
        int luasPutih = pPutih * lPutih;
        int luasHitam = luasSeluruh - luasPutih;
        
        System.out.println("Luas Seluruh: " + luasSeluruh);
        System.out.println("Luas bidang putih: " + luasPutih);
        System.out.println("Luas bidang hitam: " + luasSeluruh + " - " + luasPutih + " = " + luasHitam);
    }
}