import java.util.Scanner;
//Write a program to Print prime numbers in a range
public class Q10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         System.out.print("Enter the starting number: ");
         int start = sc.nextInt();

         System.out.print("Enter the ending number: ");
         int end = sc.nextInt();

        System.out.println("Prime numbers are:");

        for (int n = start; n <= end; n++) {
            if (n <= 1)
                continue;

            int i;
            for (i = 2; i < n; i++) {
                if (n % i == 0)
                    break;
            }

            if (i == n)
                System.out.print(n + " ");
        }
        sc.close();
    }
}
