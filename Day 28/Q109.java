import java.util.Scanner;

class Book {
    int id;
    String title;
    boolean issued;
}

public class Q109 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Book[] books = new Book[100];
        int count = 0;
        int choice;

        do {
            System.out.println();
            System.out.println("1. Add Book");
            System.out.println("2. Issue Book");
            System.out.println("3. Display Books");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                Book b = new Book();
                System.out.print("Enter book id: ");
                b.id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter title: ");
                b.title = sc.nextLine();
                b.issued = false;
                books[count] = b;
                count++;
                System.out.println("Book added.");
            } else if (choice == 2) {
                System.out.print("Enter book id to issue: ");
                int id = sc.nextInt();
                boolean done = false;
                for (int i = 0; i < count; i++) {
                    if (books[i].id == id) {
                        if (books[i].issued) {
                            System.out.println("Book already issued.");
                        } else {
                            books[i].issued = true;
                            System.out.println("Book issued.");
                        }
                        done = true;
                    }
                }
                if (!done) {
                    System.out.println("Book not found.");
                }
            } else if (choice == 3) {
                System.out.println("ID\tTitle\tStatus");
                for (int i = 0; i < count; i++) {
                    String status = books[i].issued ? "Issued" : "Available";
                    System.out.println(books[i].id + "\t" + books[i].title + "\t" + status);
                }
            }
        } while (choice != 4);
    }
}
