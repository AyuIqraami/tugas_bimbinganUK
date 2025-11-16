package pertemuan4.array3;

import java.util.Scanner;

public class no4 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = in.nextInt();
        }

        int X = in.nextInt();
        int count = 0;
        
        for (int data : arr) {
            if (data == X) {
                count++;
            }
        }
        System.out.println(count);

    }
}
