import java.util.Scanner;

public class Q61 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many numbers are given (one is missing): ");
        int count = sc.nextInt();
        int[] arr = new int[count];

        System.out.println("Enter the numbers:");
        for (int i = 0; i < count; i++) {
            arr[i] = sc.nextInt();
        }

        int n = count + 1;
        int totalSum = n * (n + 1) / 2;
        int actualSum = 0;
        for (int i = 0; i < count; i++) {
            actualSum = actualSum + arr[i];
        }

        System.out.println("Missing number = " + (totalSum - actualSum));
    }
}
