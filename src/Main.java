public class Main {
    public static void main(String[] args) {

        Guest guest1 = new Guest(12, "Нурали", "87770545332");
        Room room67 = new Room(67, "premium", 14000, true);
        System.out.println("До брони: " + room67);
        if (room67.isAvailiable()) {
            Booking booking1 = new Booking(guest1, room67, 20);
            System.out.println("Создана бронь: " + booking1);
            System.out.println("К оплате: " + booking1.getTotalPrice() + " тг");
            System.out.println("После брони: " + room67);
            booking1.cancel();
            System.out.println("Возвращение на главную страницу" + room67);
        } else {
            System.out.println("Не удалось забронировать,комната уже забронирована");
        }
    }
}




