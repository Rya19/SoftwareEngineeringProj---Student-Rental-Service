public abstract class User implements Displaying{
    //private fields for encapsulation
    private String accessID;
    private String name;
    private String email;

    public User() { //default constructor
        accessID = "Unknown";
        name = "Unknown";
        email = "Unknown";
    }

    public User(String ID, String name, String email) {
        this.accessID = ID; //constructor with arguments
        this.name = name;
        this.email = email;
    }

    //setters and getters
    public void setID(String ID) {
        this.accessID = ID;
    }

    public String getID() {
        return accessID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    //method from interface that we implement here
    //polymorphism considering every class has its own implementation
    @Override
    public String displayInfo() {
        return ("Hello " + getName() + "! Welcome to Student Dashboard");
    }
}
