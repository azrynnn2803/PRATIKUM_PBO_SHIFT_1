class PersegiPanjang {
    int panjang;
    int lebar;

    PersegiPanjang(int panjang, int lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    int luas() {
        return panjang * lebar;
    }
}

class HitungBidang {
    int luasArsir(PersegiPanjang luar, PersegiPanjang dalam) {
        return luar.luas() - dalam.luas();
    }
}

public class bidang_berwarna_hitam {
    public static void main(String[] args) {
        PersegiPanjang bidangLuar = new PersegiPanjang(10, 5);
        PersegiPanjang bidangDalam = new PersegiPanjang(8, 4);

        HitungBidang hb = new HitungBidang();
        System.out.println("Luas bidang hitam: " + hb.luasArsir(bidangLuar, bidangDalam));
    }
}