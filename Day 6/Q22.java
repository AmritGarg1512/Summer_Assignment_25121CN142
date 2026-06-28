import java.util.Scanner;

public class Q22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        long binary = sc.nextLong();

        int decimal = 0;
        int base = 1;
        while (binary > 0) {
            int bit = (int) (binary % 10);
            decimal = decimal + bit * base;
            base = base * 2;
            binary = binary / 10;
        }

        System.out.println("Decimal = " + decimal);
    }
}
