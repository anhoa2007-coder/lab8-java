package Part2;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product("P01", "Bánh mì", 15000, ProductCategory.FOOD));
        products.add(new Product("P02", "Laptop Dell", 25000000, ProductCategory.ELECTRONIC));
        products.add(new Product("P03", "Áo sơ mi", 350000, ProductCategory.CLOTHING));
        products.add(new Product("P04", "Sữa tươi", 12000, ProductCategory.FOOD));
        products.add(new Product("P05", "Iphone 15", 30000000, ProductCategory.ELECTRONIC));
        products.add(new Product("P06", "Quần Jean", 450000, ProductCategory.CLOTHING));
        products.add(new Product("P07", "Chuột Logitech", 500000, ProductCategory.ELECTRONIC));
        products.add(new Product("P08", "Thịt bò", 250000, ProductCategory.FOOD));

        System.out.println("--- DANH SÁCH SẢN PHẨM ---");
        products.forEach(System.out::println);

        Map<ProductCategory, Integer> countMap = new HashMap<>();
        Map<ProductCategory, Double> sumPriceMap = new HashMap<>();

        for (Product p : products) {
            ProductCategory cat = p.getCategory();
            
            countMap.put(cat, countMap.getOrDefault(cat, 0) + 1);
            
            sumPriceMap.put(cat, sumPriceMap.getOrDefault(cat, 0.0) + p.getPrice());
        }

        System.out.println("\n--- THỐNG KÊ SỐ LƯỢNG THEO LOẠI ---");
        for (Map.Entry<ProductCategory, Integer> entry : countMap.entrySet()) {
            System.out.println(entry.getKey().getDisplayName() + ": " + entry.getValue() + " sản phẩm");
        }

        System.out.println("\n--- THỐNG KÊ TỔNG GIÁ TRỊ THEO LOẠI ---");
        for (Map.Entry<ProductCategory, Double> entry : sumPriceMap.entrySet()) {
            System.out.printf("%s: %,.2f VNĐ\n", entry.getKey().getDisplayName(), entry.getValue());
        }
    }
}