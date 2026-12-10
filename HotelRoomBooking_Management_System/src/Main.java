import java.util.Scanner;

public class Main {
    public static final String RESET  = "\u001B[0m";
    public static final String BOLD   = "\u001B[1m";
    public static final String RED    = "\u001B[31m";
    public static final String GREEN  = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE   = "\u001B[34m";
    public static final String CYAN   = "\u001B[36m";
    public static final String WHITE  = "\u001B[37m";

    public static void main(String[] args) {
        Hotel hotel = new Hotel();
        try (Scanner scanner = new Scanner(System.in)) {
            int choice = -1;

            do {
                System.out.println("\n" + CYAN + BOLD + "╔════════════════════════════════════════════════════╗" + RESET);
                System.out.println(CYAN + BOLD + "║       🏨 HOTEL ROOM BOOKING MANAGEMENT SYSTEM      ║" + RESET);
                System.out.println(CYAN + BOLD + "╠════════════════════════════════════════════════════╣" + RESET);
                System.out.println(CYAN + "║  " + GREEN + "[1]" + WHITE + " View Available Rooms                          " + CYAN + "║" + RESET);
                System.out.println(CYAN + "║  " + GREEN + "[2]" + WHITE + " Book a Room                                   " + CYAN + "║" + RESET);
                System.out.println(CYAN + "║  " + GREEN + "[3]" + WHITE + " Check Room Status                             " + CYAN + "║" + RESET);
                System.out.println(CYAN + "║  " + YELLOW + "[4]" + WHITE + " Cancel Booking                                " + CYAN + "║" + RESET);
                System.out.println(CYAN + "║  " + BLUE + "[5]" + WHITE + " Search Rooms (by Type or Price)               " + CYAN + "║" + RESET);
                System.out.println(CYAN + "║  " + CYAN + "[6]" + WHITE + " View All Bookings                             " + CYAN + "║" + RESET);
                System.out.println(CYAN + "║  " + GREEN + "[7]" + WHITE + " Extend Stay (Add Nights)                      " + CYAN + "║" + RESET);
                System.out.println(CYAN + "║  " + YELLOW + "[8]" + WHITE + " Make Payment (Pay for Booking)                " + CYAN + "║" + RESET);
                System.out.println(CYAN + "║  " + BLUE + "[9]" + WHITE + " Print / Export Receipt                        " + CYAN + "║" + RESET);
                System.out.println(CYAN + "║  " + RED + "[0]" + WHITE + " Exit                                          " + CYAN + "║" + RESET);
                System.out.println(CYAN + BOLD + "╚════════════════════════════════════════════════════╝" + RESET);
                System.out.print(YELLOW + BOLD + "➤ Select an option (0-9): " + RESET);

                String input = scanner.nextLine().trim();
                try {
                    choice = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println(RED + BOLD + "\n✖ Error: Please enter a valid number (0-9)!" + RESET);
                    choice = -1;
                    continue;
                }

                switch (choice) {
                    case 1 -> hotel.viewAvailableRooms();
                    case 2 -> {
                        System.out.println(BLUE + BOLD + "\n--- ENTER BOOKING DETAILS (Type 0 to cancel) ---" + RESET);
                        System.out.print(CYAN + "• Room Number (101, 102, 201, 202, 301): " + RESET);
                        String roomNum = scanner.nextLine().trim();
                        if (roomNum.equals("0")) break;

                        System.out.print(CYAN + "• Guest Name: " + RESET);
                        String name = scanner.nextLine().trim();
                        if (name.equals("0")) break;

                        System.out.print(CYAN + "• Phone Number: " + RESET);
                        String phone = scanner.nextLine().trim();
                        if (phone.equals("0")) break;

                        System.out.print(CYAN + "• Number of Nights: " + RESET);
                        String nightsStr = scanner.nextLine().trim();
                        if (nightsStr.equals("0")) break;

                        int nights;
                        try {
                            nights = Integer.parseInt(nightsStr);
                        } catch (NumberFormatException e) {
                            System.out.println(RED + "✖ Invalid number of nights!" + RESET);
                            break;
                        }

                        System.out.println(YELLOW + "\n--- SELECT PAYMENT OPTION ---" + RESET);
                        System.out.println("  [1] Cash (Pay Now)");
                        System.out.println("  [2] ABA / KHQR (Pay Now)");
                        System.out.println("  [3] Credit/Debit Card (Pay Now)");
                        System.out.println("  [4] Pay Later (At Check-in)");
                        System.out.print(CYAN + "• Choose payment (1-4): " + RESET);
                        String payChoice = scanner.nextLine().trim();

                        String method;
                        boolean isPaid = false;
                        switch (payChoice) {
                            case "1" -> { method = "Cash"; isPaid = true; }
                            case "2" -> { method = "ABA / KHQR"; isPaid = true; }
                            case "3" -> { method = "Card"; isPaid = true; }
                            case "4" -> method = "Pay Later";
                            default -> {
                                System.out.println(YELLOW + "ℹ Defaulted to Pay Later." + RESET);
                                method = "Pay Later";
                            }
                        }

                        hotel.bookRoom(roomNum, name, phone, nights, method, isPaid);
                    }
                    case 3 -> {
                        System.out.print(CYAN + "\n• Enter Room Number to Check (or 0 to cancel): " + RESET);
                        String roomNum = scanner.nextLine().trim();
                        if (!roomNum.equals("0")) hotel.checkRoomStatus(roomNum);
                    }
                    case 4 -> {
                        System.out.print(YELLOW + "\n• Enter Booking ID (e.g., 1001) or 0 to cancel: " + RESET);
                        String idStr = scanner.nextLine().trim().replace("#", "");
                        if (idStr.equals("0")) break;
                        try {
                            hotel.cancelBooking(Integer.parseInt(idStr));
                        } catch (NumberFormatException e) {
                            System.out.println(RED + "✖ Invalid Booking ID!" + RESET);
                        }
                    }
                    case 5 -> {
                        System.out.println(BLUE + BOLD + "\n--- SEARCH AVAILABLE ROOMS ---" + RESET);
                        System.out.print(CYAN + "• Room Type (Standard/Deluxe/Suite or Enter to skip): " + RESET);
                        String type = scanner.nextLine().trim();
                        System.out.print(CYAN + "• Max Price per Night (or 0 to skip): " + RESET);
                        String priceStr = scanner.nextLine().trim();
                        try {
                            double price = priceStr.isEmpty() ? 0 : Double.parseDouble(priceStr);
                            hotel.searchRooms(type, price);
                        } catch (NumberFormatException e) {
                            System.out.println(RED + "✖ Invalid price!" + RESET);
                        }
                    }
                    case 6 -> hotel.viewAllBookings();
                    case 7 -> {
                        System.out.print(GREEN + "\n• Enter Booking ID to extend (e.g., 1001) or 0 to cancel: " + RESET);
                        String idStr = scanner.nextLine().trim().replace("#", "");
                        if (idStr.equals("0")) break;
                        System.out.print(CYAN + "• Extra Nights to Add: " + RESET);
                        String extraStr = scanner.nextLine().trim();
                        try {
                            hotel.extendStay(Integer.parseInt(idStr), Integer.parseInt(extraStr));
                        } catch (NumberFormatException e) {
                            System.out.println(RED + "✖ Invalid input!" + RESET);
                        }
                    }
                    case 8 -> {
                        System.out.print(YELLOW + "\n• Enter Booking ID to pay (e.g., 1001) or 0 to cancel: " + RESET);
                        String idStr = scanner.nextLine().trim().replace("#", "");
                        if (idStr.equals("0")) break;

                        int bookingId;
                        try {
                            bookingId = Integer.parseInt(idStr);
                        } catch (NumberFormatException e) {
                            System.out.println(RED + "✖ Invalid Booking ID!" + RESET);
                            break;
                        }

                        System.out.println(YELLOW + "  [1] Cash   [2] ABA / KHQR   [3] Card" + RESET);
                        System.out.print(CYAN + "• Select Payment Method (1-3): " + RESET);
                        String mChoice = scanner.nextLine().trim();
                        String method = switch (mChoice) {
                            case "1" -> "Cash";
                            case "2" -> "ABA / KHQR";
                            case "3" -> "Card";
                            default -> "Cash";
                        };
                        hotel.payBooking(bookingId, method);
                    }
                    case 9 -> {
                        System.out.print(CYAN + "\n• Enter Booking ID for Receipt (e.g., 1001) or 0 to cancel: " + RESET);
                        String idStr = scanner.nextLine().trim().replace("#", "");
                        if (idStr.equals("0")) break;
                        try {
                            hotel.printReceipt(Integer.parseInt(idStr));
                        } catch (NumberFormatException e) {
                            System.out.println(RED + "✖ Invalid Booking ID!" + RESET);
                        }
                    }
                    case 0 -> System.out.println(GREEN + BOLD + "\n✔ All data saved. Exiting system. Thank you!" + RESET);
                    default -> System.out.println(RED + BOLD + "\n✖ Invalid option! Please choose between 0 and 9." + RESET);
                }
            } while (choice != 0);
        }
    }
}