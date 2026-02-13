import java.util.Scanner;
public class NilaiAkhirMahasiswa {
    public static double hitungNilai(double tugas, double kuis, double uts, double uas) {
        double akhir = (tugas * 0.2) +
                       (kuis * 0.2) +
                       (uts * 0.3) +
                       (uas * 0.3);
        return akhir;
    }
    public static String[] konversiNilai(double akhir) {
        String huruf;
        String keterangan;

        if (akhir > 80 && akhir <= 100) {
            huruf = "A";
            keterangan = "Sangat Baik";
        } else if (akhir > 73) {
            huruf = "B+";
            keterangan = "Lebih dari Baik";
        } else if (akhir > 65) {
            huruf = "B";
            keterangan = "Baik";
        } else if (akhir > 60) {
            huruf = "C+";
            keterangan = "Lebih dari Cukup";
        } else if (akhir > 50) {
            huruf = "C";
            keterangan = "Cukup";
        } else if (akhir > 39) {
            huruf = "D";
            keterangan = "Kurang";
        } else {
            huruf = "E";
            keterangan = "Gagal";
        }
        return new String[]{huruf, keterangan};
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] komponen = {"Tugas", "Kuis", "UTS", "UAS"};
        double[] nilai = new double[4];

        System.out.println("===================================");
        System.out.println("   Program Menghitung Nilai Akhir  ");
        System.out.println("===================================");

        for (int i = 0; i < 4; i++) {
            System.out.print("Masukkan Nilai " + komponen[i] + " : ");
            nilai[i] = input.nextDouble();

            if (nilai[i] < 0 || nilai[i] > 100) {
                System.out.println("===================================");
                System.out.println("nilai tidak valid");
                input.close();
                return;
            }
        }
        System.out.println("===================================");
        double nilaiAkhir = hitungNilai(nilai[0], nilai[1], nilai[2], nilai[3]);

        String[] hasil = konversiNilai(nilaiAkhir);

        String huruf = hasil[0];
        String keterangan = hasil[1];

        String status;

        if (huruf.equals("A") || huruf.equals("B+") ||
            huruf.equals("B") || huruf.equals("C+") ||
            huruf.equals("C")) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }
        System.out.printf("Nilai Akhir : %.1f\n", nilaiAkhir);
        System.out.println("Nilai Huruf : " + huruf);
        System.out.println("Kualifikasi : " + keterangan);
        System.out.println("===================================");
        System.out.println("SELAMAT ANDA " + status);
        input.close();
    }
}
