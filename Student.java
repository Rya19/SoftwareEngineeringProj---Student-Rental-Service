public class Student extends User {
    public Student() {
        super(); //User default constructor
    }

    public Student(String ID, String name, String email) {
        super(ID, name, email); //User argument constructor
    }

    @Override
    public String displayInfo() {
        return ("Student ID: " + getID() + "\n" +
                "Name: " + getName() + "\n" +
                "Email: " + getEmail());
    }
}
