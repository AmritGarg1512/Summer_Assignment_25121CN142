import java.util.Scanner;

public class Q118 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] titles = new String[100];
        boolean[] issued = new boolean[100];
        int count = 0;
        int choice;

        do {
            System.out.println();
            System.out.println("1. Add Book");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Display Books");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter book title: ");
                titles[count] = sc.nextLine();
                issued[count] = false;
                count++;
                System.out.println("Book added with id " + (count - 1) + ".");
            } else if (choice == 2) {
                System.out.print("Enter book id to issue: ");
                int id = sc.nextInt();
                if (id >= 0 && id < count && !issued[id]) {
                    issued[id] = true;
                    System.out.println("Book issued.");
                } else {
                    System.out.println("Cannot issue this book.");
                }
            } else if (choice == 3) {
                System.out.print("Enter book id to return: ");
                int id = sc.nextInt();
                if (id >= 0 && id < count && issued[id]) {
                    issued[id] = false;
                    System.out.println("Book returned.");
                } else {
                    System.out.println("Cannot return this book.");
                }
            } else if (choice == 4) {
                System.out.println("Id\tTitle\tStatus");
                for (int i = 0; i < count; i++) {
                    String status = issued[i] ? "Issued" : "Available";
                    System.out.println(i + "\t" + titles[i] + "\t" + status);
                }
            }
        } while (choice != 5);
    }
}
