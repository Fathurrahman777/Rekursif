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

    static int jumlahIteratif(int n, boolean isGanjil) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            int bil = isGanjil ? (2 * i - 1) : (2 * i);
            System.out.print(bil);
            if ( i < n) {
                System.out.print(" + ");
            }
            total += bil;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Absen Ganjil: ");
        System.out.print("Masukkan N: ");
        int nGanjil = sc.nextInt();

        System.out.println("Rekursif: ");
        System.out.println(" = " + jumlahRekursif(nGanjil, true));
        System.out.println("Iteratif: ");
        System.out.println(" = " + jumlahIteratif(nGanjil, true));

        System.out.println();

        System.out.println("Absen genap: ");
        System.out.print("Masukkan N: ");
        int nGenap = sc.nextInt();
        System.out.println("Rekursif: ");
        System.out.println(" = " + jumlahRekursif(nGenap, false));
        System.out.println("Iteratif: ");
        System.out.println(" = " + jumlahIteratif(nGenap, false));
    }
}