package ecommerce2;

import javax.swing.*;

class PaymentService {

    static void makePayment(JFrame parent) {

        String[] options = {"UPI", "Net Banking"};
        int choice = JOptionPane.showOptionDialog(
                parent,
                "Select Payment Method",
                "Payment",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (choice == 0) {
            JOptionPane.showInputDialog(parent, "Enter UPI ID:");
        } else {
            JOptionPane.showInputDialog(parent, "Enter Account Number:");
            JOptionPane.showInputDialog(parent, "Enter IFSC Code:");
        }
    }
}
