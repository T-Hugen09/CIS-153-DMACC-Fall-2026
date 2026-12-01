import javax.swing.*;
import java.awt.*;

public class InventoryAppGUI extends JFrame {
    private CustomHashTable hashTable = new CustomHashTable(31);
    private SinglyLinkedList activeCatalog = new SinglyLinkedList();

    private JTextField skuField = new JTextField(10);
    private JTextField nameField = new JTextField(12);
    private JTextField priceField = new JTextField(8);
    private JTextField qtyField = new JTextField(6);
    private JTextField priorityField = new JTextField(5);
    private JTextField searchSkuField = new JTextField(10);
    private JTextArea displayArea = new JTextArea(14, 52);

    public InventoryAppGUI() {
        setTitle("Warehouse Inventory Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Top Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(3, 4, 6, 6));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add / Update Stock Item"));
        inputPanel.add(new JLabel("SKU (e.g., SKU-101):"));
        inputPanel.add(skuField);
        inputPanel.add(new JLabel("Product Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Price ($):"));
        inputPanel.add(priceField);
        inputPanel.add(new JLabel("Quantity:"));
        inputPanel.add(qtyField);
        inputPanel.add(new JLabel("Priority (1-5):"));
        inputPanel.add(priorityField);

        JButton addButton = new JButton("Add Item");
        JButton removeButton = new JButton("Remove by SKU");
        inputPanel.add(addButton);
        inputPanel.add(removeButton);

        // Middle Search & Sort Panel
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controlPanel.setBorder(BorderFactory.createTitledBorder("Lookup & Reports"));
        controlPanel.add(new JLabel("Lookup SKU:"));
        controlPanel.add(searchSkuField);
        JButton searchButton = new JButton("Fast Lookup");
        JButton sortPriceButton = new JButton("Sort by Price");
        JButton sortPriorityButton = new JButton("Sort by Priority");
        controlPanel.add(searchButton);
        controlPanel.add(sortPriceButton);
        controlPanel.add(sortPriorityButton);

        // Display Area
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(displayArea);

        add(inputPanel, BorderLayout.NORTH);
        add(controlPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        // Event Listeners
        addButton.addActionListener(e -> handleAddProduct());
        removeButton.addActionListener(e -> handleRemoveProduct());
        searchButton.addActionListener(e -> handleLookup());
        sortPriceButton.addActionListener(e -> refreshDisplaySorted(MergeSortUtil.SortCriteria.PRICE));
        sortPriorityButton.addActionListener(e -> refreshDisplaySorted(MergeSortUtil.SortCriteria.PRIORITY));

        seedSampleData();
        pack();
        setLocationRelativeTo(null);
    }

    private void handleAddProduct() {
        String sku = skuField.getText().trim().toUpperCase();
        String name = nameField.getText().trim();

        // Input Validation
        if (sku.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "SKU and Product Name cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (hashTable.get(sku) != null) {
            JOptionPane.showMessageDialog(this, "Duplicate SKU detected. Remove existing item first.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double price = Double.parseDouble(priceField.getText().trim());
            int qty = Integer.parseInt(qtyField.getText().trim());
            int priority = Integer.parseInt(priorityField.getText().trim());

            if (price < 0 || qty < 0 || priority < 1 || priority > 5) {
                JOptionPane.showMessageDialog(this, "Price/Qty must be >= 0 and Priority must be between 1 and 5.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Product p = new Product(sku, name, price, qty, priority);
            hashTable.put(sku, p);
            activeCatalog.add(p);
            clearInputs();
            refreshDisplayRaw();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Price, Quantity, and Priority must be valid numbers.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleRemoveProduct() {
        String sku = skuField.getText().trim().toUpperCase();
        if (sku.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter a SKU in the SKU box to remove.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (hashTable.remove(sku)) {
            activeCatalog.removeBySku(sku);
            refreshDisplayRaw();
        } else {
            JOptionPane.showMessageDialog(this, "SKU not found.", "Not Found", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleLookup() {
        String sku = searchSkuField.getText().trim().toUpperCase();
        Product found = hashTable.get(sku);
        if (found != null) {
            displayArea.setText("=== HASH TABLE O(1) LOOKUP RESULT ===\n" + found);
        } else {
            displayArea.setText("No product found with SKU: " + sku);
        }
    }

    private void refreshDisplayRaw() {
        StringBuilder sb = new StringBuilder("=== ACTIVE CATALOG (SINGLY LINKED LIST) ===\n");
        for (Product p : activeCatalog.toArray()) {
            sb.append(p).append("\n");
        }
        displayArea.setText(sb.toString());
    }

    private void refreshDisplaySorted(MergeSortUtil.SortCriteria criteria) {
        Product[] items = activeCatalog.toArray();
        MergeSortUtil.mergeSort(items, criteria);
        StringBuilder sb = new StringBuilder("=== MERGE SORT REPORT BY " + criteria + " ===\n");
        for (Product p : items) {
            sb.append(p).append("\n");
        }
        displayArea.setText(sb.toString());
    }

    private void clearInputs() {
        skuField.setText("");
        nameField.setText("");
        priceField.setText("");
        qtyField.setText("");
        priorityField.setText("");
    }

    private void seedSampleData() {
        Product[] samples = {
            new Product("SKU-104", "Industrial Barcode Scanner", 149.99, 12, 2),
            new Product("SKU-101", "Thermal Label Roll (500ct)", 18.50, 45, 1),
            new Product("SKU-109", "Heavy Duty Pallet Jack", 425.00, 3, 4),
            new Product("SKU-102", "Shipping Boxes Medium (25pk)", 32.00, 20, 1)
        };
        for (Product p : samples) {
            hashTable.put(p.getSku(), p);
            activeCatalog.add(p);
        }
        refreshDisplayRaw();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InventoryAppGUI().setVisible(true));
    }
}