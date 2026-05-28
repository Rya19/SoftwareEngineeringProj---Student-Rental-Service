import java.util.ArrayList;
public class Inventory implements Displaying {
    private ArrayList<Equipment> items;

    public Inventory() {
        items = new ArrayList<Equipment>();
    } //constructor that builds an ArrayList

    //returns all Equipment
    public ArrayList<Equipment> getItems() {
        return items;
    }

    //addItem will add an Equipment object to the ArrayList
    public void addItem(Equipment item) {
        items.add(item);
        System.out.println("Successfully added item");
    }

    //to remove, we first find the object by its ID
    public void removeItem(String itemID) {
        //using an enhanced loop
        for (Equipment elem: items) {
            if (elem.getID().equals(itemID)) {
                items.remove(elem); //when we find the object in the list, remove
                System.out.println("Successfully removed item");
                return;
            }
        }
        System.out.println("Item was not found");

    }

    //similar to removeItem but returns the object that's found under the ID
    public Equipment findItemByID(String itemID) {
        for (Equipment elem: items) {
            if (elem.getID().equals(itemID)) {
                return elem;
            }
        }
        return null;
    }

    //Prints the information of all items
    public void displayAllItems() {
        if (items.isEmpty())
            System.out.println("Inventory is empty");

        else {
            for (Equipment elem: items) {
                System.out.println(elem.displayInfo());
            }
        }
    }

    @Override //prints the total count
    public String displayInfo() {
        return ("Inventory contains " + items.size() + " item(s).");
    }
}
