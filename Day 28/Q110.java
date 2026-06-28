import java.util.Scanner;

class Account {
    int accNo;
    String name;
    double balance;

    void deposit(double amount) {
        balance = balance + amount;
    }

    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance = balance - amount;
        }
    }
}

public class Q110 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account[] accounts = new Account[100];
        int count = 0;
        int choice;

        do {
            System.out.println();
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Display Accounts");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                Account a = new Account();
                System.out.print("Enter account number: ");
                a.accNo = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter name: ");
                a.name = sc.nextLine();
                System.out.print("Enter opening balance: ");
                a.balance = sc.nextDouble();
                accounts[count] = a;
                count++;
                System.out.println("Account created.");
            } else if (choice == 2) {
                System.out.print("Enter account number: ");
                int no = sc.nextInt();
                System.out.print("Enter amount: ");
                double amt = sc.nextDouble();
                for (int i = 0; i < count; i++) {
                    if (accounts[i].accNo == no) {
                        accounts[i].deposit(amt);
                        System.out.println("New balance: " + accounts[i].balance);
                    }
                }
            } else if (choice == 3) {
                System.out.print("Enter account number: ");
                int no = sc.nextInt();
                System.out.print("Enter amount: ");
                double amt = sc.nextDouble();
                for (int i = 0; i < count; i++) {
                    if (accounts[i].accNo == no) {
                        accounts[i].withdraw(amt);
                        System.out.println("Current balance: " + accounts[i].balance);
                    }
                }
            } else if (choice == 4) {
                System.out.println("AccNo\tName\tBalance");
                for (int i = 0; i < count; i++) {
                    Account a = accounts[i];
                    System.out.println(a.accNo + "\t" + a.name + "\t" + a.balance);
                }
            }
        } while (choice != 5);
    }
}
