package Main;

public class InvoicePrinter {
    public static String print(Invoice invoice) {
        StringBuilder sb = new StringBuilder();
        for (LineItem item : invoice.getItems()) {
            sb.append(item.toString()).append("\n");
        }
        sb.append("Total Due: $").append(invoice.getTotal());
        return sb.toString();
    }
}