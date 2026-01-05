public class Main {
    public static void main(String[] args) {
        Category[] categories = {
            new Category(1, "Electronics", "Electronic devices and accessories"),
            new Category(2, "Clothing", "Apparel and footwear"),
            new Category(3, "Food", "Food and beverages")

        };

        System.out.println("Categories: ");
        for (Category category : categories) {
            System.out.println(category);
        }

        Product[] products = {
            new Product(1, "Laptop", 1, Unit.PIECE, 15, 3, 45000.0, "2025-01-10 08:00"),
            new Product(2, "T-Shirt", 2, Unit.PIECE, 200, 20, 1200.0, "2025-01-12 10:30"),
            new Product(3, "Coffee", 3, Unit.KILOGRAM, 500, 50, 500.0, "2025-01-14 09:15"),
        };

        System.out.println("Products: ");
        for (Product product : products) {
            System.out.println(product);
        }

        System.out.println("Available Units");
        for (Unit unit : Unit.values()) {
            System.out.println(unit);
        }

        Product product = products[0]; // первый продукт

        System.out.println("\nStock Level Demo:");
        System.out.println("Original quantity: " + product.getQuantity());

        product.setQuantity(product.getQuantity() + 10); // добавляем 10
        System.out.println("After adding 10 units: " + product.getQuantity());

        product.setQuantity(product.getQuantity() - 5); // убираем 5
        if (product.getQuantity() < 0) {
            product.setQuantity(0); // чтобы не было отрицательного
        }
        System.out.println("After removing 5 units: " + product.getQuantity());
    }

    
}
