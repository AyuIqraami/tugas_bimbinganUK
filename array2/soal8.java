package pertemuan4.array2;

import java.util.Scanner;

public class soal8 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int[] A = new int[n];
        int[] B = new int[n];
        int[] C = new int[n];

        System.out.print("A: ");
        for (int i = 0; i < A.length; i++) {
            A[i] = in.nextInt();
        }
        System.out.print("B: ");
        for (int i = 0; i < B.length; i++) {
            B[i] = in.nextInt();
        }
        for (int i = 0; i < n; i++) {
            C[i] = A[i] + B[i];
        }
        System.out.print("C: ");
        for (int i = 0; i < C.length; i++) {
            System.out.print(C[i] + " ");
        }
        System.out.println();

    }
}
