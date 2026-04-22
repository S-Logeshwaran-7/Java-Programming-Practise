import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class RestaurantBillingApp {
    private JFrame frame;
    private JTextArea billArea;
    private JComboBox<String> menuDropdown;
    private JButton addButton, checkoutButton;
    private Connection conn;
    private double total = 0.0;

    public RestaurantBillingApp() {
        frame = new JFrame("Restaurant Billing System");
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        
        billArea = new JTextArea();
        billArea.setEditable(false);
        panel.add(new JScrollPane(billArea), BorderLayout.CENTER);
        
        JPanel bottomPanel = new JPanel();
        menuDropdown = new JComboBox<>();
        loadMenuItems();
        addButton = new JButton("Add Item");
        checkoutButton = new JButton("Checkout");
        
        bottomPanel.add(menuDropdown);
        bottomPanel.add(addButton);
        bottomPanel.add(checkoutButton);
        panel.add(bottomPanel, BorderLayout.SOUTH);
        
        addButton.addActionListener(e -> addItem());
        checkoutButton.addActionListener(e -> checkout());
        
        frame.add(panel);
        frame.setVisible(true);
        connectDatabase();
    }

    private void connectDatabase() {
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/restaurant", "root", "password");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadMenuItems() {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/restaurant", "root", "password");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT item_name FROM menu");
            
            while (rs.next()) {
                menuDropdown.addItem(rs.getString("item_name"));
            }
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void addItem() {
        String selectedItem = (String) menuDropdown.getSelectedItem();
        double price = getItemPrice(selectedItem);
        total += price;
        billArea.append(selectedItem + " - $" + price + "\n");
    }

    private double getItemPrice(String itemName) {
        try {
            PreparedStatement stmt = conn.prepareStatement("SELECT price FROM menu WHERE item_name = ?");
            stmt.setString(1, itemName);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getDouble("price");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    private void checkout() {
        billArea.append("\nTotal: $" + total + "\nThank you!\n");
    }

    public static void main(String[] args) {
        new RestaurantBillingApp();
    }
}