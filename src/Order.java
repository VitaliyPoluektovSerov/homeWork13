import java.util.Arrays;

public class Order {
    public Order(String customer, Product[] basket) {
        this.customer = customer;
        this.basket = basket;
    }

    public String customer;
    public Product[] basket;

    @Override
    public String toString() {
        return "заказ - " + customer + Arrays.toString(basket);
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        if (customer != order.customer) {
            return false;
        } else {
            boolean flag = true;
            for (int i = 0; i < basket.length; i++) {
                if (!(basket[i].equals(order.basket[i]))) {
                    flag = false;
                    break;
                }
            }
            return flag;
        }

    }


}
