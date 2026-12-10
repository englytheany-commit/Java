// Booking.java used to represent a booking in the hotel
import java.time.LocalDate;
// The Booking class represents a booking made by a guest for a specific room in the hotel. It contains information about the guest, room, number of nights, payment method, and payment status. The class provides methods to calculate the total cost of the booking, process payments, and generate receipts.
public class Booking {
    // Static counter to generate unique booking IDs(Encapsulation)
    private static int idCounter = 1000;
    private final int bookingId;
    private final Guest guest;
    private final Room room;
    private int nights;
    private String paymentMethod;
    private boolean isPaid;

    // Constructor to initialize booking with guest, room, number of nights, payment method, and payment status
    public Booking(Guest guest, Room room, int nights, String paymentMethod, boolean isPaid) {
        this.bookingId = ++idCounter;
        this.guest = guest;
        this.room = room;
        this.nights = nights;
        this.paymentMethod = paymentMethod;
        this.isPaid = isPaid;
        this.room.setBooked(true);
    }

    // Overloaded constructor to initialize booking with a specific booking ID (used for loading from file)(Encapsulation)
    public Booking(int bookingId, Guest guest, Room room, int nights, String paymentMethod, boolean isPaid) {
        this.bookingId = bookingId;
        
        // Update the idCounter if the loaded bookingId is greater than the current idCounter to ensure unique booking IDs for future bookings
        if (bookingId > idCounter) {
            idCounter = bookingId;
        }
        this.guest = guest;
        this.room = room;
        this.nights = nights;
        this.paymentMethod = paymentMethod;
        this.isPaid = isPaid;
        this.room.setBooked(true);
    }

    // Getters for booking information
    public Guest getGuest() { return guest; }
    public int getBookingId() { return bookingId; }
    public Room getRoom() { return room; }
    public int getNights() { return nights; }
    public boolean isPaid() { return isPaid; }


    // Setters for booking information
    public void setNights(int nights) {
        this.nights = nights;
        this.isPaid = false; // Mark as unpaid if nights are changed
    }
    public void addNights(int extraNights) {
        this.nights += extraNights;
        this.isPaid = false;
    }


    // Method to process payment for the booking. It sets the payment method and marks the booking as paid.
    public void processPayment(String method) {
        this.paymentMethod = method;
        this.isPaid = true;
    }

    // Method to calculate the total cost of the booking based on the room's price per night and the number of nights booked.
    public double calculateTotalCost() {
        return room.getPricePerNight() * nights;
    }

    // Method to generate a string representation of the booking information for saving to a file. It includes the booking ID, guest name, guest phone number, room number, number of nights, payment method, and payment status.
    public String toFileString() {
        return bookingId + "," + guest.getName() + "," + guest.getPhone() + "," +
               room.getRoomNumber() + "," + nights + "," + paymentMethod + "," + isPaid;
    }

    // Method to generate a colored receipt for the booking. It uses ANSI escape codes to format the receipt with colors and bold text. The receipt includes the booking ID, date, guest information, room details, total amount, and payment status.
    public String generateColoredReceipt() {

        // ANSI escape codes for colors and formatting
        String reset  = "\u001B[0m";
        String bold   = "\u001B[1m";
        String cyan   = "\u001B[36m";
        String yellow = "\u001B[33m";
        String green  = "\u001B[32m";
        String red    = "\u001B[31m";
        String white  = "\u001B[37m";

        // Determine the payment status string with appropriate color and formatting
        String payStatus = isPaid
                ? green + bold + "PAID (" + paymentMethod + ")" + reset
                : red + bold + "UNPAID (Pay at Check-in)" + reset;

        // Generate the formatted receipt string with colors and formatting
        return String.format(
            cyan + bold + "====================================================\n" +
            "                🏨 GRAND HOTEL RECEIPT              \n" +
            "====================================================\n" + reset +
            white + "Receipt No.   : " + yellow + bold + "REC-%d\n" + reset +
            white + "Date          : %s\n" +
            cyan + "----------------------------------------------------\n" + reset +
            white + "Guest Name    : " + bold + "%s\n" + reset +
            white + "Phone Number  : %s\n" +
            white + "Room Details  : Room %s (%s)\n" +
            white + "Rate / Night  : $%.2f\n" +
            white + "Duration      : %d Night(s)\n" +
            cyan + "----------------------------------------------------\n" + reset +
            yellow + bold + "TOTAL AMOUNT  : $%.2f\n" + reset +
            white + "Payment Status: %s\n" +
            cyan + bold + "====================================================\n" + reset +
            green + "       Thank you for staying with Grand Hotel!      \n" +
            cyan + bold + "====================================================" + reset,
            bookingId,
            LocalDate.now(),
            guest.getName(),
            guest.getPhone(),
            room.getRoomNumber(),
            room.getRoomType(),
            room.getPricePerNight(),
            nights,
            calculateTotalCost(),
            payStatus
        );
    }

    // Method to generate a plain text receipt for the booking. It includes the booking ID, date, guest information, room details, total amount, and payment status.
    public String generateReceipt() {
        String payStatus = isPaid ? "PAID (" + paymentMethod + ")" : "UNPAID (Pay at Check-in)";
        return String.format(
            """
            ====================================================
                            🏨 GRAND HOTEL RECEIPT
            ====================================================
            Receipt No.   : REC-%d
            Date          : %s
            ----------------------------------------------------
            Guest Name    : %s
            Phone Number  : %s
            Room Details  : Room %s (%s)
            Rate / Night  : $%.2f
            Duration      : %d Night(s)
            ----------------------------------------------------
            TOTAL AMOUNT  : $%.2f
            Payment Status: %s
            ====================================================
                   Thank you for staying with Grand Hotel!
            ====================================================""",
            bookingId,
            LocalDate.now(),
            guest.getName(),
            guest.getPhone(),
            room.getRoomNumber(),
            room.getRoomType(),
            room.getPricePerNight(),
            nights,
            calculateTotalCost(),
            payStatus
        );
    }

    // Override the toString method to provide a string representation of the booking information. It includes the booking ID, guest name, guest phone number, room number, room type, number of nights, total cost, and payment status. The payment status is displayed in color (green for paid and red for unpaid) using ANSI escape codes.
    //(Polymorphism)
    @Override
    public String toString() {
        String status = isPaid ? "\u001B[32mPAID (" + paymentMethod + ")\u001B[0m"
                               : "\u001B[31mUNPAID (Pay at Check-in)\u001B[0m";
        return String.format(
            "Booking ID : #%d\n" +
            "Guest      : %s (%s)\n" +
            "Room       : %s (%s)\n" +
            "Duration   : %d Night(s)\n" +
            "Total      : $%.2f\n" +
            "Payment    : %s\n" +
            "----------------------------------------",
            bookingId, guest.getName(), guest.getPhone(),
            room.getRoomNumber(), room.getRoomType(), nights, calculateTotalCost(), status);
    }
}