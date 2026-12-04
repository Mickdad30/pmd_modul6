public class balok {
    double panjang;
    double lebar;
    double tinggi;
    public static void main(String[] args) {
        double volume;
        balok b1 = new balok();
        b1.panjang = 7;
        b1.lebar = 4;
        b1.tinggi = 5;

        volume = b1.panjang * b1.lebar * b1.tinggi;
        System.out.println("Volume Balok = " + volume + " cm3.");
    }
}