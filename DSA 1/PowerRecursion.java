import java.util.Scanner;

public class PowerRecursion {
    static long power(int a, int b) {
        if(b == 0) {
            return 1;
        } else {
            return a * power(a, b - 1);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number: ");
        int a = sc.nextInt();
        System.out.println("Enter the Power: ");
        int b = sc.nextInt();

        System.out.println(power(a, b));
        sc.close();
    }
}
