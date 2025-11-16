package pertemuan4.array3;

import java.util.Scanner;

public class no8 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int k = in.nextInt();
        int[] arr = new int[n];
        int[] rotasi = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = in.nextInt();
        }
        for (int i = 0; i < arr.length; i++) {
            rotasi[i] = arr[(i + k) % n];
        }
        for (int data : rotasi) {
            System.out.print(data + " ");
        }
        System.out.println();
    }
}
