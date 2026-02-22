package ecommerce2;

class Product {
    String name;
    String brand;
    String spec;     
    String color;
    double price;

    Product(String name, String brand, String spec, String color, double price) {
        this.name = name;
        this.brand = brand;
        this.spec = spec;
        this.color = color;
        this.price = price;
    }
}
