public class Room {
    private int room_number;
    private String type;
    private double PricePerNight;
    private boolean availiable;

    public Room(int room_number, String type, double PricePerNight, boolean availiable) {
        this.room_number = room_number;
        this.type = type;
        this.PricePerNight = PricePerNight;
        this.availiable = availiable;
    }

    public int getRoom_number() {
        return room_number;
    }

    public void setRoom_number(int room_number) {
        this.room_number = room_number;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getPricePerNight() {
        return PricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        PricePerNight = pricePerNight;
    }

    public boolean isAvailiable() {
        return availiable;
    }

    public void setAvailiable(boolean availiable) {
        this.availiable = availiable;
    }

    @Override
    public String toString() {
        String status = availiable ? "свободен" : "занят";
        return "Номер #" + room_number + " (" + type + ", " + PricePerNight + " тг/ночь) — " + status;
    }


}

