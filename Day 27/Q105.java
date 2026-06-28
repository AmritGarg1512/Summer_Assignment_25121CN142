import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    int marks;
}

public class Q105 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[100];
        int count = 0;
        int choice;

        do {
            System.out.println();
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                Student s = new Student();
                System.out.print("Enter roll no: ");
                s.rollNo = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter name: ");
                s.name = sc.nextLine();
                System.out.print("Enter marks: ");
                s.marks = sc.nextInt();
                students[count] = s;
                count++;
                System.out.println("Student added.");
            } else if (choice == 2) {
                System.out.println("Roll\tName\tMarks");
                for (int i = 0; i < count; i++) {
                    Student s = students[i];
                    System.out.println(s.rollNo + "\t" + s.name + "\t" + s.marks);
                }
            }
        } while (choice != 3);
    }
}
