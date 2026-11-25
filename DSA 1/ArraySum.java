import java.util.Scanner;

public class ArraySum {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Size of the Array: ");
        int a = sc.nextInt();
        int arr[] = new int[a];

        System.out.println("Enter the Elements of the Array: ");
        for(int i = 0; i < a; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Array Elements: ");
        for(int i = 0; i < a; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        int sum = 0;
        for(int i = 0; i < a; i++) {
            sum += arr[i];
        }

        System.out.println("Sum of the Array Elements: " + sum);
        sc.close();
    }
}
