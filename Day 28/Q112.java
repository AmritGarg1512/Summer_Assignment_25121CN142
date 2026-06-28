import java.util.Scanner;

public class Q112 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] names = new String[100];
        String[] phones = new String[100];
        int count = 0;
        int choice;

        do {
            System.out.println();
            System.out.println("1. Add Contact");
            System.out.println("2. Search Contact");
            System.out.println("3. Display Contacts");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter name: ");
                names[count] = sc.nextLine();
                System.out.print("Enter phone: ");
                phones[count] = sc.nextLine();
                count++;
                System.out.println("Contact saved.");
            } else if (choice == 2) {
                System.out.print("Enter name to search: ");
                String key = sc.nextLine();
                boolean found = false;
                for (int i = 0; i < count; i++) {
                    if (names[i].equalsIgnoreCase(key)) {
                        System.out.println(names[i] + " -> " + phones[i]);
                        found = true;
                    }
                }
                if (!found) {
                    System.out.println("Contact not found.");
                }
            } else if (choice == 3) {
                System.out.println("Name\tPhone");
                for (int i = 0; i < count; i++) {
                    System.out.println(names[i] + "\t" + phones[i]);
                }
            }
        } while (choice != 4);
    }
}
