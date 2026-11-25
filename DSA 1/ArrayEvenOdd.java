import java.util.Scanner;

public class ArrayEvenOdd {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Size of the Array: ");
        int a = sc.nextInt();
        int arr[] = new int[a];

        System.out.println("Enter the Array Elements: ");
        for(int i = 0; i < a; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Array Elements: ");
        for(int i = 0; i < a; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        System.out.println("Array Even Elements: ");
        for(int i = 0; i < a; i++) {
            if(arr[i] % 2 == 0) {
                System.out.print(arr[i] + " ");
            }
        }
        System.out.println();

        System.out.println("Array Odd Elements: ");
        for(int i = 0; i < a; i++) {
            if(arr[i] % 2 != 0) {
                System.out.print(arr[i] + " ");
            }
        }
        System.out.println();
        
        sc.close();
    }
}
