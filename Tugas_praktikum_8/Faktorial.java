    import java.util.Scanner;

    class berhitung{
        int hitung(int n){
            int hasil = 1;
            for(int i = 2; i <= n; i++){
                hasil *= i;
            }
            return hasil;
        }
    }
    
public class Faktorial {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukan angka: ");
        int n = in.nextInt();
        
        berhitung f = new berhitung();
        System.out.println("Hasil Faktorial : " + f.hitung(n));
    }
}
