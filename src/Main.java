import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        // ===================================
        // 🛒 Тестирование Product
        // ===================================

        Product p1 = new Product(101, "Смартфон X", 50000, "Электроника");
        Product p2 = new Product(101, "Смартфон Y", 60000, "Электроника"); // Равен p1 по id и category
        Product p3 = new Product(102, "Наушники Z", 10000, "Аксессуары");
        Product p4 = new Product(101, "Смартфон X", 50000, "Аксессуары"); // Не равен p1 по category

        System.out.println("--- Тестирование Product (toString и equals) ---");
        System.out.println("P1: " + p1);
        System.out.println("P3: " + p3);
        System.out.println("P4: " + p4);

        System.out.println("\nСравнение товаров:");
        // Сравнение 1: id и category совпадают -> true
        System.out.println("P1 равно P2? " + p1.equals(p2));
        // Сравнение 2: id или category не совпадают -> false
        System.out.println("P1 равно P3? " + p1.equals(p3));
        // Сравнение 3: id совпадает, category не совпадает -> false
        System.out.println("P1 равно P4? " + p1.equals(p4));

        System.out.println("\n==================================================");

        // ===================================
        // 📦 Тестирование Order
        // ===================================

        // Корзины для заказов
        Product[] basketA = {p1, p3};
        Product[] basketB = {p1, p3}; // Совпадает с basketA
        Product[] basketC = {p3, p1}; // Отличается порядком
        Product[] basketD = {p2, p3}; // Товары равны по логике Product.equals, но здесь p2 != p1 (по ссылке)

        Order o1 = new Order("Ivanov", basketA);
        Order o2 = new Order("Ivanov", basketB);
        Order o3 = new Order("Petrov", basketA);
        Order o4 = new Order("Ivanov", basketC); // Отличается порядком

        System.out.println("--- Тестирование Order (toString и equals) ---");
        System.out.println("O1: " + o1);
        System.out.println("O2: " + o2);
        System.out.println("O4: " + o4);

        System.out.println("\nСравнение заказов:");
        // Сравнение 1: customer и basket полностью совпадают -> true
        System.out.println("O1 равно O2? " + o1.equals(o2));
        // Сравнение 2: customer не совпадает -> false
        System.out.println("O1 равно O3? " + o1.equals(o3));
        // Сравнение 3: customer совпадает, но порядок в basket разный -> false
        System.out.println("O1 равно O4? " + o1.equals(o4));
    }
}