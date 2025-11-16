package pertemuan4.array2;

import java.util.Scanner;

public class soal1 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int[] data = new int[n];

        int genap = 0;
        int ganjil = 0;

        for (int i = 0; i < data.length; i++) {
            data[i] = in.nextInt();

        }
        for (int b : data) {
            if (b % 2 == 0) {
                genap++;

            } else {
                ganjil++;
            }

        }
        System.out.println("Jumlah bilangan genap = " + genap);
        System.out.println("Jumlah bilangan ganjil = " + ganjil);

    }
}
