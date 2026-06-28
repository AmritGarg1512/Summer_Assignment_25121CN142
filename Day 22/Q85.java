import java.util.Scanner;

public class Q85 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int start = 0;
        int end = str.length() - 1;
        boolean palindrome = true;
        while (start < end) {
            if (str.charAt(start) != str.charAt(end)) {
                palindrome = false;
                break;
            }
            start++;
            end--;
        }

        if (palindrome) {
            System.out.println(str + " is a palindrome.");
        } else {
            System.out.println(str + " is not a palindrome.");
        }
    }
}
