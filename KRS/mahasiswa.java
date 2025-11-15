package KRS;

import java.util.ArrayList;

public class mahasiswa {

    private String nim;
    private String nama;
    private ArrayList<matakuliah> daftarMK;
    private int totalSKS;

    public mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.daftarMK = new ArrayList<>();
        this.totalSKS = 0;
    }

    public boolean tambahMK(matakuliah mk) {
        if (totalSKS + mk.getSks() > 24) {
            return false;
        }
        daftarMK.add(mk);
        totalSKS += mk.getSks();
        return true;
    }

    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public ArrayList<matakuliah> getDaftarMK() {
        return daftarMK;
    }

    public int getTotalSKS() {
        return totalSKS;
    }
}