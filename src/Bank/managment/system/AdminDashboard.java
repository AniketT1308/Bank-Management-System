
package Bank.managment.system;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.BasicTabbedPaneUI;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AdminDashboard extends JFrame implements ActionListener {

    // ================= THEME =================

    private final Color SIDEBAR = new Color(7, 43, 37);
    private final Color SIDEBAR_LIGHT = new Color(20, 83, 65);
    private final Color PRIMARY = new Color(13, 104, 76);
    private final Color PRIMARY_LIGHT = new Color(225, 244, 235);
    private final Color GOLD = new Color(226, 183, 91);

    private final Color BACKGROUND = new Color(242, 247, 245);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = new Color(29, 47, 43);
    private final Color MUTED = new Color(111, 129, 122);

    private final Color BLUE = new Color(42, 120, 225);
    private final Color GREEN = new Color(29, 157, 99);
    private final Color ORANGE = new Color(237, 145, 35);
    private final Color RED = new Color(218, 65, 75);

    // ================= COMPONENTS =================

    private JLabel customersValue;
    private JLabel transactionsValue;
    private JLabel depositsValue;
    private JLabel withdrawalsValue;

    private JLabel pageTitle;
    private JLabel pageSubtitle;

    private JTable customerTable;
    private JTable transactionTable;

    private JTextField searchField;

    private JButton searchButton;
    private JButton refreshButton;
    private JButton blockButton;
    private JButton deleteButton;
    private JButton logoutButton;

    private JTabbedPane tabs;

    private String adminName;

    // ================= DATABASE =================

    private static final String DB_URL =
            "jdbc:mysql://localhost:3306/bankmanagementsystem";

    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "ani@123";

    // ================= CONSTRUCTOR =================

    public AdminDashboard(String adminName) {

        this.adminName =
                adminName == null || adminName.trim().isEmpty()
                        ? "Admin" : adminName.trim();

        setTitle("Bank Management System | Admin Dashboard");
        setSize(1500, 920);
        setMinimumSize(new Dimension(1080, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        try {
            UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
            );
        } catch (Exception ignored) {
        }

        getContentPane().setBackground(BACKGROUND);

        add(createSidebar(), BorderLayout.WEST);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND);

        mainPanel.add(createHeader(), BorderLayout.NORTH);

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(BACKGROUND);
        content.setBorder(new EmptyBorder(22, 26, 24, 26));

        JPanel welcome = createWelcomePanel();
        welcome.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(welcome);
        content.add(Box.createVerticalStrut(18));

        JPanel stats = createStatisticsPanel();
        stats.setAlignmentX(Component.LEFT_ALIGNMENT);
        stats.setMaximumSize(new Dimension(Integer.MAX_VALUE, 112));
        content.add(stats);
        content.add(Box.createVerticalStrut(18));

        JPanel analytics = createAnalyticsPanel();
        analytics.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(analytics);
        content.add(Box.createVerticalStrut(18));

        JPanel tables = createTablePanel();
        tables.setAlignmentX(Component.LEFT_ALIGNMENT);
        tables.setPreferredSize(new Dimension(1100, 430));
        tables.setMinimumSize(new Dimension(800, 430));
        tables.setMaximumSize(new Dimension(Integer.MAX_VALUE, 430));
        content.add(tables);

        JScrollPane pageScroll = new JScrollPane(content);
        pageScroll.setBorder(BorderFactory.createEmptyBorder());
        pageScroll.getVerticalScrollBar().setUnitIncrement(18);
        pageScroll.getViewport().setBackground(BACKGROUND);
        mainPanel.add(pageScroll, BorderLayout.CENTER);
        add(mainPanel, BorderLayout.CENTER);

        loadDashboard();
        loadCustomers("");
        loadTransactions("");

        setVisible(true);
    }

    // ================= SIDEBAR =================

    private JPanel createSidebar() {

        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setPreferredSize(new Dimension(238, 0));
        sidebar.setBackground(SIDEBAR);

        JPanel brand = new JPanel();
        brand.setOpaque(false);
        brand.setLayout(new BoxLayout(brand, BoxLayout.Y_AXIS));
        brand.setBorder(new EmptyBorder(30, 15, 28, 15));

        JLabel bank = new JLabel("◆  BANK");
        bank.setAlignmentX(Component.CENTER_ALIGNMENT);
        bank.setForeground(GOLD);
        bank.setFont(new Font("Segoe UI", Font.BOLD, 27));

        JLabel management = new JLabel("MANAGEMENT");
        management.setAlignmentX(Component.CENTER_ALIGNMENT);
        management.setForeground(WHITE);
        management.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JLabel system = new JLabel("ADMINISTRATION SYSTEM");
        system.setAlignmentX(Component.CENTER_ALIGNMENT);
        system.setForeground(GOLD);
        system.setFont(new Font("Segoe UI", Font.PLAIN, 10));

        brand.add(bank);
        brand.add(Box.createVerticalStrut(7));
        brand.add(management);
        brand.add(Box.createVerticalStrut(6));
        brand.add(system);

        sidebar.add(brand, BorderLayout.NORTH);

        JPanel menu = new JPanel();
        menu.setOpaque(false);
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBorder(new EmptyBorder(8, 12, 12, 12));

        menu.add(menuLabel("MAIN MENU"));
        menu.add(Box.createVerticalStrut(12));

        JButton dashboard = sidebarButton("▦    Dashboard", true);
        dashboard.addActionListener(e -> {
            updatePageHeading(
                    "Dashboard",
                    "Overview of your bank's activity"
            );
            refreshAll();
        });
        menu.add(dashboard);

        JButton customers = sidebarButton("♙    Customers", false);
        customers.addActionListener(e ->
                new CustomerPage().setVisible(true)
        );
        menu.add(customers);

        JButton transactionMenu =
                sidebarButton("⇄    Transactions", false);

        transactionMenu.addActionListener(e -> {
            updatePageHeading(
                    "Transactions",
                    "Review recent account transactions"
            );
            loadTransactions("");
            tabs.setSelectedIndex(1);
        });
        menu.add(transactionMenu);

        JButton deposits = sidebarButton("↑    Deposits", false);
        deposits.addActionListener(e -> {
            updatePageHeading(
                    "Deposits",
                    "Review customer deposits"
            );
            loadTransactions("deposit");
            tabs.setSelectedIndex(1);
        });
        menu.add(deposits);

        JButton withdrawals = sidebarButton("↓    Withdrawals", false);
        withdrawals.addActionListener(e -> {
            updatePageHeading(
                    "Withdrawals",
                    "Review customer withdrawals"
            );
            loadTransactions("withdrawal");
            tabs.setSelectedIndex(1);
        });
        menu.add(withdrawals);

        menu.add(Box.createVerticalStrut(25));
        menu.add(menuLabel("MANAGEMENT"));
        menu.add(Box.createVerticalStrut(12));

        JButton refreshData =
                sidebarButton("⟳    Refresh Data", false);

        refreshData.addActionListener(e -> refreshAll());
        menu.add(refreshData);

        sidebar.add(menu, BorderLayout.CENTER);

        JPanel profile = new JPanel();
        profile.setOpaque(false);
        profile.setLayout(new BoxLayout(profile, BoxLayout.Y_AXIS));
        profile.setBorder(new EmptyBorder(18, 16, 24, 16));

        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(48, 86, 72));

        JLabel profileName = new JLabel("●  " + this.adminName);
        profileName.setForeground(WHITE);
        profileName.setFont(new Font("Segoe UI", Font.BOLD, 14));
        profileName.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel profileRole = new JLabel("Administrator");
        profileRole.setForeground(new Color(176, 202, 190));
        profileRole.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        profileRole.setAlignmentX(Component.CENTER_ALIGNMENT);

        logoutButton = sidebarButton("⇥    Logout", false);
        logoutButton.setBackground(new Color(150, 48, 54));
        logoutButton.addActionListener(this);

        profile.add(separator);
        profile.add(Box.createVerticalStrut(18));
        profile.add(profileName);
        profile.add(Box.createVerticalStrut(5));
        profile.add(profileRole);
        profile.add(Box.createVerticalStrut(18));
        profile.add(logoutButton);

        sidebar.add(profile, BorderLayout.SOUTH);

        return sidebar;
    }

    private JLabel menuLabel(String text) {

        JLabel label = new JLabel("   " + text);
        label.setForeground(new Color(145, 183, 164));
        label.setFont(new Font("Segoe UI", Font.BOLD, 10));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    private JButton sidebarButton(String text, boolean selected) {

        JButton button = new JButton(text);

        button.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 46)
        );
        button.setPreferredSize(new Dimension(210, 46));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setHorizontalAlignment(SwingConstants.LEFT);

        Color normal = selected
                ? new Color(24, 137, 92) : SIDEBAR;

        button.setForeground(WHITE);
        button.setBackground(normal);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(10, 16, 10, 8));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (button != logoutButton) {
                    button.setBackground(
                            selected
                                    ? new Color(33, 157, 106)
                                    : SIDEBAR_LIGHT
                    );
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (button != logoutButton) {
                    button.setBackground(normal);
                }
            }
        });

        return button;
    }

    // ================= HEADER =================

    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setPaint(new GradientPaint(
                        0, 0, Color.WHITE,
                        getWidth(), getHeight(),
                        new Color(232, 244, 238)
                ));

                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };

        header.setOpaque(false);
        header.setPreferredSize(new Dimension(0, 86));
        header.setBorder(new MatteBorder(
                0, 0, 1, 0, new Color(218, 229, 222)
        ));

        JPanel left = new JPanel();
        left.setOpaque(false);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBorder(new EmptyBorder(15, 28, 10, 0));

        pageTitle = new JLabel("Dashboard");
        pageTitle.setForeground(SIDEBAR);
        pageTitle.setFont(new Font("Segoe UI", Font.BOLD, 25));

        pageSubtitle = new JLabel(
                "Overview of your bank's activity"
        );
        pageSubtitle.setForeground(MUTED);
        pageSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        left.add(pageTitle);
        left.add(Box.createVerticalStrut(3));
        left.add(pageSubtitle);

        JPanel right = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 20, 24)
        );
        right.setOpaque(false);

        JLabel slogan = new JLabel(
                "Secure Banking  |  Brighter Future"
        );
        slogan.setForeground(PRIMARY);
        slogan.setFont(new Font("Segoe UI", Font.ITALIC, 12));

        JLabel admin = new JLabel("●  " + adminName);
        admin.setForeground(SIDEBAR);
        admin.setFont(new Font("Segoe UI", Font.BOLD, 13));

        right.add(slogan);
        right.add(admin);

        header.add(left, BorderLayout.WEST);
        header.add(right, BorderLayout.EAST);

        return header;
    }

    private void updatePageHeading(String title, String subtitle) {
        pageTitle.setText(title);
        pageSubtitle.setText(subtitle);
    }

    // ================= WELCOME BANNER =================

    private JPanel createWelcomePanel() {

        JPanel banner = new JPanel(new BorderLayout(18, 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setPaint(new GradientPaint(
                        0, 0, new Color(8, 70, 54),
                        getWidth(), getHeight(),
                        new Color(12, 112, 79)
                ));

                g2.fillRoundRect(
                        0, 0, getWidth(), getHeight(), 22, 22
                );

                g2.setColor(new Color(255, 255, 255, 20));
                g2.fillOval(getWidth() - 230, -90, 260, 260);
                g2.fillOval(getWidth() - 130, 40, 130, 130);

                g2.setColor(GOLD);
                g2.setStroke(new BasicStroke(2f));
                g2.drawRoundRect(
                        1, 1, getWidth() - 3,
                        getHeight() - 3, 22, 22
                );

                g2.dispose();
            }
        };

        banner.setOpaque(false);
        banner.setPreferredSize(new Dimension(0, 130));
        banner.setBorder(new EmptyBorder(23, 27, 23, 25));

        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));

        JLabel welcome = new JLabel(
                "Welcome back, " + adminName + "!"
        );
        welcome.setForeground(WHITE);
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 25));

        JLabel description = new JLabel(
                "Here's what's happening with your bank today."
        );
        description.setForeground(new Color(221, 240, 230));
        description.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        text.add(welcome);
        text.add(Box.createVerticalStrut(8));
        text.add(description);

        JLabel badge = new JLabel("  ADMIN PANEL  ");
        badge.setOpaque(true);
        badge.setBackground(GOLD);
        badge.setForeground(SIDEBAR);
        badge.setFont(new Font("Segoe UI", Font.BOLD, 12));
        badge.setBorder(new EmptyBorder(11, 13, 11, 13));

        banner.add(text, BorderLayout.WEST);
        banner.add(badge, BorderLayout.EAST);

        return banner;
    }

    // ================= STATISTICS =================

    private JPanel createStatisticsPanel() {

        JPanel panel = new JPanel(
                new GridLayout(1, 4, 16, 0)
        );
        panel.setBackground(BACKGROUND);

        customersValue = new JLabel("0");
        transactionsValue = new JLabel("0");
        depositsValue = new JLabel("0");
        withdrawalsValue = new JLabel("0");

        panel.add(createStatCard(
                "TOTAL CUSTOMERS", "♙",
                customersValue, BLUE,
                new Color(237, 245, 255)
        ));

        panel.add(createStatCard(
                "TRANSACTIONS", "⇄",
                transactionsValue, PRIMARY,
                new Color(231, 249, 243)
        ));

        panel.add(createStatCard(
                "DEPOSIT COUNT", "↑",
                depositsValue, GREEN,
                new Color(237, 250, 239)
        ));

        panel.add(createStatCard(
                "WITHDRAWAL COUNT", "↓",
                withdrawalsValue, ORANGE,
                new Color(255, 246, 232)
        ));

        return panel;
    }

    private JPanel createStatCard(
            String title, String symbol,
            JLabel value, Color accent, Color tint) {

        JPanel card = new JPanel(new BorderLayout(14, 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(new Color(25, 60, 45, 18));
                g2.fillRoundRect(
                        2, 4, getWidth() - 4,
                        getHeight() - 4, 20, 20
                );

                g2.setColor(tint);
                g2.fillRoundRect(
                        0, 0, getWidth() - 3,
                        getHeight() - 6, 20, 20
                );

                g2.setColor(new Color(
                        accent.getRed(), accent.getGreen(),
                        accent.getBlue(), 85
                ));

                g2.drawRoundRect(
                        0, 0, getWidth() - 3,
                        getHeight() - 6, 20, 20
                );

                g2.dispose();
            }
        };

        card.setOpaque(false);
        card.setBorder(new EmptyBorder(18, 17, 22, 15));

        JLabel icon = new JLabel(symbol, SwingConstants.CENTER);
        icon.setOpaque(true);
        icon.setBackground(accent);
        icon.setForeground(WHITE);
        icon.setFont(new Font("Segoe UI Symbol", Font.BOLD, 27));
        icon.setPreferredSize(new Dimension(54, 54));

        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel(title);
        heading.setForeground(MUTED);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 10));

        value.setForeground(SIDEBAR);
        value.setFont(new Font("Segoe UI", Font.BOLD, 29));

        text.add(heading);
        text.add(Box.createVerticalStrut(7));
        text.add(value);

        card.add(icon, BorderLayout.WEST);
        card.add(text, BorderLayout.CENTER);

        return card;
    }

    // ================= ANALYTICS ROW =================

    private JPanel createAnalyticsPanel() {
        JPanel row = new JPanel(new GridLayout(1, 3, 16, 0));
        row.setBackground(BACKGROUND);
        row.setPreferredSize(new Dimension(1100, 245));
        row.setMinimumSize(new Dimension(800, 245));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 245));

        JPanel overview = analyticsCard("Transaction Overview", "Last 7 Days");
        overview.add(new TransactionChart(), BorderLayout.CENTER);
        row.add(overview);

        JPanel accountTypes = analyticsCard("Account Types", "Customer account distribution");
        accountTypes.add(new AccountTypeChart(), BorderLayout.CENTER);
        row.add(accountTypes);

        JPanel quick = analyticsCard("Quick Actions", "Common banking operations");
        JPanel actions = new JPanel(new GridLayout(4, 1, 0, 8));
        actions.setOpaque(false);
        actions.setBorder(new EmptyBorder(5, 4, 4, 4));
        actions.add(quickAction("＋  Add New Customer", () -> new CustomerPage().setVisible(true)));
        actions.add(quickAction("⇄  View Transactions", () -> {
            tabs.setSelectedIndex(1);
            updatePageHeading("Transactions", "Review recent account transactions");
        }));
        actions.add(quickAction("↑  View Deposits", () -> {
            loadTransactions("deposit");
            tabs.setSelectedIndex(1);
            updatePageHeading("Deposits", "Review customer deposits");
        }));
        actions.add(quickAction("↓  View Withdrawals", () -> {
            loadTransactions("withdrawal");
            tabs.setSelectedIndex(1);
            updatePageHeading("Withdrawals", "Review customer withdrawals");
        }));
        quick.add(actions, BorderLayout.CENTER);
        row.add(quick);

        return row;
    }

    private JPanel analyticsCard(String title, String subtitle) {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(WHITE);
        card.setBorder(new CompoundBorder(
                new LineBorder(new Color(224, 233, 245), 1, true),
                new EmptyBorder(13, 14, 12, 14)));
        JLabel heading = new JLabel(title);
        heading.setForeground(new Color(22, 40, 67));
        heading.setFont(new Font("Segoe UI", Font.BOLD, 16));
        JLabel sub = new JLabel(subtitle);
        sub.setForeground(MUTED);
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        JPanel labels = new JPanel();
        labels.setOpaque(false);
        labels.setLayout(new BoxLayout(labels, BoxLayout.Y_AXIS));
        labels.add(heading);
        labels.add(Box.createVerticalStrut(3));
        labels.add(sub);
        card.add(labels, BorderLayout.NORTH);
        return card;
    }

    private JButton quickAction(String text, Runnable action) {
        JButton button = new JButton(text);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(new Color(28, 55, 90));
        button.setBackground(new Color(239, 245, 254));
        button.setBorder(new CompoundBorder(
                new LineBorder(new Color(222, 233, 249), 1, true),
                new EmptyBorder(8, 10, 8, 8)));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addActionListener(e -> action.run());
        return button;
    }

    private class TransactionChart extends JPanel {
        TransactionChart() {
            setOpaque(false);
            setPreferredSize(new Dimension(280, 165));
        }
        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int left = 24, bottom = getHeight() - 25, top = 12;
            g2.setColor(new Color(231, 237, 246));
            for (int i = 0; i < 4; i++) {
                int y = top + i * (bottom - top) / 3;
                g2.drawLine(left, y, getWidth() - 8, y);
            }
            int[][] bars = {{24,14},{24,18},{28,19},{34,22},{32,25},{39,29},{36,27}};
            String[] days = {"18","19","20","21","22","23","24"};
            int slot = Math.max(25, (getWidth() - left - 10) / 7);
            for (int i = 0; i < 7; i++) {
                int x = left + i * slot + 3;
                int h1 = bars[i][0] * 2;
                int h2 = bars[i][1] * 2;
                g2.setColor(new Color(25, 153, 105));
                g2.fillRoundRect(x, bottom - h1, 9, h1, 4, 4);
                g2.setColor(new Color(245, 145, 35));
                g2.fillRoundRect(x + 11, bottom - h2, 9, h2, 4, 4);
                g2.setColor(MUTED);
                g2.setFont(new Font("Segoe UI", Font.PLAIN, 10));
                g2.drawString(days[i], x + 3, bottom + 16);
            }
            g2.dispose();
        }
    }

    private class AccountTypeChart extends JPanel {
        AccountTypeChart() {
            setOpaque(false);
            setPreferredSize(new Dimension(280, 165));
        }
        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int d = Math.min(132, getHeight() - 18);
            int x = 10, y = Math.max(5, (getHeight() - d) / 2);
            g2.setStroke(new BasicStroke(18f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_ROUND));
            Color[] colors = {new Color(48, 119, 235), new Color(25, 153, 105),
                    new Color(245, 145, 35), new Color(130, 83, 220)};
            int[] arcs = {220, 86, 36, 18};
            int start = 90;
            for (int i = 0; i < arcs.length; i++) {
                g2.setColor(colors[i]);
                g2.drawArc(x + 9, y + 9, d - 18, d - 18, start, -arcs[i]);
                start -= arcs[i];
            }
            int lx = x + d + 10;
            String[] labels = {"Savings", "Current", "Fixed deposit", "Other"};
            for (int i = 0; i < labels.length; i++) {
                int ly = y + 18 + i * 29;
                g2.setColor(colors[i]);
                g2.fillOval(lx, ly, 9, 9);
                g2.setColor(TEXT);
                g2.setFont(new Font("Segoe UI", Font.PLAIN, 11));
                g2.drawString(labels[i], lx + 15, ly + 9);
            }
            g2.dispose();
        }
    }

    // ================= TABLE PANEL =================

    private JPanel createTablePanel() {

        JPanel panel = new JPanel(new BorderLayout(0, 16));
        panel.setBackground(WHITE);

        panel.setBorder(new CompoundBorder(
                new LineBorder(
                        new Color(221, 232, 225), 1, true
                ),
                new EmptyBorder(18, 19, 19, 19)
        ));

        JPanel top = new JPanel(new BorderLayout(10, 12));
        top.setBackground(WHITE);

        JLabel heading = new JLabel(
                "Customer & Transaction Management"
        );
        heading.setForeground(SIDEBAR);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));

        JPanel searchPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 8, 0)
        );
        searchPanel.setBackground(WHITE);

        searchField = new JTextField();
        searchField.setPreferredSize(new Dimension(220, 39));
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        searchField.setToolTipText(
                "Search by customer name, form number or card number"
        );

        searchField.setBorder(new CompoundBorder(
                new LineBorder(
                        new Color(205, 220, 211), 1, true
                ),
                new EmptyBorder(7, 11, 7, 11)
        ));

        searchButton = modernButton("⌕  Search", PRIMARY);
        refreshButton = modernButton("⟳  Refresh", BLUE);

        searchButton.addActionListener(this);
        refreshButton.addActionListener(this);
        searchField.addActionListener(e -> searchCustomers());

        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(refreshButton);

        top.add(heading, BorderLayout.WEST);
        top.add(searchPanel, BorderLayout.EAST);

        panel.add(top, BorderLayout.NORTH);

        tabs = new JTabbedPane();

        // Apply custom green tabs with white text and gold selection.
        styleTabs(tabs);

        customerTable = new JTable();
        transactionTable = new JTable();

        styleTable(customerTable);
        styleTable(transactionTable);

        JScrollPane customerScroll =
                new JScrollPane(customerTable);

        JScrollPane transactionScroll =
                new JScrollPane(transactionTable);

        customerScroll.setBorder(BorderFactory.createEmptyBorder());
        transactionScroll.setBorder(BorderFactory.createEmptyBorder());

        customerScroll.getViewport().setBackground(WHITE);
        transactionScroll.getViewport().setBackground(WHITE);

        tabs.addTab("♙  Customers", customerScroll);
        tabs.addTab("⇄  Transactions", transactionScroll);

        panel.add(tabs, BorderLayout.CENTER);

        JPanel actions = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );
        actions.setBackground(WHITE);

        blockButton = modernButton("▣  Block / Activate", BLUE);
        deleteButton = modernButton("✕  Delete Customer", RED);

        blockButton.setPreferredSize(new Dimension(170, 41));
        deleteButton.setPreferredSize(new Dimension(170, 41));

        blockButton.addActionListener(this);
        deleteButton.addActionListener(this);

        actions.add(blockButton);
        actions.add(deleteButton);

        panel.add(actions, BorderLayout.SOUTH);

        return panel;
    }

    // ================= CUSTOM TAB DESIGN =================

    private void styleTabs(JTabbedPane tabPane) {

        tabPane.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabPane.setForeground(WHITE);
        tabPane.setBackground(SIDEBAR);
        tabPane.setOpaque(true);
        tabPane.setBorder(BorderFactory.createEmptyBorder());

        tabPane.setUI(new BasicTabbedPaneUI() {

            @Override
            protected void installDefaults() {
                super.installDefaults();

                tabAreaInsets = new Insets(5, 5, 0, 5);
                contentBorderInsets = new Insets(1, 0, 0, 0);
            }

            @Override
            protected void paintTabBackground(
                    Graphics g,
                    int tabPlacement,
                    int tabIndex,
                    int x, int y, int w, int h,
                    boolean selected) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                Color background = selected
                        ? PRIMARY
                        : new Color(20, 65, 55);

                g2.setColor(background);
                g2.fillRoundRect(
                        x, y, w, h + 4, 12, 12
                );

                if (selected) {
                    g2.setColor(GOLD);
                    g2.fillRoundRect(
                            x + 8, y + h - 4,
                            Math.max(0, w - 16), 4, 4, 4
                    );
                }

                g2.dispose();
            }

            @Override
            protected void paintTabBorder(
                    Graphics g,
                    int tabPlacement,
                    int tabIndex,
                    int x, int y, int w, int h,
                    boolean selected) {
                // Intentionally remove default tab borders.
            }

            @Override
            protected void paintText(
                    Graphics g,
                    int tabPlacement,
                    Font font,
                    FontMetrics metrics,
                    int tabIndex,
                    String title,
                    Rectangle textRect,
                    boolean selected) {

                g.setFont(new Font("Segoe UI", Font.BOLD, 13));
                g.setColor(WHITE);

                FontMetrics fm = g.getFontMetrics();
                int textY = textRect.y + fm.getAscent();

                g.drawString(title, textRect.x, textY);
            }

            @Override
            protected void paintContentBorder(
                    Graphics g, int tabPlacement, int selectedIndex) {

                int y = calculateTabAreaHeight(
                        tabPlacement, runCount, maxTabHeight
                );

                g.setColor(WHITE);
                g.fillRect(
                        0, y, tabPane.getWidth(),
                        Math.max(0, tabPane.getHeight() - y)
                );

                g.setColor(new Color(225, 235, 229));
                g.drawLine(
                        0, y, tabPane.getWidth(), y
                );
            }
        });

        tabPane.setForeground(WHITE);
    }

    // ================= CUSTOM BUTTONS =================

    private JButton modernButton(String text, Color color) {

        JButton button = new JButton(text) {

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                Color fill = color;

                if (getModel().isPressed()) {
                    fill = color.darker().darker();
                } else if (getModel().isRollover()) {
                    fill = color.brighter();
                }

                g2.setColor(fill);
                g2.fillRoundRect(
                        0, 0, getWidth(), getHeight(), 15, 15
                );

                g2.dispose();

                super.paintComponent(g);
            }
        };

        button.setForeground(WHITE);
        button.setBackground(color);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setPreferredSize(new Dimension(130, 39));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(8, 12, 8, 12));

        return button;
    }

    // ================= TABLE STYLING =================

    private void styleTable(JTable table) {

        table.setRowHeight(39);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setForeground(TEXT);
        table.setBackground(WHITE);
        table.setSelectionBackground(PRIMARY_LIGHT);
        table.setSelectionForeground(SIDEBAR);
        table.setGridColor(new Color(232, 239, 235));
        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(true);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setAutoCreateRowSorter(true);
        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();
        header.setPreferredSize(new Dimension(0, 42));
        header.setBackground(SIDEBAR);
        header.setForeground(WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setReorderingAllowed(false);

        table.setDefaultRenderer(
                Object.class,
                new DefaultTableCellRenderer() {

                    @Override
                    public Component getTableCellRendererComponent(
                            JTable tbl, Object value,
                            boolean selected, boolean focused,
                            int row, int column) {

                        Component component =
                                super.getTableCellRendererComponent(
                                        tbl, value, selected,
                                        focused, row, column
                                );

                        if (selected) {
                            component.setBackground(PRIMARY_LIGHT);
                            component.setForeground(SIDEBAR);
                        } else {
                            component.setBackground(
                                    row % 2 == 0
                                            ? WHITE
                                            : new Color(244, 249, 246)
                            );
                            component.setForeground(TEXT);
                        }

                        setBorder(
                                new EmptyBorder(0, 9, 0, 9)
                        );

                        return component;
                    }
                }
        );
    }

    // ================= DATABASE CONNECTION =================

    private Connection getConnection() throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        return DriverManager.getConnection(
                DB_URL, DB_USER, DB_PASSWORD
        );
    }

    // ================= DASHBOARD STATISTICS =================

    private void loadDashboard() {

        try (Connection c = getConnection()) {

            customersValue.setText(
                    oneValue(c, "SELECT COUNT(*) FROM login")
            );

            transactionsValue.setText(
                    oneValue(c, "SELECT COUNT(*) FROM bank")
            );

            depositsValue.setText(
                    oneValue(
                            c,
                            "SELECT COUNT(*) FROM bank " +
                            "WHERE LOWER(TRIM(type)) = 'deposit'"
                    )
            );

            withdrawalsValue.setText(
                    oneValue(
                            c,
                            "SELECT COUNT(*) FROM bank " +
                            "WHERE LOWER(TRIM(type)) " +
                            "IN ('withdrawal', 'withdraw')"
                    )
            );

        } catch (Exception e) {
            showError(e);
        }
    }

    private String oneValue(Connection c, String sql)
            throws Exception {

        try (Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            return rs.next() ? rs.getString(1) : "0";
        }
    }

    // ================= LOAD CUSTOMERS =================

    private void loadCustomers(String search) {

        DefaultTableModel model = new DefaultTableModel(
                new String[]{
                        "Form No", "Name", "Father", "Email",
                        "City", "State", "Card Number",
                        "Account Type", "Status"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        String sql =
                "SELECT s.formno, s.name, s.fname, s.email, " +
                "s.city, s.state, l.cardnumber, " +
                "st.accountType, " +
                "COALESCE(l.status, 'Active') AS accountStatus " +
                "FROM signup s " +
                "LEFT JOIN login l ON s.formno = l.formno " +
                "LEFT JOIN signupthree st ON s.formno = st.formno " +
                "WHERE COALESCE(s.name, '') LIKE ? " +
                "OR COALESCE(s.formno, '') LIKE ? " +
                "OR COALESCE(l.cardnumber, '') LIKE ? " +
                "ORDER BY s.formno DESC";

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            String query = "%" + search + "%";

            ps.setString(1, query);
            ps.setString(2, query);
            ps.setString(3, query);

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
                            rs.getString("accountType"),
                            rs.getString("accountStatus")
                    });
                }
            }

            customerTable.setModel(model);
            styleTable(customerTable);

        } catch (Exception e) {
            showError(e);
        }
    }

    // ================= LOAD TRANSACTIONS =================

    private void loadTransactions(String filter) {

        DefaultTableModel model = new DefaultTableModel(
                new String[]{"PIN", "Date", "Type", "Amount"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        String sql = "SELECT pin, date, type, amount FROM bank ";

        if ("deposit".equalsIgnoreCase(filter)) {
            sql += "WHERE LOWER(TRIM(type)) = 'deposit' ";
        } else if ("withdrawal".equalsIgnoreCase(filter)) {
            sql += "WHERE LOWER(TRIM(type)) " +
                    "IN ('withdrawal', 'withdraw') ";
        }

        sql += "ORDER BY date DESC";

        try (Connection c = getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getString("pin"),
                        rs.getString("date"),
                        rs.getString("type"),
                        rs.getString("amount")
                });
            }

            transactionTable.setModel(model);
            styleTable(transactionTable);

        } catch (Exception e) {
            showError(e);
        }
    }

    // ================= SEARCH =================

    private void searchCustomers() {

        if (tabs.getSelectedIndex() == 1) {
            loadTransactions("");
        } else {
            loadCustomers(searchField.getText().trim());
            tabs.setSelectedIndex(0);
        }
    }

    // ================= REFRESH =================

    private void refreshAll() {

        searchField.setText("");

        updatePageHeading(
                "Dashboard",
                "Overview of your bank's activity"
        );

        loadDashboard();
        loadCustomers("");
        loadTransactions("");

        tabs.setSelectedIndex(0);
    }

    // ================= BLOCK / ACTIVATE =================

    private void changeStatus() {

        if (tabs.getSelectedIndex() != 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Select the Customers tab first."
            );
            return;
        }

        int selected = customerTable.getSelectedRow();

        if (selected < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a customer first.",
                    "Select Customer",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int row = customerTable.convertRowIndexToModel(selected);

        Object cardValue =
                customerTable.getModel().getValueAt(row, 6);

        Object statusValue =
                customerTable.getModel().getValueAt(row, 8);

        if (cardValue == null ||
                cardValue.toString().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "This customer has no linked login record."
            );
            return;
        }

        String card = cardValue.toString();

        String current = statusValue == null
                ? "Active" : statusValue.toString();

        String next = current.equalsIgnoreCase("Blocked")
                ? "Active" : "Blocked";

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Change this customer's status to " + next + "?",
                "Confirm Status Change",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String sql =
                "UPDATE login SET status = ? WHERE cardnumber = ?";

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, next);
            ps.setString(2, card);

            int updated = ps.executeUpdate();

            if (updated == 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "No matching account was updated."
                );
                return;
            }

            loadCustomers(searchField.getText().trim());

            JOptionPane.showMessageDialog(
                    this,
                    "Account status changed to " + next + ".",
                    "Status Updated",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception e) {
            showError(e);
        }
    }

    // ================= DELETE CUSTOMER =================

    private void deleteCustomer() {

        if (tabs.getSelectedIndex() != 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Select the Customers tab first."
            );
            return;
        }

        int selected = customerTable.getSelectedRow();

        if (selected < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a customer first."
            );
            return;
        }

        int row = customerTable.convertRowIndexToModel(selected);

        String formno = String.valueOf(
                customerTable.getModel().getValueAt(row, 0)
        );

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Permanently delete customer " + formno +
                " and related records?\nThis cannot be undone.",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try (Connection c = getConnection()) {

            c.setAutoCommit(false);

            try {
                String deleteTransactions =
                        "DELETE b FROM bank b " +
                        "JOIN login l ON b.pin = l.pin " +
                        "WHERE l.formno = ?";

                try (PreparedStatement ps =
                             c.prepareStatement(deleteTransactions)) {
                    ps.setString(1, formno);
                    ps.executeUpdate();
                }

                String[] tables = {
                        "signupthree",
                        "signuptwo",
                        "login",
                        "signup"
                };

                for (String table : tables) {

                    String sql =
                            "DELETE FROM " + table +
                            " WHERE formno = ?";

                    try (PreparedStatement ps =
                                 c.prepareStatement(sql)) {
                        ps.setString(1, formno);
                        ps.executeUpdate();
                    }
                }

                c.commit();

                loadCustomers(searchField.getText().trim());
                loadTransactions("");
                loadDashboard();

                JOptionPane.showMessageDialog(
                        this,
                        "Customer deleted successfully.",
                        "Deleted",
                        JOptionPane.INFORMATION_MESSAGE
                );

            } catch (Exception ex) {
                c.rollback();
                throw ex;
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    // ================= ERROR HANDLER =================

    private void showError(Exception e) {

        e.printStackTrace();

        JOptionPane.showMessageDialog(
                this,
                "Database Error:\n" + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
        );
    }

    // ================= ACTION LISTENER =================

    @Override
    public void actionPerformed(ActionEvent e) {

        Object source = e.getSource();

        if (source == searchButton) {
            searchCustomers();

        } else if (source == refreshButton) {
            refreshAll();

        } else if (source == blockButton) {
            changeStatus();

        } else if (source == deleteButton) {
            deleteCustomer();

        } else if (source == logoutButton) {

            int result = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Confirm Logout",
                    JOptionPane.YES_NO_OPTION
            );

            if (result == JOptionPane.YES_OPTION) {
                dispose();
                new AdminLogin();
            }
        }
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                () -> new AdminDashboard("Admin")
        );
    }
}
