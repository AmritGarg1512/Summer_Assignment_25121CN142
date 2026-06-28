import java.util.Scanner;

public class Q92 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        char maxChar = str.charAt(0);
        int maxCount = 0;
        for (int i = 0; i < str.length(); i++) {
            char current = str.charAt(i);
            int count = 0;
            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(j) == current) {
                    count++;
                }
            }
            if (count > maxCount) {
                maxCount = count;
                maxChar = current;
            }
        }

        System.out.println("Maximum occurring character = " + maxChar);
        System.out.println("It appears " + maxCount + " times.");
    }
}
