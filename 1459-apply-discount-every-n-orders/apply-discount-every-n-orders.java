import java.util.*;

class Cashier {

    private int n;
    private int discount;
    private int count;
    private HashMap<Integer, Integer> map;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.count = 0;

        map = new HashMap<>();

        // Store product ID -> price
        for (int i = 0; i < products.length; i++) {
            map.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {

        count++;

        double total = 0;

        // Calculate original bill
        for (int i = 0; i < product.length; i++) {
            int price = map.get(product[i]);
            total += price * amount[i];
        }

        // Apply discount to every nth customer
        if (count % n == 0) {
            total = total * (100 - discount) / 100.0;
        }

        return total;
    }
}