import java.util.Scanner;
//Write a program to Find LCM of two numbers
public class Q12 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         System.out.print("Enter first number: ");
         int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int x = a, y = b;

        // Find GCD
        while (y != 0) {
            int temp = y;
            y = x % y;
            x = temp;
        }

        // Find LCM
        int lcm = (a * b) / x;

        System.out.println("LCM = " + lcm);

        sc.close();
    }
}
