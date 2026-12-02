class Kasir {
    double total;

    // Hanya harga barang (jumlah = 1, diskon = 0)
    Kasir(double harga) {
        this.total = harga;
    }

    // Harga barang dan jumlah barang (diskon = 0)
    Kasir(double harga, int jumlah) {
        this.total = harga * jumlah;
    }

    // Harga barang, jumlah barang, dan diskon (persen, misal 10 untuk 10%)
    Kasir(double harga, int jumlah, double diskonPersen) {
        double subtotal = harga * jumlah;
        this.total = subtotal - (subtotal * diskonPersen / 100.0);
    }

    double getTotal() {
        return total;
    }
}

public class program_Kasir {
    public static void main(String[] args) {
        Kasir k1 = new Kasir(15000);
        Kasir k2 = new Kasir(15000, 3);
        Kasir k3 = new Kasir(15000, 3, 10);

        System.out.println("Total 1 (harga saja): " + k1.getTotal());
        System.out.println("Total 2 (harga + jumlah): " + k2.getTotal());
        System.out.println("Total 3 (harga + jumlah + diskon 10%): " + k3.getTotal());
    }
}