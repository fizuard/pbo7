package pbo7;

class rekursif2 {
    void cetakMundur(int n) {
        if (n == 0) {
            return; 
        }

        System.out.println(n);

        cetakMundur(n - 1);
    }
}