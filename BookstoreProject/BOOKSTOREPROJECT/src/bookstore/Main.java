package bookstore;

import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    private CardLayout layout;
    private JPanel container;

    public Main() {
        setTitle("Bookstore");
        setSize(900, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ---------- Top Bar (persistent) ----------
        JPanel topBar = new JPanel(new BorderLayout());
        JLabel logo = new JLabel("📚 Bookstore");
        logo.setFont(new Font("SansSerif", Font.BOLD, 22));
        logo.setForeground(Color.WHITE);
        logo.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton cartBtn = new JButton("🛒 Cart");
        cartBtn.setFocusPainted(false);
        cartBtn.setBackground(new Color(30, 60, 114));
        cartBtn.setForeground(Color.WHITE);

        topBar.add(logo, BorderLayout.WEST);
        topBar.add(cartBtn, BorderLayout.EAST);
        topBar.setBackground(new Color(30, 60, 114));

        // ---------- Container for pages ----------
        layout = new CardLayout();
        container = new JPanel(layout);

        // Panels
        JPanel homePanel = createHomePanel();
        JPanel detailsPanel = createDetailsPanel();
        JPanel cartPanel = createCartPanel();
        JPanel checkoutPanel = createCheckoutPanel();
        JPanel aboutPanel = createPanel("About Page");

        container.add(homePanel, "Home");
        container.add(detailsPanel, "Details");
        container.add(cartPanel, "Cart");
        container.add(checkoutPanel, "Checkout");
        container.add(aboutPanel, "About");

        // ---------- Persistent Top Bar Setup ----------
        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.add(topBar, BorderLayout.NORTH);
        mainContainer.add(container, BorderLayout.CENTER);
        add(mainContainer);

        // ---------- Navigation ----------
        logo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                layout.show(container, "Home");
            }
        });

        cartBtn.addActionListener(e -> layout.show(container, "Cart"));

        setVisible(true);
    }

    // ---------- Generic Panel ----------
    private JPanel createPanel(String name) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel(name, SwingConstants.CENTER), BorderLayout.CENTER);
        return panel;
    }

    // ---------- Home Panel ----------
   private JPanel createHomePanel() {
    JPanel home = new JPanel(new BorderLayout(15, 15));
    home.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    home.setBackground(new Color(245, 246, 250));

    // ---------- SEARCH BAR ----------
    JPanel searchPanel = new JPanel(new BorderLayout(5, 5));
    JTextField searchField = new JTextField("Search by title or author...");
    searchField.setFont(new Font("SansSerif", Font.PLAIN, 14));
    JButton searchButton = new JButton("🔍");
    searchPanel.add(searchField, BorderLayout.CENTER);
    searchPanel.add(searchButton, BorderLayout.EAST);
    searchPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

    // ---------- CATEGORY BAR ----------
    JPanel categoryPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
    String[] categories = {
        "All", "Fiction", "Science", "Education", "Children",
        "Manga", "Art", "History", "Religion", "Philosophy", "Comics", "Romance"
    };
    for (String c : categories) {
        JButton catBtn = new JButton(c);
        catBtn.setFocusPainted(false);
        catBtn.setBackground(new Color(230, 230, 250));
        catBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        categoryPanel.add(catBtn);
    }
    JScrollPane categoryScroll = new JScrollPane(categoryPanel,
            JScrollPane.VERTICAL_SCROLLBAR_NEVER,
            JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
    categoryScroll.setBorder(null);
    categoryScroll.getHorizontalScrollBar().setUnitIncrement(15);

    // ---------- BOOK AREA ----------
    JPanel bookArea = new JPanel(new GridLayout(0, 4, 15, 15)); // 4 columns, smaller squares
    bookArea.setBackground(new Color(245, 246, 250));

    for (int i = 1; i <= 20; i++) { // 20 books
        JPanel bookPanel = new JPanel(new BorderLayout());
        bookPanel.setBackground(new Color(200, 220, 255));
        bookPanel.setBorder(BorderFactory.createLineBorder(new Color(30, 60, 114), 2));
        bookPanel.setPreferredSize(new Dimension(120, 120));

        JLabel bookLabel = new JLabel("Book " + i, SwingConstants.CENTER);
        bookLabel.setFont(new Font("SansSerif", Font.BOLD, 14));

        JButton detailsBtn = new JButton("Details");
        detailsBtn.setBackground(new Color(30, 60, 114));
        detailsBtn.setForeground(Color.WHITE);
        detailsBtn.setFocusPainted(false);
        int bookNumber = i;
        detailsBtn.addActionListener(e -> showBookDetails("Book " + bookNumber));

        bookPanel.add(bookLabel, BorderLayout.CENTER);
        bookPanel.add(detailsBtn, BorderLayout.SOUTH);
        bookArea.add(bookPanel);
    }

    // ---------- Make books scrollable ----------
    JScrollPane bookScroll = new JScrollPane(bookArea,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
    bookScroll.setBorder(null);
    bookScroll.getVerticalScrollBar().setUnitIncrement(15);

    // ---------- Combine category and books in one panel ----------
    JPanel topAndBooks = new JPanel(new BorderLayout(10, 10));
    topAndBooks.add(categoryScroll, BorderLayout.NORTH);
    topAndBooks.add(bookScroll, BorderLayout.CENTER);

    // ---------- Main center panel ----------
    JPanel center = new JPanel(new BorderLayout(10, 10));
    center.add(searchPanel, BorderLayout.NORTH);
    center.add(topAndBooks, BorderLayout.CENTER);

    home.add(center, BorderLayout.CENTER);

    return home;
}


    // ---------- Book Details Panel ----------
    private JPanel createDetailsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(100, 149, 237)); // cornflower blue

        JLabel label = new JLabel("", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 22));
        label.setForeground(Color.WHITE);

        JButton backBtn = new JButton("Back to Bookstore");
        backBtn.setBackground(new Color(30, 60, 114));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.addActionListener(e -> layout.show(container, "Home"));

        panel.add(label, BorderLayout.CENTER);
        panel.add(backBtn, BorderLayout.SOUTH);

        panel.putClientProperty("label", label); // store label for updating
        return panel;
    }

    // ---------- Cart Panel ----------
    private JPanel createCartPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(65, 105, 225)); // royal blue

        JLabel label = new JLabel("Your Cart", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 22));
        label.setForeground(Color.WHITE);

        JButton backBtn = new JButton("Continue shopping");
        backBtn.setBackground(new Color(30, 60, 114));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.addActionListener(e -> layout.show(container, "Home"));

        JButton confirmBtn = new JButton("Process to checkout");
        confirmBtn.setBackground(new Color(30, 60, 114));
        confirmBtn.setForeground(Color.WHITE);
        confirmBtn.setFocusPainted(false);
        confirmBtn.addActionListener(e -> layout.show(container, "Checkout")); // go to Checkout panel

        JPanel bottom = new JPanel();
        bottom.add(backBtn);
        bottom.add(confirmBtn);
        bottom.setBackground(new Color(65, 105, 225));

        panel.add(label, BorderLayout.CENTER);
        panel.add(bottom, BorderLayout.SOUTH);
        return panel;
    }

    // ---------- Checkout Panel ----------
    private JPanel createCheckoutPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(123, 104, 238)); // medium slate blue

        JLabel label = new JLabel("Checkout Page", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        label.setForeground(Color.WHITE);

        JButton backBtn = new JButton("Back to Cart");
        backBtn.setBackground(new Color(30, 60, 114));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.addActionListener(e -> layout.show(container, "Cart"));

        panel.add(label, BorderLayout.CENTER);
        panel.add(backBtn, BorderLayout.SOUTH);

        return panel;
    }

    // ---------- Show Book Details ----------
    private void showBookDetails(String bookTitle) {
        JPanel detailsPanel = (JPanel) container.getComponent(1); // Details panel
        JLabel label = (JLabel) detailsPanel.getClientProperty("label");
        label.setText("Details for " + bookTitle);
        layout.show(container, "Details");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
}



