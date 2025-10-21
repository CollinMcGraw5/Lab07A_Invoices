package Main;

import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private List<LineItem> items = new ArrayList<>();

    public void addItem(LineItem item) {
        items.add(item);
    }

    public double getTotal() {
        return items.stream().mapToDouble(LineItem::getTotal).sum();
    }

    public List<LineItem> getItems() {
        return items;
    }
}