import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class mahasiswa {
    public static void main(String[] args) throws IOException{
        String nim, nama, matkul;
        int uts, uas;

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Nama\t\t:");
        nama = br.readLine();
        System.out.print("NIM\t\t:");
        nim = br.readLine();
        System.out.print("Nama Mata Kuliah\t:");
        matkul = br.readLine();
        System.out.print("Nilai UTS\t:");
        uts = Integer.parseInt(br.readLine());
        System.out.print("Nilai UAS\t:");
        uas = Integer.parseInt(br.readLine());

        db_mahasiswa hasil = new db_mahasiswa(nim, nama, matkul, uts, uas);
        System.out.println("\n-------------PROGRAM PENGHITUNGAN BIAYA SKS-------------\n");
        System.out.println("NAMA \t\t\t: " + hasil.nama);
        System.out.println("NIM \t\t\t: " + hasil.nim);
        System.out.println("Matakuliah \t\t: " + hasil.matkul);
        System.out.println("NIlai UTS \t\t: " + hasil.uts);
        System.out.println("NIlai UAS \t\t: " + hasil.uas);
        System.out.println("Nilai Akhir \t: " + hasil.akhir());
        System.out.println("-------------TERIMAKASIH-------------");
    }
}
