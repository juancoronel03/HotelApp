package Model;

import java.util.ArrayList;
import java.util.List;

public class Hotel {
    private String name;
    private List<Room> rooms;

    // Constructor q
    public Hotel(String name) {
        this.name = name;
        this.rooms = new ArrayList<>();
    }


    public String getName() { return name; }
    public void addRoom(Room r) { rooms.add(r); }

    public List<Room> getRooms() { return rooms; }

    // Buscar una habitación por su número
    public Room findByNumber(int number) {
        for (Room r : rooms) {
            if (r.getNumber() == number) return r;
        }
        return null;
    }
}

