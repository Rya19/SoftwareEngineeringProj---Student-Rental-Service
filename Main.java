import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        //Creating inventory
        Inventory inventory = new Inventory();

        //Creating different users
        Admin admin = new Admin("hn8101", "Kalai", "hn8101@wayne.edu");
        StudentAssistant worker = new StudentAssistant("hw1010", "Oscar", "hw1010@wayne.edu");
        Student student = new Student("hk8080", "Huzaifa", "hk8080@wayne.edu");

        //Creating equipment
        Equipment item1 = new Equipment("1", "HP Laptop", "Available");
        Equipment item2 = new Equipment("2", "Logitech Mouse", "Available");


        //Admin adds items to inventory
        admin.addEquipment(inventory, item1);
        admin.addEquipment(inventory, item2);

        System.out.println();
        System.out.println("--- Users ---");
        System.out.println(admin.displayInfo());
        System.out.println();
        System.out.println(worker.displayInfo());
        System.out.println();
        System.out.println(student.displayInfo());

        System.out.println();
        System.out.println("--- Inventory ---");
        System.out.println(inventory.displayInfo());
        inventory.displayAllItems();

        //StudentAssistant checks out item for student
        System.out.println();
        System.out.println("--- Checking Out Item ---");
        worker.checkoutEquipment(item1, student);

        //Creating transaction for checkout
        Transaction t1 = worker.createTransaction(
                item1, student, "Check Out");

        //Displaying details of the transaction
        System.out.println(t1.displayInfo());

        System.out.println();
        System.out.println("--- Inventory After Checkout ---");
        inventory.displayAllItems();

        //StudentAssistant processes return
        System.out.println();
        System.out.println("--- Returning Item ---");
        worker.returnEquipment(item1);

        //Creating transaction for return
        Transaction t2 = worker.createTransaction(
                 item1, student, "Return");

        System.out.println(t2.displayInfo());

        //Changing status of equipment as Admin
        admin.updateEquipment(item2, "Out for Repair");
        item2.displayInfo();

        System.out.println();
        System.out.println("--- Final Inventory ---");
        inventory.displayAllItems();
    }
}