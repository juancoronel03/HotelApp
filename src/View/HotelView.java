package View;

import Model.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import Logic.HotelService;


public class HotelView {
    private HotelService service;
    private Scanner sc;
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    // Constructor 
    public HotelView(HotelService service) {
        this.service = service;
        this.sc = new Scanner(System.in);
    }

    // Menú principal 
    public void showMenu() {
        int option;
        do {
            System.out.println("\n--- Gestion de Reservas - " + service.getHotel().getName() + " ---");
            System.out.println("1. Ver habitaciones disponibles");
            System.out.println("2. Crear reserva");
            System.out.println("3. Mostrar reservas");
            System.out.println("4. Guardar reservas");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            option = safeInt();

            switch (option) {
                case 1 -> listAvailableRooms();
                case 2 -> createReservation();
                case 3 -> showReservations();
                case 4 -> saveReservations();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción invalida.");
            }
        } while (option != 0);
    }

    // Lista de abitaciones disponibles
    private void listAvailableRooms() {
        List<Room> rooms = service.listAvailableRooms();
        if (rooms.isEmpty()) {
            System.out.println("No hay habitaciones disponibles.");
            return;
        }
        System.out.println("\nHabitaciones disponibles:");
        for (Room r : rooms) {
            System.out.println(r);
        }
    }

    // Crear una nueva reserva
    private void createReservation() {
        System.out.print("ID del cliente: ");
        int id = safeInt();
        System.out.print("Nombre del cliente: ");
        String name = sc.nextLine();
        System.out.print("Telefono : ");
        String phone = sc.nextLine();

        listAvailableRooms();
        System.out.print("Numero de habitacion a reservar: ");
        int number = safeInt();

        System.out.print("Fecha y hora de entrada (yyyy-MM-dd HH:mm) [ENTER = ahora]: ");
        String checkInStr = sc.nextLine();
        LocalDateTime checkIn;
        if (checkInStr.isBlank()) {
            checkIn = LocalDateTime.now();
        } else {
            try {
                checkIn = LocalDateTime.parse(checkInStr, FMT);
            } catch (DateTimeParseException ex) {
                System.out.println("Formato invalido. Usando fecha/hora actual.");
                checkIn = LocalDateTime.now();
            }
        }

        System.out.print("Cantidad de dias de estadia: ");
        int stayDays = safeInt();

        Reservation res = service.createReservation(id, name, phone, number, checkIn, stayDays);
        if (res != null) {
            System.out.println("Reserva creada:\n" + res);
        } else {
            System.out.println("No se pudo crear la reserva (habitación invalida o no disponible).");
        }
    }

    // Mostrar todas las reservas registradas
    private void showReservations() {
        List<Reservation> resList = service.getReservations();
        if (resList.isEmpty()) {
            System.out.println("No hay reservas registradas.");
            return;
        }
        System.out.println("\nReservas registradas:");
        for (Reservation r : resList) {
            System.out.println(r);
        }
    }

    // Guardar reservas en CSV
    private void saveReservations() {
        System.out.print("Ruta archivo CSV para guardar (src/persistence/reservas.csv): ");
        String path = sc.nextLine();
        if (path.isBlank()) path = "src/persistence/reservas.csv";
        service.saveReservationsCSV(path);
    }

    // Método auxiliar para leer enteros de forma segura
    private int safeInt() {
        while (true) {
            try {
                String s = sc.nextLine();
                return Integer.parseInt(s.trim());
            } catch (NumberFormatException e) {
                System.out.print("Valor numérico inválido. Intenta de nuevo: ");
            }
        }
    }
}
