package Main;

import javax.swing.*;
import java.awt.event.*;

public class InvoiceGUI extends JFrame {
    private JTextField nameField = new JTextField(10);
    private JTextField priceField = new JTextField(5);
    private JTextField quantityField = new JTextField(5);
    private JTextArea outputArea = new JTextArea(10, 30);
    private Invoice invoice = new Invoice();

    public InvoiceGUI() {
        setTitle("Invoice Entry");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel = new JPanel();

        panel.add(new JLabel("Product Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Unit Price:"));
        panel.add(priceField);
        panel.add(new JLabel("Quantity:"));
        panel.add(quantityField);

        JButton addButton = new JButton("Add Line Item");
        panel.add(addButton);
        panel.add(new JScrollPane(outputArea));

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                double price = Double.parseDouble(priceField.getText());
                int quantity = Integer.parseInt(quantityField.getText());

                Product product = new Product(name, price);
                LineItem item = new LineItem(product, quantity);
                invoice.addItem(item);

                outputArea.setText(InvoicePrinter.print(invoice));
                nameField.setText("");
                priceField.setText("");
                quantityField.setText("");
            }
        });

        add(panel);
        pack();
        setVisible(true);
    }
}