import java.util.Scanner;

public class Q113 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println();
            System.out.println("---- Calculator ----");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 4) {
                System.out.print("Enter first number: ");
                double a = sc.nextDouble();
                System.out.print("Enter second number: ");
                double b = sc.nextDouble();

                if (choice == 1) {
                    System.out.println("Result = " + (a + b));
                } else if (choice == 2) {
                    System.out.println("Result = " + (a - b));
                } else if (choice == 3) {
                    System.out.println("Result = " + (a * b));
                } else {
                    if (b == 0) {
                        System.out.println("Cannot divide by zero.");
                    } else {
                        System.out.println("Result = " + (a / b));
                    }
                }
            } else if (choice != 5) {
                System.out.println("Invalid choice.");
            }
        } while (choice != 5);
    }
}
