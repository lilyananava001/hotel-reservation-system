// allows us to get info typed by user
import java.util.Scanner;
//allows our program to work with dates
import java.time.LocalDate;
// allows us to format how dates appear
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
                // starts as false because the dates have not been chacked.
                boolean validDates = false;

                // Checks if the dates were entered correctly
                try {

                    //Changes the dates into a format Java can read
                    LocalDate startDate = LocalDate.parse(checkIn, formatter);
                    LocalDate endDate = LocalDate.parse(checkOut, formatter);

                    // Makes sure the check-out dates is after check-in
                    if (endDate.isAfter(startDate)) {
                        validDates = true;

                        System.out.println("Dates entered successfully.");

                    } else {

                        System.out.println("Check-out date must be after check-in date.");

                    }

                    //Shows an error if the dates are not put in correctly
                } catch (Exception e) {

                    System.out.println("Invalid date. Please use MM/DD/YYYY.");

                }
                // Checks if the user left either date empty
                if(checkIn.isEmpty() || checkOut.isEmpty()) {
                    System.out.println("Date cannot be empty.");
                }else{
                    System.out.println("Date entered successfully.");
                }

                // Checks if the room number exists
                if (selectedRoom == null) {

                    System.out.println("Sorry, that room does not exist.");

                    //Checks if the room has already been booked
                } else if (!selectedRoom.isAvailable()) {

                    System.out.println("Sorry, that room has been booked.");

                }else if(!validDates) {
                    System.out.println("reservation cannot be completed because the dates are invalid.");

                } else {
                    System.out.println("Room is available!");

                    // Saves the guest's info
                    Guest guest = new Guest(name, phone, email);

                    // Creates a reservation with the guest, room, and dates
                    Reservation reservation = new Reservation(
                            guest, selectedRoom, checkIn, checkOut);

                    // Adds the reservation to our hotel
                    hotel.addReservation(reservation);

                    // Marks the room as booked
                    selectedRoom.setAvailable(false);

                    //Shows the reservation details
                    reservation.displayReservation();

                    System.out.println("Your reservation is confirmed!");

                }
                System.out.println("Thank you! Your information has been entered.");

                // If the user picks 3 they can cancel a reservation
            } else if (choice == 3) {
                System.out.println("\n==== CANCEL RESERVATION ====");

                // Ask which room the user wants to cancel
                System.out.print("Enter the room number you want to cancel: ");
                int roomNumber = input.nextInt();
                input.nextLine();

                // Tries to cancel the reservation
                boolean cancelled = hotel.cancelReservation(roomNumber);

                //Checks if the reservation was canceled
                if(cancelled) {
                    System.out.println("Your reservation has ben cancelled.");
                    System.out.println("Room " + roomNumber + " is now available");
                }else{
                    System.out.println("No active reservation was found for that room.");
                }

                // If the user picks 4 the program exits
            } else if (choice == 4) {
                System.out.println("Thank you for visiting The cozy Stay Hotel!");

                // Shows a message if the user enters the wrong option
            } else {
                System.out.println("Invalid choice. Please try again.");
            }

            // Repeats the menu until the user picks option 4
        } while (choice != 4);

        //Closes the input when the program is finished
        input.close();
    }

}
