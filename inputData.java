package pbo7;
import java.util.Scanner;

public class inputData {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan Nama  : ");
        String nama = sc.nextLine();

        System.out.print("Masukkan NPM   : ");
        String npm = sc.nextLine();

        System.out.print("Masukkan Kelas : ");
        String kelas = sc.nextLine();

        mahasiswa m = new mahasiswa(nama, npm, kelas);

        m.tampilkan();
    }
}