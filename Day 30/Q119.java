import java.util.Scanner;

public class Q119 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] ids = new int[100];
        String[] names = new String[100];
        double[] salaries = new double[100];
        int count = 0;
        int choice;

        do {
            System.out.println();
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Search by ID");
            System.out.println("4. Total Salary");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter id: ");
                ids[count] = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter name: ");
                names[count] = sc.nextLine();
                System.out.print("Enter salary: ");
                salaries[count] = sc.nextDouble();
                count++;
                System.out.println("Employee added.");
            } else if (choice == 2) {
                System.out.println("ID\tName\tSalary");
                for (int i = 0; i < count; i++) {
                    System.out.println(ids[i] + "\t" + names[i] + "\t" + salaries[i]);
                }
            } else if (choice == 3) {
                System.out.print("Enter id to search: ");
                int key = sc.nextInt();
                boolean found = false;
                for (int i = 0; i < count; i++) {
                    if (ids[i] == key) {
                        System.out.println("Name: " + names[i] + ", Salary: " + salaries[i]);
                        found = true;
                    }
                }
                if (!found) {
                    System.out.println("Employee not found.");
                }
            } else if (choice == 4) {
                double total = 0;
                for (int i = 0; i < count; i++) {
                    total = total + salaries[i];
                }
                System.out.println("Total salary = " + total);
            }
        } while (choice != 5);
    }
}
