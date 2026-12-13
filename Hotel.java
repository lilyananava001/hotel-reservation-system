import java.util.ArrayList;

public class Hotel {
    private String hotelName;
    private ArrayList<Room> rooms;
    private ArrayList<Reservation> reservations;

    public Hotel(String hotelName) {
        this.hotelName = hotelName;
        rooms = new ArrayList<>();
        reservations = new ArrayList<>();
    }
    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    public void addRoom(Room room) {
        rooms.add(room);
    }
    public void displayAvailableRoom() {

        System.out.println("\n==== AVAILABLE ROOMS ====");

        for(Room room : rooms) {
        if(room.isAvailable()) {
            System.out.println("Room Number:" + room.getRoomNumber());
            System.out.println("Room Type" + room.getRoomType());
            System.out.println("Price: $" + room.getPrice());
            System.out.println("---------------------------");
        }

        }
    }
    public Room findRoom(int roomNumber) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }

        return null;
    }

    public String getHotelName() {
        return hotelName;
    }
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
