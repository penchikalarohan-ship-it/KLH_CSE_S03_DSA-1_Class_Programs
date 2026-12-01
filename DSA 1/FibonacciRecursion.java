import java.util.Scanner;

public class FibonacciRecursion {

    static int fib(int n) {
        if (n <= 1) {
            return n;
        } else {
            return fib(n - 1) + fib(n - 2);
        }
    }

    static void printSeries(int i, int terms) {
        if (i >= terms) {
            return;
        }
        System.out.print(fib(i) + " ");
        printSeries(i + 1, terms);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int terms = sc.nextInt();

        printSeries(0, terms);

        sc.close();
    }
}
