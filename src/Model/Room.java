package Model;

public class Room {
    private int number;
    private String type;
    private double price;
    private boolean available;

    // Constructor
    public Room(int number, String type, double price, boolean available) {
        this.number = number;
        this.type = type;
        this.price = price;
        this.available = available;
    }

    // Métodos getter y setter
    public int getNumber() { return number; }
    public String getType() { return type; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    // Retorna una representación en texto de la habitación
    @Override
    public String toString() {
        return number + " - " + type + " - $" + price + " - " + (available ? "Disponible" : "Ocupada");
    }
}
