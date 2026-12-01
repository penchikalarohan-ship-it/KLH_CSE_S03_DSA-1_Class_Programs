import java.util.Scanner;

public class FactorialRecursion {
    
    static long factorial(int a) {
        if(a == 0) {
            return 1;
        } else {
            return a * factorial(a - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number: ");
        int a = sc.nextInt();

        System.out.println(factorial(a));

        sc.close();
    }
}
