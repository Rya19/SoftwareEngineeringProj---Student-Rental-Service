import java.time.LocalDate;
public class Transaction implements Displaying {
    //static counter to keep track
    private static int counter = 1;

    private int transactionID;
    private Equipment item;
    private User user;
    private String action;
    private LocalDate date;

    //default constructor
    public Transaction() {
        this.transactionID = counter++;
        this.item = null;
        this.user = null;
        this.action = "Unknown";
        this.date = LocalDate.now(); //uses LocalDate class
    }

    //argument constructor to set values
    public Transaction(Equipment item,
    User user, String action) {
        this.transactionID = counter++;
        this.item = item;
        this.user = user;
        this.action = action;
        this.date = LocalDate.now();
    }

    //setters and getters
    public void setTransactionID(int transactionID) {
        this.transactionID = transactionID;
    }

    public int getTransactionID() {
        return transactionID;
    }

    public void setItem(Equipment item) {
        this.item = item;
    }

    public Equipment getItem() {
        return item;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getAction() {
        return action;
    }

    public void setDate() {
        this.date = LocalDate.now();
    }

    public LocalDate getDate() {
        return date;
    }

    //transaction details
    @Override
    public String displayInfo() {
        return ("Transaction ID: " + transactionID + "\n" +
                "Item Type: " + item.getItemType() + "\n" +
                "User: " + user.getName() + "\n" +
                "Date: " + date);
    }


}
