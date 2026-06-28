import java.util.Scanner;

public class Q86 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String str = sc.nextLine();
        str = str.trim();

        int words = 0;
        if (!str.isEmpty()) {
            words = 1;
            for (int i = 1; i < str.length(); i++) {
                if (str.charAt(i) == ' ' && str.charAt(i - 1) != ' ') {
                    words++;
                }
            }
        }

        System.out.println("Number of words = " + words);
    }
}
