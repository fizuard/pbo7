package pbo7;

public class akademik {
    public static void main(String[] args) {

        dosen d = new dosen("Sutono");
        mhs m = new mhs("Hafiz Alief Alfarizi");
        staff s = new staff("Om Ebed");

        System.out.println("Data Civitas Akademika Fakultas Teknik");
        d.tampil();
        System.out.println();
        m.tampil();
        System.out.println();
        s.tampil();
    }
}