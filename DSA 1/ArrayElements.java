import java.util.Scanner;

public class ArrayElements {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the array: ");
        int a = sc.nextInt();
        int arr[] = new int[a];

        System.out.println("Enter the Elements of the array: ");
        for(int i = 0; i < a; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Array Elements: ");
        for(int i = 0; i < a; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        System.out.println("Reverse Array Elements: ");
        for(int i = a - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
