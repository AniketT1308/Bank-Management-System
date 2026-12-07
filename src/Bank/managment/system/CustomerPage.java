
package Bank.managment.system;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.*;

public class CustomerPage extends JFrame {

    private final Color green = new Color(20, 59, 42);
    private final Color lightGreen = new Color(35, 122, 75);
    private final Color gold = new Color(213, 174, 85);
    private final Color background = new Color(245, 247, 245);

    private JTable customerTable;
    private DefaultTableModel model;
    private JTextField searchField;
    private JLabel totalLabel;

    public CustomerPage() {
        setTitle("Bank Management - Customers");
        setSize(1200, 650);
        setMinimumSize(new Dimension(900, 500));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(background);
        setLayout(new BorderLayout(0, 0));

        add(createHeader(), BorderLayout.NORTH);
        add(createMainPanel(), BorderLayout.CENTER);

        loadCustomers("");
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(green);
        header.setBorder(new EmptyBorder(20, 25, 20, 25));

        JPanel brand = new JPanel(new GridLayout(2, 1, 0, 5));
        brand.setOpaque(false);

        JLabel title = new JLabel("BANK ADMINISTRATION");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 23));

        JLabel subtitle = new JLabel("Customer Management Portal");
        subtitle.setForeground(new Color(215, 230, 220));
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));

        brand.add(title);
        brand.add(subtitle);

        JButton backButton = new JButton("← Back to Dashboard");
        styleButton(backButton, gold, green);

        backButton.addActionListener(e -> dispose());

        header.add(brand, BorderLayout.WEST);
        header.add(backButton, BorderLayout.EAST);

        return header;
    }

    private JPanel createMainPanel() {
        JPanel main = new JPanel(new BorderLayout(0, 18));
        main.setBackground(background);
        main.setBorder(new EmptyBorder(22, 25, 25, 25));

        JPanel top = new JPanel(new BorderLayout(15, 12));
        top.setOpaque(false);

        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 5));
        heading.setOpaque(false);

        JLabel pageTitle = new JLabel("Customer Details");
        pageTitle.setFont(new Font("SansSerif", Font.BOLD, 25));
        pageTitle.setForeground(green);

        totalLabel = new JLabel("Loading customers...");
        totalLabel.setForeground(Color.GRAY);
        totalLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));

        heading.add(pageTitle);
        heading.add(totalLabel);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        actions.setOpaque(false);

        searchField = new JTextField(18);
        searchField.setPreferredSize(new Dimension(200, 38));
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        searchField.setToolTipText("Search by name, form number or card number");

        JButton searchButton = new JButton("Search");
        styleButton(searchButton, lightGreen, Color.WHITE);

        JButton refreshButton = new JButton("Refresh");
        styleButton(refreshButton, new Color(225, 233, 227), green);

        searchButton.addActionListener(e ->
                loadCustomers(searchField.getText().trim()));

        searchField.addActionListener(e ->
                loadCustomers(searchField.getText().trim()));

        refreshButton.addActionListener(e -> {
            searchField.setText("");
            loadCustomers("");
        });

        actions.add(searchField);
        actions.add(searchButton);
        actions.add(refreshButton);

        top.add(heading, BorderLayout.WEST);
        top.add(actions, BorderLayout.EAST);

        String[] columns = {
            "Form No.", "Customer Name", "Father's Name",
            "Email", "City", "State", "Card Number", "Account Type"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        customerTable = new JTable(model);
        customerTable.setRowHeight(35);
        customerTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
        customerTable.setSelectionBackground(new Color(218, 237, 222));
        customerTable.setSelectionForeground(green);
        customerTable.setShowVerticalLines(false);
        customerTable.setGridColor(new Color(230, 234, 230));
        customerTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        JTableHeader tableHeader = customerTable.getTableHeader();
        tableHeader.setPreferredSize(new Dimension(100, 42));
        tableHeader.setBackground(green);
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setFont(new Font("SansSerif", Font.BOLD, 13));
        tableHeader.setReorderingAllowed(false);

        int[] widths = {90, 160, 160, 210, 120, 120, 170, 150};
        for (int i = 0; i < widths.length; i++) {
            customerTable.getColumnModel()
                    .getColumn(i).setPreferredWidth(widths[i]);
        }

        JScrollPane scrollPane = new JScrollPane(customerTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(
                new Color(220, 226, 220)));
        scrollPane.getViewport().setBackground(Color.WHITE);

        JPanel tableCard = new JPanel(new BorderLayout());
        tableCard.setBackground(Color.WHITE);
        tableCard.add(scrollPane, BorderLayout.CENTER);

        main.add(top, BorderLayout.NORTH);
        main.add(tableCard, BorderLayout.CENTER);

        return main;
    }

    private void loadCustomers(String keyword) {
        model.setRowCount(0);

        String sql =
            "SELECT s.formno, s.name, s.fname, s.email, " +
            "s.city, s.state, l.cardnumber, st.accountType " +
            "FROM signup s " +
            "LEFT JOIN login l ON s.formno = l.formno " +
            "LEFT JOIN signupthree st ON s.formno = st.formno " +
            "WHERE COALESCE(s.name, '') LIKE ? " +
            "OR COALESCE(s.formno, '') LIKE ? " +
            "OR COALESCE(l.cardnumber, '') LIKE ? " +
            "ORDER BY s.formno DESC";

        try (Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bankmanagementsystem",
                    "root",
                    "ani@123");
             PreparedStatement ps = con.prepareStatement(sql)) {

            String search = "%" + keyword + "%";

            ps.setString(1, search);
            ps.setString(2, search);
            ps.setString(3, search);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getString("formno"),
                        rs.getString("name"),
                        rs.getString("fname"),
                        rs.getString("email"),
                        rs.getString("city"),
                        rs.getString("state"),
                        rs.getString("cardnumber"),
                        rs.getString("accountType")
                    });
                }
            }

            totalLabel.setText(
                    "Total customers displayed: " + model.getRowCount());

        } catch (SQLException e) {
            totalLabel.setText("Unable to load customers.");
            JOptionPane.showMessageDialog(
                    this,
                    "Could not load customer details.\n\n" +
                    "Check your database connection and table columns.\n\n" +
                    "Error: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void styleButton(JButton button, Color bg, Color fg) {
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(11, 15, 11, 15));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Use the default Swing look and feel.
            }

            new CustomerPage().setVisible(true);
        });
    }
}
