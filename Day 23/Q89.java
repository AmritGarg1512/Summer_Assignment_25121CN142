import java.util.Scanner;

public class Q89 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        char result = ' ';
        boolean found = false;
        for (int i = 0; i < str.length(); i++) {
            char current = str.charAt(i);
            int count = 0;
            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(j) == current) {
                    count++;
                }
            }
            if (count == 1) {
                result = current;
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("First non-repeating character = " + result);
        } else {
            System.out.println("No non-repeating character found.");
        }
    }
}
