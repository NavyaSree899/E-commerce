package ecommerce2;

class BillingService {

    static String generateBill(Cart cart) {
        StringBuilder bill = new StringBuilder();
        bill.append("------ BILL RECEIPT ------\n\n");

        int i = 1;
        for (Product p : cart.items) {
            bill.append(i++ + ". " + p.name + " - ₹" + p.price + "\n");
        }

        bill.append("\n--------------------------\n");
        bill.append("Grand Total: ₹" + cart.getTotal());

        return bill.toString();
    }
}
