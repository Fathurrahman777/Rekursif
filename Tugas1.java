import java.util.Scanner;
public class Tugas1 {
    static int jumlahRekursif(int n, boolean isGanjil) {
        if (n <= 0) {
            return 0;
        } 
        int bil = isGanjil ? (2 * n - 1) : (2 * n);
        if (n == 1) {
            System.out.print(bil);
            return bil;
        } else {
            int hasil = jumlahRekursif(n - 1, isGanjil);
            System.out.print(" + " + bil);
            return hasil + bil;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Absen Ganjil: ");
        System.out.print("Masukkan N: ");
        int nGanjil = sc.nextInt();

        System.out.println("Rekursif: ");
        System.out.println(" = " + jumlahRekursif(nGanjil, true));

        System.out.println();

        System.out.println("Absen genap: ");
        System.out.print("Masukkan N: ");
        int nGenap = sc.nextInt();

        System.out.println("Rekursif: ");
        System.out.println(" = " + jumlahRekursif(nGenap, false));
    
    }
}