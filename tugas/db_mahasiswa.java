


public class db_mahasiswa {
    String nim, nama, matkul;
    int uts, uas;

    public db_mahasiswa(String nim, String nama, String matkul, int uts, int uas) {
        this.nim = nim;
        this.nama = nama;
        this.matkul = matkul;
        this.uts = uts;
        this.uas = uas;
    }

    public int akhir () {
        return (uts * uas) / 2;
    }
}
