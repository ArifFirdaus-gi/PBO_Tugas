package pertemuan8;

public class Tugas6 {

    static class HasilRataRata {
        private final int jumlahData;
        private final double total;
        private final double rataRata;

        public HasilRataRata(int jumlahData, double total, double rataRata) {
            this.jumlahData = jumlahData;
            this.total = total;
            this.rataRata = rataRata;
        }

        public int getJumlahData() {
            return jumlahData;
        }

        public double getTotal() {
            return total;
        }

        public double getRataRata() {
            return rataRata;
        }
    }

    static class KalkulatorNilai {
        private final double[] nilai;

        public KalkulatorNilai(double... nilai) {
            this.nilai = nilai;
        }

        public HasilRataRata hitungRataRata() {
            if (nilai == null || nilai.length == 0) {
                return new HasilRataRata(0, 0.0, 0.0);
            }

            double total = 0.0;
            for (double n : nilai) {
                total += n;
            }

            double rataRata = total / nilai.length;
            return new HasilRataRata(nilai.length, total, rataRata);
        }
    }

    public static void main(String[] args) {
        KalkulatorNilai kalkulator = new KalkulatorNilai(80, 90, 75, 85, 90);

        HasilRataRata hasil = kalkulator.hitungRataRata();

        System.out.println("Jumlah nilai : " + hasil.getJumlahData());
        System.out.println("Total nilai  : " + hasil.getTotal());
        System.out.println("Rata-rata    : " + hasil.getRataRata());
    }
}