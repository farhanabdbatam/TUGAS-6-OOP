import java.util.Scanner;
import java.util.Arrays;

public class MainLocation {
    public static void main(String[] args) {
        Scanner in  = new Scanner(System.in);

        System.out.print("Masukkan banyak baris yang anda inginkan : ");
        int baris = in.nextInt();
        System.out.print("Masukkan banyak kolom yang anda inginkan : ");
        int kolom = in.nextInt();

        double[][] dor = new double[baris][kolom];

        System.out.println("Tolong isi array ini : ");
        for(int i = 0; i < dor.length; i++) {
            for(int j = 0; j < dor[i].length; j++) {
                dor[i][j] = in.nextDouble();
                in.nextLine();
            }
        }

        System.out.println("\nMatriks array yang dimasukkan:");
        for (int i = 0; i < dor.length; i++) {
            for (int j = 0; j < dor[i].length; j++) {
                System.out.printf("%.0f \t", dor[i][j]);
            }
            System.out.println();
        }
        System.out.println();

        Location lokasi = Location.cariMax(dor);

        System.out.printf("Bilangan terbesar adalah %.0f pada baris %d kolom %d", lokasi.nilaiMax, lokasi.baris,  lokasi.kolom);
    }
}
