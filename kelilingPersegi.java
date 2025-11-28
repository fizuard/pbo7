package pbo7;

public class kelilingPersegi {
    public static void main(String[] args) {
        PersegiPanjang pp = new PersegiPanjang();

        int p = 10;
        int l = 5;

        int keliling = pp.hitungKeliling(p, l);

        System.out.println("Panjang: " + p);
        System.out.println("Lebar: " + l);
        System.out.println("Keliling persegi panjang = " + keliling);
    }
}