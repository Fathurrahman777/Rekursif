import java.util.Scanner;
public class Tugas2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan harga awal: ");
        double hargaAwal = sc.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        int jmlTahapan = sc.nextInt();

        double hargaAkhir = hitungDiskon(hargaAwal, jmlTahapan);
        System.out.println("Harga akhir: " + hargaAkhir);

    }

    static double hitungDiskon(double harga, int tahapan) {
        if ( tahapan == 0) {
            return harga;
        } else {
            double hargaBaru = 0.9 * hitungDiskon(harga, tahapan - 1);
            System.out.println("Harga setelah diskon tahap " + tahapan + ": " + hargaBaru);
            return hargaBaru;
        }
    }

}
