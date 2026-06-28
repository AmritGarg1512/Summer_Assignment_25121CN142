import java.util.Scanner;

public class Q16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter start: ");
        int start = sc.nextInt();
        System.out.print("Enter end: ");
        int end = sc.nextInt();

        System.out.print("Armstrong numbers: ");
        for (int num = start; num <= end; num++) {
            int digits = 0;
            int temp = num;
            while (temp > 0) {
                digits++;
                temp = temp / 10;
            }
            int sum = 0;
            temp = num;
            while (temp > 0) {
                int d = temp % 10;
                int power = 1;
                for (int i = 1; i <= digits; i++) {
                    power = power * d;
                }
                sum = sum + power;
                temp = temp / 10;
            }
            if (sum == num && num > 0) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }
}
