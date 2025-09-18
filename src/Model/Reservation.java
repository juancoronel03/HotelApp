package Model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Reservation {
    private Guest guest;
    private Room room;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
    private int stayDays;

    // Formato de fecha y hora
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    // Constructor 
    public Reservation(Guest guest, Room room, LocalDateTime checkIn, int stayDays) {
        this.guest = guest;
        this.room = room;
        this.checkIn = checkIn;
        this.stayDays = stayDays;
        this.checkOut = checkIn.plusDays(stayDays);
    }

    // Métodos getter
    public Guest getGuest() { return guest; }
    public Room getRoom() { return room; }
    public LocalDateTime getCheckIn() { return checkIn; }
    public LocalDateTime getCheckOut() { return checkOut; }
    public int getStayDays() { return stayDays; }

    // Calcular el precio total de la reserva
    public double calculateTotalPrice() {
        return room.getPrice() * stayDays;
    }

    // Representación en texto de la reserva
    @Override
    public String toString() {
        return "Reserva -> Cliente: " + guest.getName() +
               ", Habitacin: " + room.getNumber() + " (" + room.getType() + ")" +
               ", Entrada: " + checkIn.format(FMT) +
               ", Salida: " + checkOut.format(FMT) +
               ", Dias: " + stayDays +
               ", Total: $" + calculateTotalPrice();
    }
}
