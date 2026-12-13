public class Room {
    private int roomNumber;
    private String roomType;
    private double price;
    private boolean available;

    public Room(int roomNumber, String roomType, double price) {
        this.roomType = roomType;
        this.roomNumber = roomNumber;
        this.price = price;
        this.available = true;
    }
    public int getRoomNumber() {
        return roomNumber;
    }
    public String getRoomType(){
        return roomType;
    }
    public double getPrice(){
        return price;
    }
    public boolean isAvailable(){
        return available;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }

}
