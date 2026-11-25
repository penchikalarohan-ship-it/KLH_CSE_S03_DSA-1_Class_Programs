import java.util.Scanner;

public class ArraySmallest {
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

        int Smallest = arr[0];
        for(int i = 1; i < a; i++) {
            if(arr[i] < Smallest) {
                Smallest = arr[i];
            }
        }

        System.out.println("Smallest Array Element: " + Smallest);
        sc.close();            
    }
}
