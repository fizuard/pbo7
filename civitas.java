package pbo7;

class civitas {
    String nama;
    String status;

    civitas(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }

    void tampil() {
        System.out.println("Nama   : " + nama);
        System.out.println("Status : " + status);
    }
}