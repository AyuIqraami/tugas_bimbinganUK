package pertemuan4.array2;

import java.util.Scanner;

public class soal4 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int arr = in.nextInt();
        int[] data = new int[arr];

        int p = 0;
        int n = 0;
        int nol = 0;

        for (int i = 0; i < data.length; i++) {
            data[i] = in.nextInt();

        }

        for (int b : data) {
            if (b < 0) {
                p++;
            } else if (b > 0) {
                n++;
            } else {
                nol++;
            }

        }
        System.out.println("Positif = " + p);
        System.out.println("negatif = " + n);
        System.out.println("nol = " + nol);
    }
}
