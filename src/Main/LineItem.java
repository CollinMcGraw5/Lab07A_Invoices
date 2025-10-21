package Main;

public class LineItem {
    private int quantity;
    private Product product;

    public LineItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public double getTotal() {
        return quantity * product.getUnitPrice();
    }

    public String toString() {
        return quantity + " x " + product.getName() + " @ $" + product.getUnitPrice() + " = $" + getTotal();
    }
}