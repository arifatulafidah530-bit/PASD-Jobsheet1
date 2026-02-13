import java.util.Scanner;
public class JadwalKuliah {
    static Scanner input = new Scanner(System.in);

    public static void inputJadwal(String[][] jadwal, int n) {

        for (int i = 0; i < n; i++) {

            System.out.println("Data Jadwal ke-" + (i + 1));

            System.out.print("Nama Mata Kuliah : ");
            jadwal[i][0] = input.nextLine();

            System.out.print("Ruang            : ");
            jadwal[i][1] = input.nextLine();

            System.out.print("Hari             : ");
            jadwal[i][2] = input.nextLine();

            System.out.print("Jam              : ");
            jadwal[i][3] = input.nextLine();

            System.out.println();
        }
    }
    public static void tampilSemua(String[][] jadwal, int n) {

        System.out.println("\n=== SEMUA JADWAL ===");

        for (int i = 0; i < n; i++) {
            System.out.println(jadwal[i][0] + " | "
                    + jadwal[i][1] + " | "
                    + jadwal[i][2] + " | "
                    + jadwal[i][3]);
        }
    }
    public static void cariHari(String[][] jadwal, int n) {

        System.out.print("\nMasukkan hari yang dicari: ");
        String cari = input.nextLine();

        System.out.println("Jadwal pada hari " + cari + ":");

        for (int i = 0; i < n; i++) {
            if (jadwal[i][2].equalsIgnoreCase(cari)) {
                System.out.println(jadwal[i][0] + " | "
                        + jadwal[i][1] + " | "
                        + jadwal[i][3]);
            }
        }
    }
    public static void cariMatkul(String[][] jadwal, int n) {

        System.out.print("\nMasukkan nama mata kuliah: ");
        String cari = input.nextLine();

        for (int i = 0; i < n; i++) {
            if (jadwal[i][0].equalsIgnoreCase(cari)) {
                System.out.println("Ditemukan:");
                System.out.println(jadwal[i][0] + " | "
                        + jadwal[i][1] + " | "
                        + jadwal[i][2] + " | "
                        + jadwal[i][3]);
            }
        }
    }
    public static void main(String[] args) {

        System.out.print("Jumlah jadwal: ");
        int n = input.nextInt();
        input.nextLine();

        String[][] jadwal = new String[n][4];

        inputJadwal(jadwal, n);
        tampilSemua(jadwal, n);
        cariHari(jadwal, n);
        cariMatkul(jadwal, n);
    }
}