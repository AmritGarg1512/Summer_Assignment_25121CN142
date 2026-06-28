import java.util.Scanner;

public class Q98 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String s1 = sc.nextLine();
        System.out.print("Enter second string: ");
        String s2 = sc.nextLine();

        String result = "";
        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            if (s2.indexOf(c) != -1 && result.indexOf(c) == -1) {
                result = result + c;
            }
        }

        System.out.println("Common characters: " + result);
    }
}
