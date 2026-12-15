// allows us to store multiple objects in a list
import java.util.ArrayList;

// This class manages the hotel rooms and reservations
public class Hotel {
    // We use private so that it protects the variables and so other classes can not change it
    // Stores the hotel name, rooms, and reservations
    private String hotelName;
    private ArrayList<Room> rooms;
    private ArrayList<Reservation> reservations;

    // Set up the hotel and create the lists
    public Hotel(String hotelName) {
        this.hotelName = hotelName;
        rooms = new ArrayList<>();
        reservations = new ArrayList<>();
    }

    // Adds a reservation to the hotel
    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    // Display all the rooms that are available
    public void addRoom(Room room) {
        rooms.add(room);
    }
    public void displayAvailableRoom() {

        System.out.println("\n==== AVAILABLE ROOMS ====");

        for(Room room : rooms) {
        if(room.isAvailable()) {
            System.out.println("Room Number:" + room.getRoomNumber());
            System.out.println("Room Type:" + room.getRoomType());
            System.out.println("Price: $" + room.getPrice());
            System.out.println("---------------------------");
        }

        }
    }

    // Finds a room using its room number
    public Room findRoom(int roomNumber) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }

        return null;
    }

    // Returns the hotel name
    public String getHotelName() {
        return hotelName;
    }

    // Cancels a reservation and makes the room available again
    public boolean cancelReservation(int roomNumber) {

        Room room = findRoom(roomNumber);

        if (room != null && !room.isAvailable()) {

            room.setAvailable(true);
            for (int i = 0; i< reservations.size(); i++) {

                if(reservations.get(i).getRoom() == room) {

                    reservations.remove(i);
                }
            }

            return  true;
        }
        return false;
    }
}
