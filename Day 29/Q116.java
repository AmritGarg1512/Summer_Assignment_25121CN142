import java.util.Scanner;

class Item {
    String name;
    int quantity;
    double price;
}

public class Q116 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Item[] items = new Item[100];
        int count = 0;
        int choice;

        do {
            System.out.println();
            System.out.println("1. Add Item");
            System.out.println("2. Display Items");
            System.out.println("3. Total Stock Value");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                Item it = new Item();
                System.out.print("Enter item name: ");
                it.name = sc.nextLine();
                System.out.print("Enter quantity: ");
                it.quantity = sc.nextInt();
                System.out.print("Enter price: ");
                it.price = sc.nextDouble();
                items[count] = it;
                count++;
                System.out.println("Item added.");
            } else if (choice == 2) {
                System.out.println("Name\tQty\tPrice");
                for (int i = 0; i < count; i++) {
                    Item it = items[i];
                    System.out.println(it.name + "\t" + it.quantity + "\t" + it.price);
                }
            } else if (choice == 3) {
                double total = 0;
                for (int i = 0; i < count; i++) {
                    total = total + items[i].quantity * items[i].price;
                }
                System.out.println("Total stock value = Rs. " + total);
            }
        } while (choice != 4);
    }
}
