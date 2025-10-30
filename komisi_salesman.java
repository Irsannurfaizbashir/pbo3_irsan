package tugas_pbo4;

import java.util.Scanner;

class Salesman {
    String nama;
    double penjualan;
    double uangJasa, komisi, totalPendapatan;

    void hitungPendapatan() {
        if (penjualan <= 2000000) {
            uangJasa = 100000;
            komisi = 0.10 * penjualan;
        } else if (penjualan <= 5000000) {
            uangJasa = 200000;
            komisi = 0.15 * penjualan;
        } else {
            uangJasa = 300000;
            komisi = 0.20 * penjualan;
        }
        totalPendapatan = uangJasa + komisi;
    }

    void tampilkanData() {
        System.out.println("========================================");
        System.out.println("Nama Salesman     : " + nama);
        System.out.println("Total Penjualan   : Rp " + penjualan);
        System.out.println("Uang Jasa         : Rp " + uangJasa);
        System.out.println("Komisi            : Rp " + komisi);
        System.out.println("----------------------------------------");
        System.out.println("Total Pendapatan  : Rp " + totalPendapatan);
        System.out.println("========================================");
    }
}
public class komisi_salesman {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Salesman s = new Salesman();

        System.out.print("Masukkan nama salesman: ");
        s.nama = input.nextLine();
        System.out.print("Masukkan total penjualan hari ini (Rp): ");
        s.penjualan = input.nextDouble();

        s.hitungPendapatan();
        s.tampilkanData();
}
}