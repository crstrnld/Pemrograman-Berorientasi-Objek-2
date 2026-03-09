public class main {
    public static void main(String[] args) {
        Product laptop = new Product("P001", "Gaming Laptop", 1500.00, 10, "Electronics");

        laptop.displayDetails();
        laptop.addStock(5);
        laptop.sellProduct(3);
        laptop.applyDiscount(10);
        laptop.displayDetails();
    }
}