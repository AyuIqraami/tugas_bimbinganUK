package pertemuan4.array3;

import java.util.Scanner;

public class no3 {

     public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int[] arr = new int[n];
        int genap = 0;
        int ganjil = 0;

        for (int i = 0; i < arr.length; i++) {
            arr[i] = in.nextInt();
        }

        for (int data : arr) {
            if (data % 2 == 0) {
                genap++;
            } else {
                ganjil++;
            }
        }

        System.out.println(genap + " " + ganjil);
    }
}