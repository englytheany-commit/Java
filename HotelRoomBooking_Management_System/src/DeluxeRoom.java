// DeluxeRoom.java used to represent a deluxe room in the hotel

//extends Room mean a subclass of Room that represents a deluxe room in the hotel. It inherits the properties and methods of the Room class and provides specific implementations for deluxe rooms.
public class DeluxeRoom extends Room {  //inheritance
    // Constructor to initialize deluxe room with room number and price
    public DeluxeRoom(String roomNumber) {
        super(roomNumber, 100.0);
    }
    // Override the getRoomType method to return "Deluxe"(Polymorphism)
    @Override
    public String getRoomType() {
        return "Deluxe";
    }
}