import java.util.Scanner;
//Write a program to Count digits in a number.
public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int count=0;
        if (n==0) {
            count=1;
        } else{
        while (n!=0) {
            n = n / 10;
            count++;
        }}
        System.out.println("Number of Digits= "+ count);
        sc.close();
    }
}