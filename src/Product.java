import java.util.Objects;

public class Product {
    private final int id;
    private final String name;
    private final int price;
    private final String category;

    public Product(int id, String name, int price, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    // Геттеры (не обязательны по условию, но полезны)
    public int getId() {
        return id;
    }

    public String getCategory() {
        return category;
    }

    // Переопределение toString()
    @Override
    public String toString() {
        return "Товар[" +
                "артикул=" + id +
                ", название=" + name +
                ", цена=" + price +
                ", категория=" + category +
                "]";
    }

    // Переопределение equals(): товары равны при совпадении id и category
    @Override
    public boolean equals(Object o) {
        // 1. Сравнение ссылок
        if (this == o) return true;

        // 2. Проверка на null и сравнение типов
        if (o == null || getClass() != o.getClass()) return false;

        // 3. Приведение типа
        Product product = (Product) o;

        // 4. Сравнение id и category
        // category сравниваем через Objects.equals() для корректной обработки null
        return id == product.id &&
                Objects.equals(category, product.category);
    }

    // Рекомендуется переопределять hashCode() вместе с equals()
    @Override
    public int hashCode() {
        return Objects.hash(id, category);
    }
}