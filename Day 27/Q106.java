import java.util.Scanner;

class Employee {
    int id;
    String name;
    String department;
}

public class Q106 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee[] employees = new Employee[100];
        int count = 0;
        int choice;

        do {
            System.out.println();
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                Employee e = new Employee();
                System.out.print("Enter id: ");
                e.id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter name: ");
                e.name = sc.nextLine();
                System.out.print("Enter department: ");
                e.department = sc.nextLine();
                employees[count] = e;
                count++;
                System.out.println("Employee added.");
            } else if (choice == 2) {
                System.out.println("ID\tName\tDepartment");
                for (int i = 0; i < count; i++) {
                    Employee e = employees[i];
                    System.out.println(e.id + "\t" + e.name + "\t" + e.department);
                }
            }
        } while (choice != 3);
    }
}
