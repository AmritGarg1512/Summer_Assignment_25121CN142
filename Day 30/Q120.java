import java.util.Scanner;

public class Q120 {
    static int[] rolls = new int[100];
    static String[] names = new String[100];
    static int[] marks = new int[100];
    static int count = 0;
    static Scanner sc = new Scanner(System.in);

    static void addStudent() {
        System.out.print("Enter roll no: ");
        rolls[count] = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter name: ");
        names[count] = sc.nextLine();
        System.out.print("Enter marks: ");
        marks[count] = sc.nextInt();
        count++;
        System.out.println("Student added.");
    }

    static void displayAll() {
        System.out.println("Roll\tName\tMarks");
        for (int i = 0; i < count; i++) {
            System.out.println(rolls[i] + "\t" + names[i] + "\t" + marks[i]);
        }
    }

    static double averageMarks() {
        if (count == 0) {
            return 0;
        }
        int total = 0;
        for (int i = 0; i < count; i++) {
            total = total + marks[i];
        }
        return (double) total / count;
    }

    static void showTopper() {
        if (count == 0) {
            System.out.println("No students.");
            return;
        }
        int top = 0;
        for (int i = 1; i < count; i++) {
            if (marks[i] > marks[top]) {
                top = i;
            }
        }
        System.out.println("Topper: " + names[top] + " (" + marks[top] + ")");
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println();
            System.out.println("==== Student Result Management ====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All");
            System.out.println("3. Average Marks");
            System.out.println("4. Show Topper");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                addStudent();
            } else if (choice == 2) {
                displayAll();
            } else if (choice == 3) {
                System.out.println("Average marks = " + averageMarks());
            } else if (choice == 4) {
                showTopper();
            }
        } while (choice != 5);
    }
}
