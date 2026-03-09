public class Product {
    private String productId;
    private String productName;
    private double price;
    private int stock;
    private String category;

    public Product(String productId, String productName, double price, int stock, String category) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    public void addStock(int quantity) {
        if (quantity > 0) {
            stock += quantity;
            System.out.println(quantity + " units added. New stock: " + stock);
        } else {
            System.out.println("Invalid quantity to add.");
        }
    }

    public void sellProduct(int quantity) {
        if (quantity > 0 && quantity <= stock) {
            stock -= quantity;
            System.out.println(quantity + " units sold. Remaining stock: " + stock);
        } else {
            System.out.println("Not enough stock available or invalid quantity.");
        }
    }

    public void applyDiscount(double percentage) {
        if (percentage > 0 && percentage <= 100) {
            double discountAmount = price * (percentage / 100);
            price -= discountAmount;
            System.out.println("Discount applied: " + percentage + "%. New price: " + price);
        } else {
            System.out.println("Invalid discount percentage.");
        }
    }

    public boolean isAvailable() {
        return stock > 0;
    }

    public void displayDetails() {
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + productName);
        System.out.println("Price: $" + price);
        System.out.println("Stock: " + stock);
        System.out.println("Category: " + category);
        System.out.println("Available: " + (isAvailable() ? "Yes" : "No"));
    }
}