import java.util.Scanner;

public class Q103 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 5000;
        int choice;

        do {
            System.out.println();
            System.out.println("---- ATM Menu ----");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("Your balance is Rs. " + balance);
            } else if (choice == 2) {
                System.out.print("Enter amount to deposit: ");
                double amount = sc.nextDouble();
                balance = balance + amount;
                System.out.println("Deposited. New balance: Rs. " + balance);
            } else if (choice == 3) {
                System.out.print("Enter amount to withdraw: ");
                double amount = sc.nextDouble();
                if (amount > balance) {
                    System.out.println("Insufficient balance.");
                } else {
                    balance = balance - amount;
                    System.out.println("Please collect cash. New balance: Rs. " + balance);
                }
            } else if (choice == 4) {
                System.out.println("Thank you for using the ATM.");
            } else {
                System.out.println("Invalid choice.");
            }
        } while (choice != 4);
    }
}
