package View;

import Logic.HotelService;

public class HotelApp {
    public static void main(String[] args) {
        HotelService service = new HotelService("Hotel Felipe");
        service.loadRooms("src/persistence/habitaciones.csv"); 
        HotelView view = new HotelView(service); 
        view.showMenu(); 
    }
}

