import java.util.Scanner;

public class Q115 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = "";
        int choice;

        do {
            System.out.println();
            System.out.println("1. Enter String");
            System.out.println("2. Length");
            System.out.println("3. Reverse");
            System.out.println("4. Convert to Uppercase");
            System.out.println("5. Check Palindrome");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter a string: ");
                str = sc.nextLine();
            } else if (choice == 2) {
                System.out.println("Length = " + str.length());
            } else if (choice == 3) {
                String rev = "";
                for (int i = str.length() - 1; i >= 0; i--) {
                    rev = rev + str.charAt(i);
                }
                System.out.println("Reversed: " + rev);
            } else if (choice == 4) {
                System.out.println("Uppercase: " + str.toUpperCase());
            } else if (choice == 5) {
                String rev = "";
                for (int i = str.length() - 1; i >= 0; i--) {
                    rev = rev + str.charAt(i);
                }
                if (str.equals(rev)) {
                    System.out.println("It is a palindrome.");
                } else {
                    System.out.println("It is not a palindrome.");
                }
            }
        } while (choice != 6);
    }
}
