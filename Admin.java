public class Admin extends User {
    public Admin() {
        super(); //calls User default constructor
    }

    public Admin(String accessID, String name, String email) {
        super(accessID, name, email); //uses User argument constructor
    }

    public void addEquipment(Inventory inventory, Equipment item) {
        inventory.addItem(item); //calls addItem from inventory class
    }


    public void removeEquipment(Inventory inventory, String itemID) {
        inventory.removeItem(itemID); //calls removeItem from inventory class
    }

    //Admin can update the status of equipment in case of damage
    public void updateEquipment(Equipment item, String status) {
        item.setStatus(status);
    }

    //method from interface
    @Override
    public String displayInfo() {
        return ("Admin ID: " + getID() + "\n" +
                "Name: " + getName() + "\n" +
                "Email: " + getEmail());
    }
}
