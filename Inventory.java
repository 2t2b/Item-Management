import java.util.ArrayList;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Inventory {
    ArrayList<Product> list = new ArrayList<>();
    String file = "Inventory.txt";

    public Inventory() {
        try {
            List<String> lines = Files.readAllLines(Paths.get(file));

            for (String line : lines) {
                String[] d = line.split(",");
                list.add(new Product(
                        d[0],
                        Integer.parseInt(d[1]),
                        Integer.parseInt(d[2]),
                        Double.parseDouble(d[3])));
            }
        } catch (Exception e) {
            System.out.println("No file yet.");
        }
    }

    public void save() {
        try {
            String text = "";

            for (Product p : list) {
                text += p.name + "," + p.id + "," + p.quantity + "," + p.price + "\n";
            }

            Files.write(Paths.get(file), text.getBytes());

        } catch (Exception e) {
            System.out.println("Error saving.");
        }
    }

    public void add(Product p) {
        if (search(p.id) != null) {
            System.out.println("\n Error id already exist \n");
            return;
        }
        if (searchByName(p.name) != null) {
            System.out.println("\n Error name already exist \n");
            return;
        }
        list.add(p);
        System.out.println("Product added");
    }

    public void view() {
        if (list.isEmpty()) {
            System.out.println("no items");
            return;
        }

        for (Product p : list) {
            p.display();

            if (p.quantity <= 5) {
                System.out.println("Low stock alert " + p.name + " only " + p.quantity + " left! ");
            }
        }
    }

    public Product search(int id) {
        for (Product p : list) {
            if (p.id == id) {
                return p;
            }
        }
        return null;
    }

    public Product searchByName(String name) {
        for (Product p : list) {
            if (p.name.equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }

    public void update(int id, int quantity, double price) {
        Product p = search(id);
        if (p != null) {
            p.quantity = quantity;
            p.price = price;

            System.out.println("Updated");
        } else {
            System.out.println("not found");
        }
    }

    public void delete(int id) {
        Product p = search(id);
        if (p != null) {
            list.remove(p);

            System.out.println("Deleted");
        } else {
            System.out.println("not found");
        }
    }

    public void sellItem(int id, int amount) {
        Product p = search(id);

        if (p != null) {
            if (p.quantity >= amount) {
                p.quantity -= amount;
                System.out.println("sold " + "Items");
            }
            else {
                System.out.println("not enough stock");
            }
        } 
        else {
            System.out.println("Product not found.");
        }
    }

    public void restockProduct(int id, int amount) {
        Product p = search(id);

        if (p != null) {
            p.quantity += amount;
            System.out.println("Restocked " + amount + " item(s).");
        } else {
            System.out.println("Product not found.");
        }
    }
}