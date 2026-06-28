import java.util.Scanner;

public class Q66 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of first array: ");
        int n1 = sc.nextInt();
        int[] a = new int[n1];
        System.out.println("Enter " + n1 + " elements:");
        for (int i = 0; i < n1; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter size of second array: ");
        int n2 = sc.nextInt();
        int[] b = new int[n2];
        System.out.println("Enter " + n2 + " elements:");
        for (int i = 0; i < n2; i++) {
            b[i] = sc.nextInt();
        }

        int[] union = new int[n1 + n2];
        int size = 0;
        for (int i = 0; i < n1; i++) {
            if (!contains(union, size, a[i])) {
                union[size++] = a[i];
            }
        }
        for (int i = 0; i < n2; i++) {
            if (!contains(union, size, b[i])) {
                union[size++] = b[i];
            }
        }

        System.out.print("Union: ");
        for (int i = 0; i < size; i++) {
            System.out.print(union[i] + " ");
        }
        System.out.println();
    }

    static boolean contains(int[] arr, int size, int value) {
        for (int i = 0; i < size; i++) {
            if (arr[i] == value) {
                return true;
            }
        }
        return false;
    }
}
