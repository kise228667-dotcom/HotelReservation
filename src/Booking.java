public class Booking {
    private Guest guest;
    private Room room;
    private int nights;
    private double totalPrice;

    public Booking(Guest guest, Room room, int nights) {
        this.guest = guest;
        this.room = room;
        this.nights = nights;
        this.totalPrice = room.getPricePerNight() * nights;
        room.setAvailiable(false);
    }

    public Guest getGuest() {
        return guest;


    }

    public Room getRoom() {
        return room;
    }

    public int getNights() {
        return nights;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    @Override
    public String toString() {
        return guest.getName() + ", номер #" + room.getRoom_number() +
                ", ночей: " + nights + ", итого: " + totalPrice + " тг";
    }

    public void cancel() {
        room.setAvailiable(true);
    }

}
