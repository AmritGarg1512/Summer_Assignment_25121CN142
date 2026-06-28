import java.util.Scanner;

public class Q87 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        boolean[] counted = new boolean[str.length()];
        for (int i = 0; i < str.length(); i++) {
            if (counted[i]) {
                continue;
            }
            char current = str.charAt(i);
            int count = 0;
            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(j) == current) {
                    count++;
                    counted[j] = true;
                }
            }
            System.out.println(current + " -> " + count);
        }
    }
}
