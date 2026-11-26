package pertemuan7;

public class Tugas5 {
    public static int hitungPangkat(int basis, int eksponen) {
        if (eksponen == 0) {
            return 1;
        }    
        return basis * hitungPangkat(basis, eksponen - 1);
    }

    public static void main(String[] args) {
        int basis = 2;
        int eksponen = 4;
        System.out.println(basis + "^" + eksponen + " = " + hitungPangkat(basis, eksponen));
    }
}