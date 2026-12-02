import java.util.Scanner;

class Pangkat {
    long hitung(int basis, int eksponen) {
        long hasil = 1;
        for (int i = 0; i < eksponen; i++) {
            hasil *= basis;
        }
        return hasil;
    }
}

public class bilangan_Berpangkat {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Basis: ");
        int b = in.nextInt();
        System.out.print("Pangkat: ");
        int p = in.nextInt();

        Pangkat pkt = new Pangkat();
        System.out.println("Hasil: " + pkt.hitung(b, p));
    }
}