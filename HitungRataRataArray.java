package tugasPROGDAS;
import java.util.Scanner;
public class HitungRataRataArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("===PROGRAM HITUNG RATA RATA ARRAY KELOMPOK 01===");
        System.out.print("Masukkan jumlah angka: ");
        int n = scanner.nextInt();
        double[] angka = new double[n];

        System.out.println("Masukkan angka-angka:");
        for (int i = 0; i < n; i++) {
            angka[i] = scanner.nextDouble();
        }

        double total = 0;
        for (int i = 0; i < n; i++) {
            total += angka[i];
        }

        double rataRata = total / n;
        System.out.println("Rata-rata: " + rataRata);
        scanner.close();
    }
}
