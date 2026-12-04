class orang {
    String nama, gender;
    int usia;
    public String tampilNama() {
        return nama;
    }

    public void caraBerjalan() {
        System.out.println("Tangan Ditaruh Kebelakang");
    }

    int usiaSekarang() {
        return usia;
    }
}

public class data_diri {
    public static void main(String[] args) {
        orang org = new orang();
        org.nama = "Hana";
        org.usia = 25;
        System.out.println("Nama : " + org.tampilNama());
        System.out.println("Usia : " + org.usiaSekarang());
        System.out.println("Cara Berjalan");
        org.caraBerjalan();
    }
}
