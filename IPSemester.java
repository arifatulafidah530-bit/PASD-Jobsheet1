import java.util.Scanner;

public class IPSemester {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] mk = {
            "Pancasila",
            "Konsep Teknologi Informasi",
            "Critical Thinking dan Problem Solving",
            "Matematika Dasar",
            "Bahasa Inggris",
            "Dasar Pemrograman",
            "Praktikum Dasar Pemrograman",
            "Keselamatan dan Kesehatan Kerja"
        };

        int[] sks = {2, 3, 2, 3, 2, 3, 2, 2};

        double[] nilaiAngka = new double[mk.length];
        String[] nilaiHuruf = new String[mk.length];
        double[] nilaiMutu = new double[mk.length];

        System.out.println("Program Menghitung IP Semester");
        System.out.println("==============================");

        for (int i = 0; i < mk.length; i++) {
            System.out.print("masukkan nilai Angka untuk MK " + mk[i] + ": ");
            nilaiAngka[i] = input.nextDouble();

            if (nilaiAngka[i] > 80 && nilaiAngka[i] <= 100) {
                nilaiHuruf[i] = "A";
                nilaiMutu[i] = 4.0;
            } else if (nilaiAngka[i] > 73) {
                nilaiHuruf[i] = "B+";
                nilaiMutu[i] = 3.5;
            } else if (nilaiAngka[i] > 65) {
                nilaiHuruf[i] = "B";
                nilaiMutu[i] = 3.0;
            } else if (nilaiAngka[i] > 60) {
                nilaiHuruf[i] = "C+";
                nilaiMutu[i] = 2.5;
            } else if (nilaiAngka[i] > 50) {
                nilaiHuruf[i] = "C";
                nilaiMutu[i] = 2.0;
            } else if (nilaiAngka[i] > 39) {
                nilaiHuruf[i] = "D";
                nilaiMutu[i] = 1.0;
            } else {
                nilaiHuruf[i] = "E";
                nilaiMutu[i] = 0.0;
            }
        }

        double totalNilai = 0;
        int totalSks = 0;

        for (int i = 0; i < mk.length; i++) {
            totalNilai += nilaiMutu[i] * sks[i];
            totalSks += sks[i];
        }

        double ip = totalNilai / totalSks;

        System.out.println();
        System.out.println("hasil Konversi Nilai");
        System.out.println("==============================");
        System.out.println("MK");

        System.out.printf("%-40s %-12s %-12s %-12s\n",
                "", "Nilai Angka", "Nilai Huruf", "Bobot Nilai");

        for (int i = 0; i < mk.length; i++) {
            System.out.printf("%-40s %-12.2f %-12s %-12.2f\n",
                    mk[i],
                    nilaiAngka[i],
                    nilaiHuruf[i],
                    nilaiMutu[i]);
        }

        System.out.println("==============================");
        System.out.printf("IP : %.2f\n", ip);

        input.close();
    }
}
