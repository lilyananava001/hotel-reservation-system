import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {

        //Creates a Scanner to get information from the user
        Scanner input = new Scanner(System.in);

        // Creates the hotel
        Hotel hotel = new Hotel("The Cozy Stay Hotel");

        // Adds our three hotel rooms and their prices
        hotel.addRoom(new Room(101, "single", 150.00));
        hotel.addRoom(new Room(102, "double", 200.00));
        hotel.addRoom(new Room(103, "suite", 250.00));

        // Keeps track of which option the user picks
        int choice;

        // Keeps showing the menu until the user chooses to exit
        do {
            System.out.println("=============================");
            System.out.println("  COZY STAY HOTEL  ");
            System.out.println("=============================");
            System.out.println("Welcome to our hotel");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Make a Reservation");
            System.out.println("3. Cancel a reservation");
            System.out.println("4. Exit");

            // Asks the user to pick an option
            System.out.print("Enter your choice");

            choice = input.nextInt();

            // Clears the Enter key so the next input works correctly
            input.nextLine();

            // If the user picks 1, it shows the available rooms
            if (choice == 1) {
                hotel.displayAvailableRoom();

                // If the user picks 2, they can make a reservation
            } else if (choice == 2) {
                System.out.println("==== MAKE RESERVATION ====");

                // Asks for the guest's information
                System.out.print("Enter your full name: ");
                String name = input.nextLine();

                System.out.print("Enter your phone number: ");
                String phone = input.nextLine();

                System.out.print("Enter your email: ");
                String email = input.nextLine();

                // Asks the user which room they want
                System.out.print("Enter your room number: ");
                int roomNumber = input.nextInt();
                input.nextLine();

                // Asks for the check-in and check-out dates
                System.out.print("Enter check-in date (MM/DD/YYYY): ");
                String checkIn = input.nextLine();

                System.out.print("Enter check-out date (MM/DD/YYYY): ");
                String checkOut = input.nextLine();

                // Looks for the room the user entered
                Room selectedRoom = hotel.findRoom(roomNumber);

                // Sets the date format for the reservation
                DateTimeFormatter formatter =
                        DateTimeFormatter.ofPattern("MM/dd/yyyy");

                // Checks if the dates were entered correctly
                try {

                    LocalDate startDate = LocalDate.parse(checkIn, formatter);
                    LocalDate endDate = LocalDate.parse(checkOut, formatter);

                    if (!endDate.isAfter(startDate)) {

                        System.out.println("Check-out date must be after check-in date.");

                    } else {

                        System.out.println("Dates entered successfully.");

                    }

                } catch (Exception e) {

                    System.out.println("Invalid date. Please use MM/DD/YYYY.");

                }


                if(checkIn.isEmpty() || checkOut.isEmpty()) {
                    System.out.println("Date cannot be empty.");
                }else{
                    System.out.println("Date entered successfully.");
                }


                if (selectedRoom == null) {

                    System.out.println("Sorry, that room does not exist.");

                } else if (!selectedRoom.isAvailable()) {

                    System.out.println("Sorry, that room has been booked.");

                } else {
                    System.out.println("Room is available!");

                    Guest guest = new Guest(name, phone, email);

                    Reservation reservation = new Reservation(
                            guest, selectedRoom, checkIn, checkOut);
                    hotel.addReservation(reservation);

                    selectedRoom.setAvailable(false);

                    reservation.displayReservation();

                    System.out.println("Your reservation is confirmed!");

                }
                System.out.println("Thank you! Your information has been entered.");
            } else if (choice == 3) {
                System.out.println("\n==== CANCEL RESERVATION ====");

                System.out.print("Enter the room number you want to cancel: ");
                int roomNumber = input.nextInt();
                input.nextLine();
                boolean cancelled = hotel.cancelReservation(roomNumber);

                if(cancelled) {
                    System.out.println("Your reservation has ben cancelled.");
                    System.out.println("Room " + roomNumber + " is now available");
                }else{
                    System.out.println("No active reservation was found for that room.");
                }
            } else if (choice == 4) {
                System.out.println("Thank you for visiting The cozy Stay Hotel!");
            } else {
                System.out.println("Invalid choice. Please try again.");
            }


        } while (choice != 4);
        input.close();
    }

}
