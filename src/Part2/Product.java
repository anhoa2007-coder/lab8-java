package Part2;

public class Product {
    private String id;
    private String name;
    private double price;
    private ProductCategory category;

    // Constructor đầy đủ
    public Product(String id, String name, double price, ProductCategory category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    // Getter và Setter
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public ProductCategory getCategory() { return category; }
    public void setCategory(ProductCategory category) { this.category = category; }

    // Override toString() để hiển thị thông tin đẹp hơn
    @Override
    public String toString() {
        return String.format("ID: %-5s | Tên: %-15s | Giá: %-10.2f | Loại: %s", 
                             id, name, price, category.getDisplayName());
    }
}