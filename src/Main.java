//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Product prod1 = new Product(1, "Nokia", 1000, "телефон");
        Product prod2 = new Product(11, "Xiaomi", 134345, "пылесос");
        Product prod3 = new Product(3, "Xiaomi", 3000, "телефон");
        Product prod4 = new Product(3, "Sony", 3560, "телефон");
        System.out.println(prod3);
        System.out.println(prod2);
        System.out.println(prod3.equals(prod2));
        System.out.println(prod4);
        System.out.println(prod3);
        System.out.println(prod4.equals(prod3));

        Product[] basket1 = {prod2, prod1};
        Product[] basket2 = {prod2, prod2};
        Order order1 = new Order("Иван", basket1);
        Order order2 = new Order("Иван", basket1);
        Order order3 = new Order("Иван", basket2);
        Order order4 = new Order("Вася", basket1);

        System.out.println(order1);
        System.out.println(order2);
        System.out.println(order3);
        System.out.println(order4);
        System.out.println("Сравнение 1 и 2 заказав " + order1.equals(order2));
        System.out.println("Сравнение 1 и 3 заказав " + order1.equals(order3));
        System.out.println("Сравнение 2 и 4 заказав " + order2.equals(order4));
    }
}