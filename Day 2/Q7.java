import java.util.Scanner;
//Write a program to Find product of digits
public class Q7 {
// number = 0 not valid
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int product=1;
        int r;
        if (n==0) 
            product = 0;
        else {
        while (n!=0) {
            r = n%10;
            product *= r;
            n /= 10; 
        }
    }
        if (product<0)
            product= Math.abs(product);
        System.out.println("Product of Digits = "+product);
        sc.close();
    }
}
