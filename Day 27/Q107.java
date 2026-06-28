import java.util.Scanner;

class Worker {
    String name;
    double basic;
    double netSalary;
}

public class Q107 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Worker[] workers = new Worker[100];
        int count = 0;
        int choice;

        do {
            System.out.println();
            System.out.println("1. Add Employee Salary");
            System.out.println("2. Display Salaries");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                Worker w = new Worker();
                System.out.print("Enter name: ");
                w.name = sc.nextLine();
                System.out.print("Enter basic salary: ");
                w.basic = sc.nextDouble();
                double hra = w.basic * 0.20;
                double da = w.basic * 0.10;
                double tax = w.basic * 0.05;
                w.netSalary = w.basic + hra + da - tax;
                workers[count] = w;
                count++;
                System.out.println("Net salary = Rs. " + w.netSalary);
            } else if (choice == 2) {
                System.out.println("Name\tBasic\tNet Salary");
                for (int i = 0; i < count; i++) {
                    Worker w = workers[i];
                    System.out.println(w.name + "\t" + w.basic + "\t" + w.netSalary);
                }
            }
        } while (choice != 3);
    }
}
