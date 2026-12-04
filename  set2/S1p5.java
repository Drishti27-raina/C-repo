


import java.util.HashMap;

class Product {
    int id;
    String name;
    double price;
    int quantity;

    Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    void display() {
        System.out.println(id + " " + name + " " + price + " " + quantity);
    }
}

public class S1p5 {
    public static void main(String[] args) {

        HashMap<Integer, Product> catalogue = new HashMap<>();

        // Add products
        catalogue.put(101, new Product(101, "Laptop", 50000, 5));
        catalogue.put(102, new Product(102, "Mouse", 700, 10));

        // Search product
        int searchID = 101;

        if (catalogue.containsKey(searchID)) {
            catalogue.get(searchID).display();
        } else {
            System.out.println("Product not found");
        }

        // Update price
        if (catalogue.containsKey(102)) {
            catalogue.get(102).price = 800;
        }

        // Remove product
        catalogue.remove(101);

        // Display all products
        System.out.println("All Products:");

        for (Product p : catalogue.values()) {
            p.display();
        }
    }
}
