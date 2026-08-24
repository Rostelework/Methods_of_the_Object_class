public class Main {
    public static void main(String[] args) {
        Product p1 = new Product(1, "Ноутбук", 150000, "Электроника");
        Product p2 = new Product(2, "Смартфон", 80000, "Электроника");
        Product p3 = new Product(1, "Планшет", 60000, "Электроника"); // id 1, но цена/название другие
        Product p4 = new Product(3, "Наушники", 15000, "Аудио");

        System.out.println("=== Товары ===");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);

        System.out.println("\n=== Сравнение товаров ===");
        System.out.println("p1.equals(p2): " + p1.equals(p2)); // false (разные id)
        System.out.println("p1.equals(p3): " + p1.equals(p3)); // true (id и category совпадают)
        System.out.println("p1.equals(p4): " + p1.equals(p4)); // false (разные id и category)
        System.out.println("p2.equals(p4): " + p2.equals(p4)); // false

        // Создаём заказы
        Product[] basket1 = {p1, p2};
        Product[] basket2 = {p1, p2};
        Product[] basket3 = {p1, p3}; // p3 == p1 по id и category, значит заказы равны basket1
        Product[] basket4 = {p2, p1}; // порядок другой
        Product[] basket5 = {p1, p4};

        Order order1 = new Order("Иван", basket1);
        Order order2 = new Order("Иван", basket2);
        Order order3 = new Order("Иван", basket3);
        Order order4 = new Order("Иван", basket4);
        Order order5 = new Order("Пётр", basket1);

        System.out.println("\n=== Заказы ===");
        System.out.println(order1);
        System.out.println(order2);
        System.out.println(order3);
        System.out.println(order4);
        System.out.println(order5);

        System.out.println("\n=== Сравнение заказов ===");
        System.out.println("order1.equals(order2): " + order1.equals(order2)); // true (всё совпадает)
        System.out.println("order1.equals(order3): " + order1.equals(order3)); // true (p3 равен p1)
        System.out.println("order1.equals(order4): " + order1.equals(order4)); // false (разный порядок товаров)
        System.out.println("order1.equals(order5): " + order1.equals(order5)); // false (разный покупатель)
        System.out.println("order2.equals(order3): " + order2.equals(order3)); // true
    }
}