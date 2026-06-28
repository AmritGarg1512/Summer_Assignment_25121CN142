import java.util.Scanner;

public class Q102 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        if (age >= 18) {
            System.out.println(name + ", you are eligible to vote.");
        } else {
            System.out.println(name + ", you are not eligible to vote yet.");
            System.out.println("Please wait for " + (18 - age) + " more year(s).");
        }
    }
}
