import java.util.Arrays;
import java.util.Objects;

public class Order {
    private String customer;
    private Product[] basket;

    public Order(String customer, Product[] basket) {
        this.customer = customer;
        this.basket = basket;
    }

    public String getCustomer() {
        return customer;
    }

    public Product[] getBasket() {
        return basket;
    }

    @Override
    public String toString() {
        return "Заказ[покупатель=" + customer +
                ", корзина=" + Arrays.toString(basket) + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Order order = (Order) obj;

        if (!Objects.equals(customer, order.customer)) return false;

        // Сравнение массивов
        Product[] otherBasket = order.basket;
        if (basket == null && otherBasket == null) return true;
        if (basket == null || otherBasket == null) return false;
        if (basket.length != otherBasket.length) return false;

        for (int i = 0; i < basket.length; i++) {
            Product p1 = basket[i];
            Product p2 = otherBasket[i];

            // Если оба null — считаем равными
            if (p1 == null && p2 == null) continue;
            // Если один null, другой нет — не равны
            if (p1 == null || p2 == null) return false;
            // Сравниваем через equals() класса Product
            if (!p1.equals(p2)) return false;
        }

        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(customer, Arrays.hashCode(basket));
    }
}