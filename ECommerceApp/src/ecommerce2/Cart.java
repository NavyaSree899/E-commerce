package ecommerce2;

class Cart {
    Product[] items = new Product[200];
    int count = 0;

    void add(Product p) {
        items[count++] = p;
    }

    boolean isEmpty() {
        return count == 0;
    }

    double getTotal() {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += items[i].price;
        }
        return total;
    }
}
