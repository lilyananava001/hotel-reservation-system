
// This class stores info about each hotel room
public class Room {

    // Stores the room number, type, price, and availability
    private int roomNumber;
    private String roomType;
    private double price;
    private boolean available;

    // Creates a room with its number, type, and price
    public Room(int roomNumber, String roomType, double price) {
        this.roomType = roomType;
        this.roomNumber = roomNumber;
        this.price = price;
        this.available = true;
    }

    // Returns the room number
    public int getRoomNumber() {
        return roomNumber;
    }

    // Returns the room Type
    public String getRoomType(){
        return roomType;
    }

    //Returns the room price
    public double getPrice(){
        return price;
    }

    //checks if the room is available
    public boolean isAvailable(){
        return available;
    }

    // Updates the room's availability when booked or cancelled
    public void setAvailable(boolean available) {
        this.available = available;
    }

}
