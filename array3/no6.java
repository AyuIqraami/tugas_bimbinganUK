package pertemuan4.array3;

import java.util.Scanner;

public class no6 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int[] arr = new int[n];
        int terbesar = Integer.MIN_VALUE;
        int terbesarKedua = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            arr[i] = in.nextInt();
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > terbesar) {
                terbesar = arr[i];
            }
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > terbesarKedua && arr[i] < terbesar) {
                terbesarKedua = arr[i];
            }
        }
        System.out.println(terbesarKedua);

    }
}
