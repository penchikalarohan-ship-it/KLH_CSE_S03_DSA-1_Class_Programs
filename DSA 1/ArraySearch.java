import java.util.Scanner;

public class ArraySearch {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Size of the Array: ");
        int a = sc.nextInt();
        int arr[] = new int[a];

        System.out.println("Enter Array Elements: ");
        for(int i = 0; i < a; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Array Elements: ");
        for(int i = 0; i < a; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        System.out.println("Enter the Element to Search: ");
        int b = sc.nextInt();
        boolean found = false;
        int index = -1;
        for(int i = 0; i < a; i++) {
            if(arr[i] == b) {
                found = true;
                index = i;
                break;
            }
        }

        if(found) {
            System.out.println("Element is Found at the Index: " + index);
        } else {
            System.out.println("Element is Not Found in the Array");
        }

        sc.close();
    }
}
