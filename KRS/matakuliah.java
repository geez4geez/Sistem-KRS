package KRS;

public class matakuliah {

    private String kode;
    private String namaMK;
    private int sks;

    public matakuliah(String kode, String namaMK, int sks) {
        this.kode = kode;
        this.namaMK = namaMK;
        this.sks = sks;
    }

    public String getKode() {
        return kode;
    }

    public String getNamaMK() {
        return namaMK;
    }

    public int getSks() {
        return sks;
    }
}