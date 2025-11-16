package pertemuan4.array3;

import java.util.Scanner;

public class no9 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int[] A = new int[n];
        int[] B = new int[n];
        int[] C = new int[n];

        for (int i = 0; i < A.length; i++) {
            A[i] = in.nextInt();
        }
        for (int i = 0; i < B.length; i++) {
            B[i] = in.nextInt();
        }
        for (int i = 0; i < C.length; i++) {
            C[i] = A[i] + B[i];
        }
        for (int data : C) {
            System.out.print(data + " ");
        }
        System.out.println();
    }
}
