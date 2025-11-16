package pertemuan4.array2;

import java.util.Scanner;

public class soal5 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int[] arr = new int[n];

        int maks = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            arr[i] = in.nextInt();
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > maks) {
                maks = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        int range = maks - min;

        System.out.println("Rentang nilai = " + range);
    }
}
