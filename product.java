public class Product {
    private String sku;
    private String name;
    private double price;
    private int quantity;
    private int priority; // 1 (High) to 5 (Low)

    public Product(String sku, String name, double price, int quantity, int priority) {
        this.sku = sku;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.priority = priority;
    }

    public String getSku() { return sku; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public int getPriority() { return priority; }

    @Override
    public String toString() {
        return String.format("[%s] %s | $%.2f | Qty: %d | Priority: %d",
                sku, name, price, quantity, priority);
    }
}