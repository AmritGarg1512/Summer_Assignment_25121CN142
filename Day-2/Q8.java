import java.util.Scanner;
//Write a program to Check whether a number is palindrome
public class Q8 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int original = n;
        int digit;
        int rev = 0;

        while (n!=0) {
            digit = n%10;
            rev = rev * 10 + digit;
            n /= 10;
        }

        if (original==rev)
            System.out.println("It is a Palindrome Number");
        else
        System.out.println("Not a Palindrome Number");

        sc.close();
    }
}
