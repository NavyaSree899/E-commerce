package ecommerce2;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

class CartTableDialog {

    static void show(JFrame parent, Cart cart, boolean checkout) {

        String[] cols = {"No", "Product", "Brand", "Specification", "Color", "Price"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);

        for (int i = 0; i < cart.count; i++) {
            Product p = cart.items[i];
            model.addRow(new Object[]{
                    i + 1,
                    p.name,
                    p.brand,
                    p.spec,
                    p.color,
                    "₹" + p.price
            });
        }

        JTable table = new JTable(model);
        JScrollPane pane = new JScrollPane(table);
        pane.setPreferredSize(new java.awt.Dimension(650, 250));

        double total = cart.getTotal();

        if (!checkout) {
            JOptionPane.showMessageDialog(
                    parent,
                    new Object[]{pane, "Total Amount: ₹" + total},
                    "Your Cart",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            int ch = JOptionPane.showConfirmDialog(
                    parent,
                    new Object[]{pane, "Grand Total: ₹" + total + "\nProceed to payment?"},
                    "Checkout",
                    JOptionPane.YES_NO_OPTION
            );

            if (ch == JOptionPane.YES_OPTION) {
                PaymentService.makePayment(parent);
                JOptionPane.showMessageDialog(parent,
                        "Payment Successful ✅\nThank you for shopping!");
                System.exit(0);
            }
        }
    }
}
