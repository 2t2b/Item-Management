import java.text.DecimalFormat;

public class Product{

    String name;
    int id;
    int quantity;
    double price;

    DecimalFormat df = new DecimalFormat("#.##");

    public Product(String name, int id, int quantity, double price) {
        this.name = name;
        this.id = id;
        this.quantity = quantity;
        this.price = price;
    }

    public void display() {
        System.out.println();
        System.out.println(name + " | id: " + id + " | qty: " + quantity + " | price: " +  df.format(price) + " | " );
    }
}


