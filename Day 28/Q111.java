import java.util.Scanner;

public class Q111 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalSeats = 10;
        boolean[] booked = new boolean[totalSeats + 1];
        int choice;

        do {
            System.out.println();
            System.out.println("1. Book Seat");
            System.out.println("2. Cancel Seat");
            System.out.println("3. Show Available Seats");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter seat number (1-" + totalSeats + "): ");
                int seat = sc.nextInt();
                if (seat < 1 || seat > totalSeats) {
                    System.out.println("Invalid seat.");
                } else if (booked[seat]) {
                    System.out.println("Seat already booked.");
                } else {
                    booked[seat] = true;
                    System.out.println("Seat " + seat + " booked.");
                }
            } else if (choice == 2) {
                System.out.print("Enter seat number to cancel: ");
                int seat = sc.nextInt();
                if (seat >= 1 && seat <= totalSeats && booked[seat]) {
                    booked[seat] = false;
                    System.out.println("Booking cancelled.");
                } else {
                    System.out.println("No booking found for this seat.");
                }
            } else if (choice == 3) {
                System.out.print("Available seats: ");
                for (int i = 1; i <= totalSeats; i++) {
                    if (!booked[i]) {
                        System.out.print(i + " ");
                    }
                }
                System.out.println();
            }
        } while (choice != 4);
    }
}
