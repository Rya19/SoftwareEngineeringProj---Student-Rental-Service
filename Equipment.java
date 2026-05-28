import java.sql.SQLOutput;

public class Equipment implements Displaying {
   //private fields for encapsulation
    //fields that show characteristics of items
    private String ID;
    private String itemType;
    private String status;
    private boolean available;
    private User borrowedBy;

    public Equipment() { //default constructor
        this.ID = "Unknown";
        this.itemType = "Unknown";
        this.status = "Unknown";
        this.available = false;
        this.borrowedBy = null;
    }

    //argument constructor
    public Equipment(String ID, String itemType, String status) {
        this.ID = ID;
        this.itemType = itemType;
        this.status = status;
        this.available = true;
        this.borrowedBy = null;
    }

    //setters and getters
    public void setID(String ID) {
        this.ID = ID;
    }

    public String getID(){
        return ID;
    }

    public void setItemType(String itemType) {
        this.itemType = itemType;
    }

    public String getItemType() {
        return itemType;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setBorrowedBy(User borrowedBy) {
        this.borrowedBy = borrowedBy;
    }


    //checkOut changes the availability to false and
    //sets the user that is borrowing the item
    public void checkOut(User user) {
        if (available) {
            available = false;
            borrowedBy = user;
            status = "Checked Out";
            System.out.println(itemType + " was checked out by " + user.getName());

        }
        //back up case
        else {
            System.out.println(itemType + " is not available");
        }
    }

    //when item is returned, we simply make it available again and
    //set user borrowing to 'null'
    public void returnItem() {
        if (!available) {
            available = true;
            borrowedBy = null;
            status = "Available";
            System.out.println(itemType + " has been returned");

        }
        else{
            System.out.println(itemType + " is already available");
        }
    }

    @Override //polymorphism
    public String displayInfo() {
        String borrowerName;
        if (borrowedBy == null) {
            borrowerName = "None";
        }
        else {
            borrowerName = borrowedBy.getName();
        }
        return ("Asset ID: " + ID + "\n" +
                "Item Type: " + itemType +"\n" +
                "Status: " + status + "\n" +
                "Borrowed By: " + borrowerName);

    }
}
