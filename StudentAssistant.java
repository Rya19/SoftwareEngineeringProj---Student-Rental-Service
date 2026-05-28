import java.time.LocalDate;

public class StudentAssistant extends User {
    public StudentAssistant() {
        super(); //calls User default constructor
    }

    public StudentAssistant(String accessID, String name, String email) {
        super(accessID, name, email); //calls User argument constructor
    }

    public void checkoutEquipment(Equipment item, User user) {
        item.checkOut(user); //checkOut function from Equipment class
    }

    public void returnEquipment(Equipment item) {
        item.returnItem(); //returnItem function from Equipment class
    }

    //the student worker doesn't directly work with removing or adding items
    //from inventory since that is the admin's role

    //Calls the transaction constructor
    public Transaction createTransaction( Equipment item, User user, String action) {
        return new Transaction(item, user, action);
    }


    @Override
    public String displayInfo() {
        return ("Worker ID: " + getID() + "\n" +
                "Name: " + getName() + "\n" +
                "Email: " + getEmail());
    }
}
