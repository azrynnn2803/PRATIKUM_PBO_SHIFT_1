import java.util.Scanner;

class KonversiBiner {
    String keBiner(int angka) {
        if (angka == 0) return "0";
        String biner = "";
        int n = angka;
        while (n > 0) {
            biner = (n % 2) + biner;
            n /= 2;
        }
        return biner;
    }
}

public class bilangan_bulat_biner {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat: ");
        int angka = in.nextInt();

        KonversiBiner kb = new KonversiBiner();
        System.out.println("Biner: " + kb.keBiner(angka));
    }
}