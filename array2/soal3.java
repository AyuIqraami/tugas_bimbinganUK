package pertemuan4.array2;

import java.util.Scanner;

public class soal3 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = in.nextInt();
        }
        int x = in.nextInt();
        System.out.print("Angka "+x+" ditemukan pada indeks: ");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                System.out.print(i+" ");
            }
        }
        System.out.println();

    }
}
