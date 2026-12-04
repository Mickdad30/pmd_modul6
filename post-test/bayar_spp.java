
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class bayar_spp {
    public static void main(String[] args) throws IOException{
        String nama, nim;
        int sks;
        int biaya_lsks;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Nama\t\t:");
        nama = br.readLine();
        System.out.print("NIM\t\t:");
        nim = br.readLine();
        System.out.print("JML SKS\t:");
        sks = Integer.parseInt(br.readLine());
        System.out.print("Biaya per SKS\t:");
        biaya_lsks = Integer.parseInt(br.readLine());

        spp bayar = new spp(nama, nim, sks, biaya_lsks);
        System.out.println("\n-------------PROGRAM PENGHITUNGAN BIAYA SKS-------------\n");
        System.out.println("NAMA \t\t\t: " + bayar.nama);
        System.out.println("NIM \t\t\t: " + bayar.nim);
        System.out.println("JUMLAH SKS \t\t: " + bayar.sks);
        System.out.println("BIAYA PER SKS \t\t: " + biaya_lsks);
        System.out.println("TOTAL BIAYA SKS \t: " + bayar.hitung());
        System.out.println("-------------TERIMAKASIH-------------");
    }
}
