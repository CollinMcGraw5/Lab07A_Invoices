package Tests;

import Main.Product;
import Main.LineItem;
import Main.Invoice;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LineItemTest {

    @Test
    public void testLineItemTotal() {
        Product p = new Product("Gadget", 3.0);
        LineItem item = new LineItem(p, 4);
        assertEquals(12.0, item.getTotal());
    }

    @Test
    public void testLineItemToString() {
        Product p = new Product("Gadget", 3.0);
        LineItem item = new LineItem(p, 2);
        String expected = "2 x Gadget @ $3.0 = $6.0";
        assertEquals(expected, item.toString());
    }
}