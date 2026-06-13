import java.util.Scanner;
//Write a program to Find factorial of a number
public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int fac = 1;
        for (int i = 1; i <= num; i++) {
            fac*=i;
        }
        System.out.println("Factorial of "+ num +" is: "+fac);

        sc.close();
    }
}