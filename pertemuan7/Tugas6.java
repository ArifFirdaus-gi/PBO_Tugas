package pertemuan7;

public class Tugas6 {
    public static void main(String[] args) {
        Civitas d1 = new Dosen("Dr. Andi Pratama, M.T.");
        Civitas m1 = new Mahasiswa("Rina Amelia");
        Civitas s1 = new Staff("Budi Santoso");

        d1.tampilkanInfo();
        m1.tampilkanInfo();
        s1.tampilkanInfo();
    }
}

class Civitas {
    protected String nama;
    protected String status;
    protected String fakultas = "Fakultas Teknik";

    public Civitas(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }

    public void tampilkanInfo() {
        System.out.println("Nama     : " + nama);
        System.out.println("Status   : " + status);
        System.out.println("Fakultas : " + fakultas);
    }
}

class Dosen extends Civitas {
    public Dosen(String nama) {
        super(nama, "Dosen");
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("---------------------------");
    }
}

class Mahasiswa extends Civitas {
    public Mahasiswa(String nama) {
        super(nama, "Mahasiswa");
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("---------------------------");
    }
}

class Staff extends Civitas {
    public Staff(String nama) {
        super(nama, "Staff");
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("---------------------------");
    }
}
