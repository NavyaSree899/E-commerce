package ecommerce2;

import javax.swing.*;
import java.awt.*;

public class MainAppSwing extends JFrame {

    Cart cart = new Cart();

    Product[] electronics = new Product[40];
    Product[] fashion = new Product[40];
    Product[] homeDecor = new Product[40];
    Product[] household = new Product[40];
    Product[] stationery = new Product[40];

    public MainAppSwing() {

        setTitle("E-Commerce Store");
        setSize(400, 400);
        setLayout(new GridLayout(8, 1, 5, 5));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        loadProducts();

        add(createButton("Electronics", electronics));
        add(createButton("Fashion", fashion));
        add(createButton("Home Decor", homeDecor));
        add(createButton("Household", household));
        add(createButton("Stationery", stationery));

        JButton viewCart = new JButton("View Cart");
        viewCart.addActionListener(e ->
                CartTableDialog.show(this, cart, false)
        );
        add(viewCart);

        JButton checkout = new JButton("Checkout");
        checkout.addActionListener(e -> {
            if (cart.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Cart is empty!");
            } else {
                CartTableDialog.show(this, cart, true);
            }
        });
        add(checkout);

        JButton exit = new JButton("Exit");
        exit.addActionListener(e -> System.exit(0));
        add(exit);

        setVisible(true);
    }

    JButton createButton(String title, Product[] products) {
        JButton btn = new JButton(title);
        btn.addActionListener(e -> showProducts(products, title));
        return btn;
    }

    void showProducts(Product[] products, String title) {

        String[] cols = {"No", "Product", "Brand", "Spec", "Color", "Price"};
        Object[][] data = new Object[products.length][6];

        for (int i = 0; i < products.length; i++) {
            Product p = products[i];
            data[i] = new Object[]{i + 1, p.name, p.brand, p.spec, p.color, p.price};
        }

        JTable table = new JTable(data, cols);
        JScrollPane pane = new JScrollPane(table);

        int ch = JOptionPane.showConfirmDialog(
                this,
                pane,
                title + " (Select row & click YES to add)",
                JOptionPane.YES_NO_OPTION
        );

        if (ch == JOptionPane.YES_OPTION) {
            int row = table.getSelectedRow();
            if (row >= 0) {
                cart.add(products[row]);
                JOptionPane.showMessageDialog(this, "Product added to cart!");
            }
        }
    }

    void loadProducts() {

        String[] brandsE = {"Samsung", "Apple", "OnePlus", "Xiaomi"};
        String[] specsE = {"6GB/128GB", "8GB/128GB", "8GB/256GB", "12GB/256GB"};
        String[] colors = {"Black", "Blue", "White", "Silver"};

        for (int i = 0; i < 40; i++) {
            electronics[i] = new Product(
                    "Smartphone " + (i + 1),
                    brandsE[i % brandsE.length],
                    specsE[i % specsE.length],
                    colors[i % colors.length],
                    15000 + i * 500
            );
        }

        String[] brandsF = {"Nike", "Adidas", "Puma", "Zara"};
        String[] sizes = {"S", "M", "L", "XL"};

        for (int i = 0; i < 40; i++) {
            fashion[i] = new Product(
                    "Fashion Item " + (i + 1),
                    brandsF[i % brandsF.length],
                    "Size " + sizes[i % sizes.length],
                    colors[i % colors.length],
                    999 + i * 50
            );
        }

        for (int i = 0; i < 40; i++) {
            homeDecor[i] = new Product(
                    "Decor Item " + (i + 1),
                    "IKEA",
                    "Wood / Glass",
                    colors[i % colors.length],
                    1500 + i * 100
            );
        }

        for (int i = 0; i < 40; i++) {
            household[i] = new Product(
                    "Grocery Item " + (i + 1),
                    "Tata",
                    (i % 2 == 0 ? "1kg" : "500g"),
                    "Pack",
                    200 + i * 20
            );
        }

        for (int i = 0; i < 40; i++) {
            stationery[i] = new Product(
                    "Stationery Item " + (i + 1),
                    "Classmate",
                    "Type " + (i % 4 + 1),
                    colors[i % colors.length],
                    50 + i * 10
            );
        }
    }

    public static void main(String[] args) {
        new MainAppSwing();
    }
}
