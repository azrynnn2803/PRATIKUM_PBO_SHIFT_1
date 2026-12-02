class DeretBarisan {
    int[] angka;

    DeretBarisan(int[] angka) {
        this.angka = angka;
    }
}

public class soal7 {
    static void isiBarisan(DeretBarisan b, int awal, int jumlahData) {
        int nilai = awal;
        for (int i = 0; i < jumlahData; i++) {
            b.angka[i] = nilai;
            nilai *= 2;
        }
    }

    public static void main(String[] args) {
        int jumlah = 5;
        DeretBarisan b = new DeretBarisan(new int[jumlah]);
        isiBarisan(b, 6, jumlah);

        for (int i = 0; i < b.angka.length; i++) {
            System.out.print(b.angka[i]);
            if (i < b.angka.length - 1) System.out.print(", ");
        }
        System.out.println();
    }
}