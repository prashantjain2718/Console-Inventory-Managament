package Projects.InventoryManagement;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Inventory warehouse = new Inventory(50);

        while (true) {
            System.out.println("Inventory Management Application");
            System.out.println("==== Main Menu ====");
            System.out.println("1. Add New Product");
            System.out.println("2. Display All Products");
            System.out.println("3. Search Products by Id");
            System.out.println("4. Modify Product Stock");
            System.out.println("5. Delete Product Record");
            System.out.println("6. Exit Application");
            System.out.println("----------------------------------");
            System.out.print("Enter choice: ");

            byte choice = sc.nextByte();

            switch (choice) {
                case 1:
                    System.out.print("Enter Item Id: ");
                    int addId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Item name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Item price: ");
                    double price = sc.nextDouble();
                    System.out.print("Enter Item quanity: ");
                    int quantity = sc.nextInt();
                    sc.nextLine();
                    warehouse.addItem(addId, name, price, quantity);
                    break;

                case 2:
                    warehouse.viewInventory();
                    break;

                case 3:
                    System.out.print("Enter Item id: ");
                    int searchId = sc.nextInt();
                    warehouse.viewItemDetails(searchId);
                    break;

                case 4:
                    System.out.print("Enter Item id: ");
                    int modId = sc.nextInt();
                    System.out.print("Enter new quantity: ");
                    int qty = sc.nextInt();
                    warehouse.updateStock(modId, qty);
                    break;

                case 5:
                    System.out.print("Enter Item id: ");
                    int delId = sc.nextInt();
                    warehouse.deleteItem(delId);
                    break;

                case 6:
                    System.out.println("Thank you for using this application");
                    System.out.println("Exiting....");
                    System.exit(0);
                    break;

                default:
                    System.out.print("Invalid choice");
            }
        }
    }
}
