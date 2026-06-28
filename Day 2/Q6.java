import java.util.Scanner;
//Write a program to Reverse a number
public class Q6 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int digit;
        int rev = 0;

        while (n!=0) {
            digit = n%10;
            rev = rev * 10 + digit;
            n /= 10;
        }
        
        System.out.println("Reversed Number = "+rev);
        sc.close();
    }
}
