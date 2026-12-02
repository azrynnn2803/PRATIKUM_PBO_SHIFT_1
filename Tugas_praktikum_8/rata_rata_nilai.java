class Nilai {
    double[] data;
    double rataRata;

    Nilai(double[] data) {
        this.data = data;
    }

    // Mengembalikan objek Nilai yang sudah berisi hasil rata-rata
    Nilai hitungRataRata() {
        double jumlah = 0;
        for (int i = 0; i < data.length; i++) {
            jumlah += data[i];
        }
        this.rataRata = jumlah / data.length;
        return this;
    }
}

public class rata_rata_nilai {
    public static void main(String[] args) {
        double[] nilaiInput = {80, 90, 75, 85};
        Nilai n = new Nilai(nilaiInput);
        Nilai hasilObjek = n.hitungRataRata();

        System.out.println("Rata-rata: " + hasilObjek.rataRata);
    }
}