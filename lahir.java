package pbo7;
import java.util.Scanner;

public class lahir {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        tebakLahir t = new tebakLahir();

        System.out.print("Masukkan Bulan Lahir (1–12): ");
        int bulan = sc.nextInt();

        System.out.print("Masukkan Tanggal Lahir (1–31): ");
        int tanggal = sc.nextInt();

        int hasil = t.hitungKode(bulan, tanggal);
        System.out.println("Kode lahir = " + hasil);
    }
}