package pertemuan4.array3;

import java.util.Scanner;

public class no7 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int[] arr = new int[n];
        boolean palindrom = true;

        for (int i = 0; i < arr.length; i++) {
            arr[i] = in.nextInt();
        }
        for (int i = 0; i < arr.length / 2; i++) {
            if (arr[i] != arr[n - 1 - i]) {
                palindrom = false;
                break;
            }
        }
        if (palindrom) {
            System.out.println("YA");
        } else {
            System.out.println("TIDAK");
        }
    }
}
