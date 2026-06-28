import java.util.Scanner;

public class Q90 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        char result = ' ';
        boolean found = false;
        for (int i = 0; i < str.length(); i++) {
            char current = str.charAt(i);
            for (int j = 0; j < i; j++) {
                if (str.charAt(j) == current) {
                    result = current;
                    found = true;
                    break;
                }
            }
            if (found) {
                break;
            }
        }

        if (found) {
            System.out.println("First repeating character = " + result);
        } else {
            System.out.println("No repeating character found.");
        }
    }
}
