import java.util.Scanner;

public class Q114 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[100];
        int size = 0;
        int choice;

        do {
            System.out.println();
            System.out.println("1. Input Array");
            System.out.println("2. Display Array");
            System.out.println("3. Sum of Elements");
            System.out.println("4. Largest Element");
            System.out.println("5. Sort Array");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter size: ");
                size = sc.nextInt();
                System.out.println("Enter " + size + " elements:");
                for (int i = 0; i < size; i++) {
                    arr[i] = sc.nextInt();
                }
            } else if (choice == 2) {
                for (int i = 0; i < size; i++) {
                    System.out.print(arr[i] + " ");
                }
                System.out.println();
            } else if (choice == 3) {
                int sum = 0;
                for (int i = 0; i < size; i++) {
                    sum = sum + arr[i];
                }
                System.out.println("Sum = " + sum);
            } else if (choice == 4) {
                int max = arr[0];
                for (int i = 1; i < size; i++) {
                    if (arr[i] > max) {
                        max = arr[i];
                    }
                }
                System.out.println("Largest = " + max);
            } else if (choice == 5) {
                for (int i = 0; i < size - 1; i++) {
                    for (int j = 0; j < size - 1 - i; j++) {
                        if (arr[j] > arr[j + 1]) {
                            int temp = arr[j];
                            arr[j] = arr[j + 1];
                            arr[j + 1] = temp;
                        }
                    }
                }
                System.out.print("Sorted: ");
                for (int i = 0; i < size; i++) {
                    System.out.print(arr[i] + " ");
                }
                System.out.println();
            }
        } while (choice != 6);
    }
}
