package pbo7;

class mahasiswa {
    String nama;
    String npm;
    String kelas;

    mahasiswa(String nama, String npm, String kelas) {
        this.nama = nama;
        this.npm = npm;
        this.kelas = kelas;
    }

    void tampilkan() {
        System.out.println("\Data Mahasiswa");
        System.out.println("Nama : " + this.nama);
        System.out.println("NPM : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }
}