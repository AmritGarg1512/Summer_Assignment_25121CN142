import java.util.Scanner;

public class Q20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int largest = 1;
        for (int i = 2; i <= n; i++) {
            if (n % i == 0) {
                largest = i;
                while (n % i == 0) {
                    n = n / i;
                }
            }
        }

        System.out.println("Largest prime factor = " + largest);
    }
}
