import java.util.Scanner;

public class Q117 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] rolls = new int[100];
        String[] names = new String[100];
        int[] marks = new int[100];
        int count = 0;
        int choice;

        do {
            System.out.println();
            System.out.println("1. Add Student");
            System.out.println("2. Display All");
            System.out.println("3. Find Topper");
            System.out.println("4. Search by Name");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter roll no: ");
                rolls[count] = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter name: ");
                names[count] = sc.nextLine();
                System.out.print("Enter marks: ");
                marks[count] = sc.nextInt();
                count++;
                System.out.println("Student added.");
            } else if (choice == 2) {
                System.out.println("Roll\tName\tMarks");
                for (int i = 0; i < count; i++) {
                    System.out.println(rolls[i] + "\t" + names[i] + "\t" + marks[i]);
                }
            } else if (choice == 3) {
                if (count == 0) {
                    System.out.println("No students.");
                } else {
                    int topIndex = 0;
                    for (int i = 1; i < count; i++) {
                        if (marks[i] > marks[topIndex]) {
                            topIndex = i;
                        }
                    }
                    System.out.println("Topper is " + names[topIndex]);
                    System.out.println("Marks: " + marks[topIndex]);
                }
            } else if (choice == 4) {
                System.out.print("Enter name to search: ");
                String key = sc.nextLine();
                boolean found = false;
                for (int i = 0; i < count; i++) {
                    if (names[i].equalsIgnoreCase(key)) {
                        System.out.println("Found: Roll " + rolls[i] + ", Marks " + marks[i]);
                        found = true;
                    }
                }
                if (!found) {
                    System.out.println("Student not found.");
                }
            }
        } while (choice != 5);
    }
}
