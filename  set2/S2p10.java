
import java.util.HashMap;

class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

class CartItem {
    Product product;
    int quantity;

    CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    double getAmount() {
        return product.price * quantity;
    }
}

class ShoppingCart {

    private HashMap<Integer, CartItem> cart = new HashMap<>();

    // Add product
    public void addProduct(Product p, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid quantity");
            return;
        }

        if (cart.containsKey(p.id)) {
            cart.get(p.id).quantity += quantity;
        } else {
            cart.put(p.id, new CartItem(p, quantity));
        }
    }

    // Update quantity
    public void updateQuantity(int id, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid quantity");
        } else if (cart.containsKey(id)) {
            cart.get(id).quantity = quantity;
        } else {
            System.out.println("Product not found");
        }
    }

    // Remove product
    public void removeProduct(int id) {
        cart.remove(id);
    }

    // Calculate subtotal
    public double getSubtotal() {

        double total = 0;

        for (CartItem item : cart.values()) {
            total += item.getAmount();
        }

        return total;
    }

    // Calculate discount
    public double getDiscount() {

        double total = getSubtotal();

        if (total >= 5000) {
            return total * 0.10;
        } else if (total >= 1000) {
            return total * 0.05;
        } else {
            return 0;
        }
    }

    // Display cart
    public void displayCart() {

        System.out.println("Product\tQuantity\tAmount");

        for (CartItem item : cart.values()) {
            System.out.println(
                item.product.name + "\t" +
                item.quantity + "\t\t" +
                item.getAmount()
            );
        }

        double subtotal = getSubtotal();
        double discount = getDiscount();
        double finalAmount = subtotal - discount;

        System.out.println("-------------------------");
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Discount: " + discount);
        System.out.println("Final Amount: " + finalAmount);
    }
}

public class S2p10{
    public static void main(String[] args) {

        Product p1 = new Product(101, "Keyboard", 800);
        Product p2 = new Product(102, "Mouse", 700);

        ShoppingCart cart = new ShoppingCart();

        cart.addProduct(p1, 2);
        cart.addProduct(p2, 1);

        cart.displayCart();
    }
}
