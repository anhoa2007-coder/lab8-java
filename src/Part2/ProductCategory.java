package Part2;

public enum ProductCategory {
    FOOD("Thực phẩm"),
    ELECTRONIC("Điện tử"),
    CLOTHING("Quần áo");

    private String displayName;

    ProductCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}