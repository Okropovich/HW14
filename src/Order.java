import java.util.Arrays;
import java.util.Objects;

public class Order {
    private final String customer;
    private final Product[] basket;

    public Order(String customer, Product[] basket) {
        this.customer = customer;
        this.basket = basket;
    }

    // Переопределение toString()
    @Override
    public String toString() {
        return "Заказ[" +
                "клиент=" + customer +
                ", корзина=" + Arrays.toString(basket) +
                "]";
    }

    // Переопределение equals(): сравнение по customer и basket
    @Override
    public boolean equals(Object o) {
        // 1. Сравнение ссылок
        if (this == o) return true;

        // 2. Проверка на null и сравнение типов
        if (o == null || getClass() != o.getClass()) return false;

        // 3. Приведение типа
        Order order = (Order) o;

        // 4. Сравнение customer
        if (!Objects.equals(customer, order.customer)) return false;

        // 5. Сравнение массивов (корзин)
        if (basket.length != order.basket.length) return false;

        // Поэлементное сравнение
        for (int i = 0; i < basket.length; i++) {
            Product thisProduct = this.basket[i];
            Product otherProduct = order.basket[i];

            // Проверка на null: если один элемент null, а другой нет, они не равны
            if (thisProduct == null) {
                if (otherProduct != null) {
                    return false;
                }
            } else {
                // Используем реализованный equals() класса Product
                if (!thisProduct.equals(otherProduct)) {
                    // При несовпадении (equals вернул false) немедленно прерываем и возвращаем false
                    return false;
                }
            }
        }

        // Если все проверки пройдены
        return true;
    }

    // Рекомендуется переопределять hashCode() вместе с equals()
    // Для массивов нужно использовать Arrays.hashCode()
    @Override
    public int hashCode() {
        int result = Objects.hash(customer);
        result = 31 * result + Arrays.hashCode(basket);
        return result;
    }
}