package Tests;

import Main.Product;
import Main.LineItem;
import Main.Invoice;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {

    @Test
    public void testProductFields() {
        Product p = new Product("Widget", 2.5);
        assertEquals("Widget", p.getName());
        assertEquals(2.5, p.getUnitPrice());
    }
}