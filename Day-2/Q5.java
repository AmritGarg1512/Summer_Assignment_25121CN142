import java.util.Scanner;
//Write a program to Find sum of digits of a number
public class Q5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int sum=0;
        int r;

        while (n!=0) {
            r = n%10;
            sum += r;
            n /= 10; 
        }

        if (sum<0)
            sum= Math.abs(sum);
        System.out.println("Sum of Digits = "+sum);
        sc.close();
    }
}
