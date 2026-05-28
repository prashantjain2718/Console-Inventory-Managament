package Projects.InventoryManagement;

public class Inventory {
    private Item[] items;
    private int itemCount;

    Inventory(int capacity) {
        items = new Item[capacity];
        itemCount = 0;
    }

    boolean addItem(int id, String name, double price, int quantity) {
        if (itemCount >= items.length) {
            System.out.println("Inventory full! Cannot add more items.");
            return false;
        }

        for (int i = 0; i < itemCount; i++) {
            if (items[i].getItemId() == id) {
                System.out.println("Error: Duplicate ID " + id + " found. Item not added.");
                return false;
            }
        }

        items[itemCount] = new Item(id, name, price, quantity);
        itemCount++;
        System.out.println("Success: Item \"" + name + "\" added successfully.");
        return true;
    }

    void viewInventory() {
        System.out.println("Inventory details");
        if (itemCount == 0) System.out.println("No stock avaialable");
        for (int i = 0; i < itemCount; i++) {
            System.out.println("Item " + (i + 1) + " details");
            items[i].displayItem();
        }
    }

    int findItemIndex(int id) {
        for (int i = 0; i < itemCount; i++) {
            if (id == items[i].getItemId())
                return i;
        }
        return -1;
    }

    void viewItemDetails(int id) {
        int index = findItemIndex(id);
        if (index == -1) {
            System.out.println("Item not found");
        } else {
            items[index].displayItem();
        }
    }

    void updateStock(int id, int newQty) {
        int index = findItemIndex(id);
        if (index == -1) {
            System.out.println("Item not found");
        } else {
            items[index].setQuantity(newQty);
        }
    }

    void deleteItem(int id) {
        int index = findItemIndex(id);
        if (index == -1) {
            System.out.println("Item not found");
        } else {
            String deletedName = items[index].getName();
            for (int i = index; i < itemCount - 1; i++) {
                items[i] = items[i + 1];
            }
            items[itemCount - 1] = null;
            itemCount--;
            System.out.println("Item " + deletedName + " has been deleted");
        }
    }
}
