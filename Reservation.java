public class Reservation {

    private Guest guest;
    private Room room;
    private String checkInDate;
    private String checkOutDate;

    public Reservation(Guest guest, Room room, String checkInDate, String checkOutDate) {

         this.guest = guest;
         this.room = room;
         this.checkInDate = checkInDate;
         this.checkOutDate = checkOutDate;
    }

    public void displayReservation() {

        System.out.println("==== RESERVATION CONFIRMATION ====");
        System.out.println("Guest Name:" + guest.getName());
        System.out.println("Room Number" + room.getRoomNumber() );
        System.out.println("Room Type" + room.getRoomType());
        System.out.println("check-in Date" + checkInDate);
        System.out.println("Check-out Date" + checkOutDate);
        System.out.println("Room Price: $" + room.getPrice());
    }
    public Room getRoom() {
        return room;
    }
}
