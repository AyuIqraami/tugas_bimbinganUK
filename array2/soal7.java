package pertemuan4.array2;

import java.util.Scanner;

public class soal7 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int[] arr = new int[n];
        boolean terurut = true;

        for (int i = 0; i < arr.length; i++) {
            arr[i] = in.nextInt();
        }
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                terurut = false;
                break;
            }
        }
        if (terurut) {
            System.out.println("Array sudah terurut naik");
        }else{
            System.out.println("Array belum terurut naik");
        }
    }
}
