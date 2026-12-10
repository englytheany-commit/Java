// Guest.java used to store guest information
public class Guest {
    // Private fields for guest name and phone number  (Encapsulation)
    private String name;
    private String phone;
    // Constructor to initialize guest information
    public Guest(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
    // Getters for guest information
    public String getName() { return name; }
    public String getPhone() { return phone; }
}