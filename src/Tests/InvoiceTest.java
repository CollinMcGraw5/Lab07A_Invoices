package Tests;

import Main.Product;
import Main.LineItem;
import Main.Invoice;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InvoiceTest {

    @Test
    public void testInvoiceTotal() {
        Invoice invoice = new Invoice();
        invoice.addItem(new LineItem(new Product("A", 1.0), 2)); // $2.0
        invoice.addItem(new LineItem(new Product("B", 2.0), 3)); // $6.0
        assertEquals(8.0, invoice.getTotal());
    }

    @Test
    public void testInvoiceItemsCount() {
        Invoice invoice = new Invoice();
        invoice.addItem(new LineItem(new Product("A", 1.0), 1));
        invoice.addItem(new LineItem(new Product("B", 2.0), 1));
        assertEquals(2, invoice.getItems().size());
    }
}