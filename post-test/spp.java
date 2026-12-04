public class spp {
    
    String nama, nim;
    int sks;
    int biaya_lsks;

    public spp (String nilai_nama, String nilai_nim, int nilai_sks, int nilia_biaya_lsks) {
        this.nama = nilai_nama;
        this.nim = nilai_nim;
        this.sks = nilai_sks;
        this.biaya_lsks = nilia_biaya_lsks;
    }

    public int hitung () {
        return sks * biaya_lsks;
    }
}
