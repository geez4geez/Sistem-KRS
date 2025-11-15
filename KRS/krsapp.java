package KRS;

import java.util.Scanner;

public class krsapp {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("APLIKASI KRS MAHASISWA");
        System.out.print("Masukkan Nama : ");
        String nama = in.nextLine();
        System.out.print("Masukkan NIM : ");
        String nim = in.nextLine();

        mahasiswa mhs = new mahasiswa(nim, nama);

        System.out.println("Total SKS sekarang: " + mhs.getTotalSKS() + " / 24");
        System.out.println("Masukkan JUMLAH mata kuliah yang diambil: ");
        int jumlah = Integer.parseInt(in.nextLine());

        for (int i = 0; i < jumlah; i++) {
            System.out.println();
            System.out.print("Kode MK: ");
            String kode = in.nextLine();

            System.out.print("Nama Mata Kuliah: ");
            String namaMK = in.nextLine();

            System.out.print("Jumlah SKS: ");
            int sks = Integer.parseInt(in.nextLine());

            matakuliah mk = new matakuliah(kode, namaMK, sks);

            if (mhs.tambahMK(mk)) {
                System.out.println("Mata kuliah berhasil ditambahkan.");
            } else {
                System.out.println("Gagal menambahkan: SKS melebihi batas 24.");
            }

            System.out.println("\nTotal SKS sekarang: " + mhs.getTotalSKS() + " / 24");
        }

        System.out.println("\n=========================================================");
        System.out.println("              Kartu Rencana Studi Mahasiswa                ");
        System.out.println("Nama : " + mhs.getNama());
        System.out.println("NIM  : " + mhs.getNim());
        System.out.println("------------------------------------------------------------");
        System.out.println("Kode     | Nama Mata Kuliah                    |  SKS");
        System.out.println("------------------------------------------------------------");

        for (matakuliah mk : mhs.getDaftarMK()) {
            System.out.printf("%-8s | %-35s | %2d SKS\n",
                    mk.getKode(),
                    mk.getNamaMK(),
                    mk.getSks());
        }

        System.out.println("------------------------------------------------------------");
        System.out.println("Total SKS: " + mhs.getTotalSKS());
        System.out.println("                                   Tanda Tangan             ");
        System.out.println("                               Ketua Program Studi          ");
        System.out.println("\n=========================================================");

        in.close();
    }
}