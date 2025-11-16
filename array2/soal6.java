package pertemuan4.array2;

import java.util.Scanner;

public class soal6 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int[] A = new int[n];
        int[] B = new int[n];
        boolean identik = true;

        for (int i = 0; i < A.length; i++) {
            A[i] = in.nextInt();
        }
        for (int i = 0; i < B.length; i++) {
            B[i] = in.nextInt();
        }

        for (int i = 0; i < n; i++) {
            if (A[i] != B[i]) {
                identik = false;
                break;
            }
        }

        if (identik) {
            System.out.println("Identik");
        } else {
            System.out.println("Tidak Identik");
        }

    }
}
