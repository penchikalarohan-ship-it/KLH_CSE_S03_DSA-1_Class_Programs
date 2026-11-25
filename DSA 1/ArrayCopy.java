import java.util.Scanner;

public class ArrayCopy {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size of the Array: ");
        int a = sc.nextInt();
        int arr[] = new int[a];
        int copy[] = new int[a];

        System.out.println("Enter the Array Elements: ");
        for(int i = 0; i < a; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Array Elements: ");
        for(int i = 0; i < a; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        for(int i = 0; i < a; i++) {
            copy[i] = arr[i];
        }

        System.out.println("Copied Array List: ");
        for(int i = 0; i < a; i++) {
            System.out.print(copy[i] + " ");
        }
        System.out.println();

        sc.close();
    }
}
    