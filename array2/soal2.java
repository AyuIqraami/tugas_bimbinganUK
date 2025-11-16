package pertemuan4.array2;

import java.util.Scanner;

public class soal2 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int arr = in.nextInt();
        int[] data = new int[arr];

        int terbesar = Integer.MIN_VALUE;
        int terbesarKedua = Integer.MIN_VALUE;

        for (int i = 0; i < data.length; i++) {
            data[i] = in.nextInt();

        }

        for (int i = 0; i < data.length; i++) {
            if (data[i] > terbesar) {
                terbesar = data[i];
            }
        }
        for (int i = 0; i < data.length; i++) {
            if (data[i] < terbesar && data[i] > terbesarKedua) {
                terbesarKedua = data[i];

            }
        }
        System.out.println("Nilai terbesar kedua = "+terbesarKedua);

    }

}

