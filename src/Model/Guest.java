package Model;


public class Guest {
    private int id;
    private String name;
    private String phone;

    // Constructor 
    public Guest(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    // Métodos getter para acceder a los atributos
    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    // Retorna 
    public String toString() {
        return id + " - " + name + (phone != null && !phone.isBlank() ? " (Tel: " + phone + ")" : "");
    }
}

