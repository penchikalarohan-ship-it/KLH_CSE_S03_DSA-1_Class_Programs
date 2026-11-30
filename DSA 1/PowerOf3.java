import java.util.Scanner;

public class PowerOf3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the power: ");
        int a = sc.nextInt();

        int result = 1;

        for(int i = 1; i <= a; i++) {
            result = result * 3;
        }

        System.out.println("3 power " + a + " = " + result);
        sc.close();
    }
}
