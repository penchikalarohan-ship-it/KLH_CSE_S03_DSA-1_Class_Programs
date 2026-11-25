import java.util.Scanner;

public class ArrayMaxMin {

    static int findMax(int a[]) {
        int max = a[0];

        for (int i = 1; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
            }
        }
        return max;
    }

    static int findMin(int a[]) {
        int min = a[0];

        for (int i = 1; i < a.length; i++) {
            if (a[i] < min) {
                min = a[i];
            }
        }
        return min;
    }

    public static void main(String args[]) {
        try (Scanner sc = new Scanner(System.in)) {

            int a[] = new int[5];

            System.out.println("Enter 5 elements:");

            for (int i = 0; i < 5; i++) {
                a[i] = sc.nextInt();
            }

            System.out.println("Maximum = " + findMax(a));
            System.out.println("Minimum = " + findMin(a));
        }
    }
}
