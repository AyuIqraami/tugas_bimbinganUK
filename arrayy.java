package pertemuan4;

public class arrayy {

    public static void main(String[] args) {
        String[] k = {"mobil", "sepeda", "motor"};
        k[1] = "Becak";
        for (int i = 0; i < k.length; i++) {
            System.out.print(k[i]);
            if (i < k.length - 1) {
                System.out.print(", ");
            }

        }
        System.out.println();
    }
}
