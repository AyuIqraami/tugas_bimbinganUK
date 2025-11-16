package pertemuan4.array2;

import java.util.Scanner;

public class soal10 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int[] arr = new int[n];
        int[] moveOn = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = in.nextInt();
        }
        System.out.print("Array awal: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        for (int i = 0; i < n - 1; i++) {
            moveOn[i] = arr[i + 1];
        }
        moveOn[n - 1] = arr[0];

        System.out.print("Hasil: ");
        for (int i = 0; i < n; i++) {
            System.out.print(moveOn[i] + " ");
        }
        System.out.println();
    }
}
