package Projects.InventoryManagement;

public class Item {
    // private fields
    private int itemId;
    private String name;
    private double price;
    private int quantity;

    // constructor
    Item(int itemId, String name, double price, int quantity) {
        this.itemId = itemId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // getter methods
    int getItemId() {
        return itemId;
    }

    // setter methods
    void setItemId(int itemId) {
        this.itemId = itemId;
    }

    String getName() {
        return name;
    }

    void setName(String name) {
        this.name = name;
    }

    double getPrice() {
        return price;
    }

    void setPrice(double price) {
        this.price = price;
    }

    int getQuantity() {
        return quantity;
    }

    void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // display method
    void displayItem() {
        System.out.println("Item Id: " + itemId);
        System.out.println("Item Name: " + name);
        System.out.println("Item Price: " + price);
        System.out.println("Item Quantity: " + quantity);
    }
}
