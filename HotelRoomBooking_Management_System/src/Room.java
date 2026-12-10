public abstract class Room {
    private String roomNumber;
    private double pricePerNight;
    private boolean isBooked;

    public Room(String roomNumber, double pricePerNight) {
        this.roomNumber = roomNumber;
        this.pricePerNight = pricePerNight;
        this.isBooked = false;
    }

    public String getRoomNumber() { return roomNumber; }
    public double getPricePerNight() { return pricePerNight; }
    public boolean isBooked() { return isBooked; }
    public void setBooked(boolean booked) { isBooked = booked; }

    public abstract String getRoomType();

    @Override
    public String toString() {
        String status = isBooked ? "\u001B[31m[Booked]\u001B[0m" : "\u001B[32m[Available]\u001B[0m";
        return String.format("Room: %-4s | Type: %-9s | Price: $%-6.2f/night | Status: %s",
                roomNumber, getRoomType(), pricePerNight, status);
    }
}