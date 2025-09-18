package Logic;

import Model.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;


public class HotelService {
    private Hotel hotel;
    private List<Reservation> reservations;
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    // Constructor 
    public HotelService(String hotelName) {
        this.hotel = new Hotel(hotelName);
        this.reservations = new ArrayList<>();
    }

    // Getter para acceder al hotel
    public Hotel getHotel() { return hotel; }

    public void loadRooms(String file) {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line = br.readLine(); // intenta saltar cabecera (si la hay)
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] d = line.split(",");
                int number = Integer.parseInt(d[0].trim());
                String type = d[1].trim();
                double price = Double.parseDouble(d[2].trim());
                boolean available = Boolean.parseBoolean(d[3].trim());
                Room r = new Room(number, type, price, available);
                hotel.addRoom(r);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado: " + file);
        } catch (IOException e) {
            System.out.println("Error leyendo archivo: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Formato CSV invalido o error: " + e.getMessage());
        }
    }

    public List<Room> listAvailableRooms() {
        List<Room> availableRooms = new ArrayList<>();
        for (Room r : hotel.getRooms()) {
            if (r.isAvailable()) availableRooms.add(r);
        }
        return availableRooms;
    }

   
    public Reservation createReservation(int guestId, String guestName, String phone,
                                         int roomNumber, LocalDateTime checkIn, int stayDays) {
        Room r = hotel.findByNumber(roomNumber);
        if (r == null) return null;
        if (!r.isAvailable()) return null;

        Guest g = new Guest(guestId, guestName, phone);
        Reservation res = new Reservation(g, r, checkIn, stayDays);
        reservations.add(res);
        r.setAvailable(false); // marcar como ocupada
        return res;
    }

    // Getter para obtener todas las reservas
    public List<Reservation> getReservations() {
        return reservations;
    }

   
    public void saveReservationsCSV(String file) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write("guestId,name,phone,room,checkIn,checkOut,days,total");
            bw.newLine();
            for (Reservation r : reservations) {
                String line = String.join(",",
                    String.valueOf(r.getGuest().getId()),
                    escapeCSV(r.getGuest().getName()),
                    escapeCSV(r.getGuest().getPhone() == null ? "" : r.getGuest().getPhone()),
                    String.valueOf(r.getRoom().getNumber()),
                    r.getCheckIn().format(FMT),
                    r.getCheckOut().format(FMT),
                    String.valueOf(r.getStayDays()),
                    String.valueOf(r.calculateTotalPrice())
                );
                bw.write(line);
                bw.newLine();
            }
            System.out.println("Reservas guardadas en: " + file);
        } catch (IOException e) {
            System.out.println("Error guardando reservas: " + e.getMessage());
        }
    }

    //  caracteres especiales 
    private String escapeCSV(String s) {
        if (s == null) return "";
        if (s.contains(",") || s.contains("\"")) {
            s = s.replace("\"", "\"\"");
            return "\"" + s + "\"";
        }
        return s;
    }
}
