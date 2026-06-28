import java.util.Scanner;

public class Q46 {
    static boolean isArmstrong(int n) {
        int original = n;
        int digits = 0;
        int temp = n;
        while (temp > 0) {
            digits++;
            temp = temp / 10;
        }
        int sum = 0;
        temp = n;
        while (temp > 0) {
            int d = temp % 10;
            int power = 1;
            for (int i = 1; i <= digits; i++) {
                power = power * d;
            }
            sum = sum + power;
            temp = temp / 10;
        }
        return sum == original;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (isArmstrong(n)) {
            System.out.println(n + " is an Armstrong number.");
        } else {
            System.out.println(n + " is not an Armstrong number.");
        }
    }
}
