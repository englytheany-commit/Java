import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
// Hotel.java used to manage hotel operations
// The Hotel class manages the hotel operations, including room management, booking management, 
// and file persistence. It contains a list of rooms and bookings, and provides methods to view 
// available rooms, check room status, book rooms, cancel bookings, search for rooms, view all bookings, 
// extend stays, process payments, print receipts, and save/load booking data to/from a file.
public class Hotel {
    // Private fields for rooms and bookings (Encapsulation)
    private final List<Room> rooms;
    private final List<Booking> bookings;
    private static final String FILE_NAME = "bookings.txt";

    // Constructor to initialize the hotel with predefined rooms and load bookings from file
    public Hotel() {
        // Initialize the rooms and bookings lists, and add predefined rooms to the hotel(Encapsulation)
        rooms = new ArrayList<>();//(ArrayList is a resizable array implementation of the List interface in Java. It allows dynamic resizing and provides methods to manipulate the list of elements.)
        bookings = new ArrayList<>();
        rooms.add(new StandardRoom("101"));
        rooms.add(new StandardRoom("102"));
        rooms.add(new DeluxeRoom("201"));
        rooms.add(new DeluxeRoom("202"));
        rooms.add(new Suite("301"));

        loadFromFile();
    }

// Method to view all available rooms in the hotel.
// It iterates through the list of rooms and prints the details of each room that is not currently booked. 
// If no rooms are available, it displays a message indicating that there are no available rooms at the moment.
    public void viewAvailableRooms() {
        System.out.println("\n\u001B[36m\u001B[1m--- AVAILABLE ROOMS ---\u001B[0m");
        boolean hasAvailable = false;
        for (Room r : rooms) {
            if (!r.isBooked()) {
                System.out.println(r);
                hasAvailable = true;
            }
        }
        if (!hasAvailable) {
            System.out.println("\u001B[31mNo rooms available at the moment.\u001B[0m");
        }
    }

// Method to check the status of a specific room by its room number.
// It searches for the room in the list of rooms and prints its details if found.
    public void checkRoomStatus(String roomNumber) {
        for (Room r : rooms) {
            if (r.getRoomNumber().equalsIgnoreCase(roomNumber)) {
                System.out.println("\n" + r);
                return;
            }
        }
        System.out.println("\u001B[31mRoom " + roomNumber + " not found!\u001B[0m");
    }

// Method to book a room for a guest. It takes the room number, guest name, phone number, number of nights, payment method, and payment status as parameters.
// It checks if the guest name and phone number are not empty, 
// and if the number of nights is at least 1. If the room is available, 
// it creates a new Guest and Booking object, adds the booking to the list, 
// saves the booking data to a file, and prints a confirmation message along with the booking details. 
// If the room is already booked or not found, it displays an appropriate message.
    public void bookRoom(String roomNumber, String guestName, String phone, int nights, String paymentMethod, boolean isPaid) {
        if (guestName.isEmpty() || phone.isEmpty()) {
            System.out.println("\u001B[31m✖ Guest name and phone number cannot be empty!\u001B[0m");
            return;
        }
        if (nights <= 0) {
            System.out.println("\u001B[31m✖ Number of nights must be at least 1!\u001B[0m");
            return;
        }

        for (Room r : rooms) {
            if (r.getRoomNumber().equalsIgnoreCase(roomNumber)) {
                if (r.isBooked()) {
                    System.out.println("\u001B[31mSorry! Room " + roomNumber + " is already booked.\u001B[0m");
                } else {
                    Guest guest = new Guest(guestName, phone);
                    Booking booking = new Booking(guest, r, nights, paymentMethod, isPaid);
                    bookings.add(booking);
                    saveToFile();
                    System.out.println("\n\u001B[32m✔ Booking & Payment Recorded!\u001B[0m");
                    System.out.println("----------------------------------------");
                    System.out.println(booking);
                }
                return;
            }
        }
        System.out.println("\u001B[31mRoom " + roomNumber + " not found!\u001B[0m");
    }

// Method to cancel a booking by its booking ID. It searches for the booking in the list of bookings,
// marks the associated room as available, removes the booking from the list, saves the updated booking data to a file, and prints a confirmation message. If the booking ID is not found, it displays an appropriate message.
    public void cancelBooking(int bookingId) {
        for (int i = 0; i < bookings.size(); i++) {
            Booking b = bookings.get(i);
            if (b.getBookingId() == bookingId) {
                b.getRoom().setBooked(false);
                bookings.remove(i);
                saveToFile();
                System.out.println("\u001B[32m✔ Booking #" + bookingId + " has been canceled!\u001B[0m");
                return;
            }
        }
        System.out.println("\u001B[31mBooking ID #" + bookingId + " not found!\u001B[0m");
    }

// Method to search for available rooms based on room type and maximum price. It takes the desired room type and maximum price as parameters.
// It iterates through the list of rooms and checks if each room matches the specified criteria (type and price) 
// and is not currently booked. If matching rooms are found, it prints their details; otherwise, it displays a message 
// indicating that no available rooms match the search criteria. 
    public void searchRooms(String type, double maxPrice) {
        System.out.println("\n\u001B[36m\u001B[1m--- SEARCH RESULTS ---\u001B[0m");
        boolean found = false;
        // Iterate through the list of rooms and check for matches based on type, price, and availability
        for (Room r : rooms) {
            boolean matchType = type.isEmpty() || r.getRoomType().equalsIgnoreCase(type);
            boolean matchPrice = maxPrice <= 0 || r.getPricePerNight() <= maxPrice;
            if (matchType && matchPrice && !r.isBooked()) {
                System.out.println(r);
                found = true;
            }
        }
        if (!found) {
            System.out.println("\u001B[33mNo available rooms match your search criteria.\u001B[0m");
        }
    }

// Method to view all bookings in the hotel. It prints the details of each booking in the list of bookings.
    public void viewAllBookings() {
        System.out.println("\n\u001B[36m\u001B[1m--- ALL BOOKINGS (" + bookings.size() + ") ---\u001B[0m");
        if (bookings.isEmpty()) {
            System.out.println("\u001B[33mNo bookings found yet.\u001B[0m");
            return;
        }
        System.out.println("----------------------------------------");
        for (Booking b : bookings) {
            System.out.println(b);
        }
    }

// Method to extend the stay of a booking by adding extra nights. It takes the booking ID and the number of extra nights as parameters.
// It checks if the number of extra nights is at least 1. If the booking ID is found, it adds the extra nights to the booking, marks the 
// booking as unpaid, saves the updated booking data to a file, and prints a confirmation message along with the updated booking details. 
// If the booking ID is not found or if the number of extra nights is invalid, it displays an appropriate message.
    public void extendStay(int bookingId, int extraNights) {
        if (extraNights <= 0) {
            System.out.println("\u001B[31m✖ Extra nights must be at least 1!\u001B[0m");
            return;
        }
        for (Booking b : bookings) {
            if (b.getBookingId() == bookingId) {
                b.addNights(extraNights);
                saveToFile();
                System.out.println("\n\u001B[32m✔ Stay Extended! (Payment status updated to UNPAID for extra nights)\u001B[0m");
                System.out.println("----------------------------------------");
                System.out.println(b);
                return;
            }
        }
        System.out.println("\u001B[31mBooking ID #" + bookingId + " not found!\u001B[0m");
    }

// Method to process payment for a booking by its booking ID. It takes the booking ID and payment method as parameters.
// It checks if the booking ID is found. If the booking is already paid, it displays a message indicating that the booking is already paid. 
// If the booking is unpaid, it processes the payment using the specified method, marks the booking as paid, saves the updated booking data to a file,
// and prints a confirmation message along with the booking details. If the booking ID is not found, it displays an appropriate message.
    public void payBooking(int bookingId, String method) {
        for (Booking b : bookings) {
            if (b.getBookingId() == bookingId) {
                if (b.isPaid()) {
                    System.out.println("\u001B[33mℹ Booking #" + bookingId + " is already PAID!\u001B[0m");
                } else {
                    b.processPayment(method);
                    saveToFile();
                    System.out.println("\n\u001B[32m✔ Payment of $" + String.format("%.2f", b.calculateTotalCost()) + " Successful!\u001B[0m");
                    System.out.println("----------------------------------------");
                    System.out.println(b);
                }
                return;
            }
        }
        System.out.println("\u001B[31mBooking ID #" + bookingId + " not found!\u001B[0m");
    }
// Method to print a receipt for a booking by its booking ID. It searches for the booking in the list of bookings,
// generates a colored receipt using ANSI escape codes, and prints it to the console.
    public void printReceipt(int bookingId) {
        for (Booking b : bookings) {
            if (b.getBookingId() == bookingId) {
                System.out.println("\n" + b.generateColoredReceipt());

                String fileName = "Receipt_" + bookingId + ".txt";
                try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
                    writer.println(b.generateReceipt());
                    System.out.println("\u001B[32m✔ Receipt exported to file: " + fileName + "\u001B[0m");
                } catch (IOException e) {
                    System.out.println("\u001B[31m✖ Could not save receipt file: " + e.getMessage() + "\u001B[0m");
                }
                return;
            }
        }
        System.out.println("\u001B[31mBooking ID #" + bookingId + " not found!\u001B[0m");
    }

// Method to save the current list of bookings to a file. It writes each booking's string representation to the specified file.
    private void saveToFile() {
        // Use try-with-resources to ensure the PrintWriter is closed after use(Exception handling)
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Booking b : bookings) {
                writer.println(b.toFileString());
            }
        } catch (IOException e) {
            System.out.println("\u001B[31mError saving bookings to file: " + e.getMessage() + "\u001B[0m");
        }
    }

// Method to load bookings from a file. It reads each line from the specified file, parses the booking information, and adds the booking to the list of bookings.
    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        // Use try-with-resources to ensure the Scanner is closed after use(Exception handling)
        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts.length == 7) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    String phone = parts[2];
                    String roomNum = parts[3];
                    int nights = Integer.parseInt(parts[4]);
                    String payMethod = parts[5];
                    boolean paid = Boolean.parseBoolean(parts[6]);

                    for (Room r : rooms) {
                        if (r.getRoomNumber().equalsIgnoreCase(roomNum)) {
                            Guest guest = new Guest(name, phone);
                            bookings.add(new Booking(id, guest, r, nights, payMethod, paid));
                            break;
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("\u001B[31mError loading saved bookings: " + e.getMessage() + "\u001B[0m");
        }
    }
}