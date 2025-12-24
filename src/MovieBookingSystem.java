import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.print.PrinterException;
import java.util.ArrayList;

public class MovieBookingSystem extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainContentPanel;
    private JTextArea ticketArea;

    // Refreshable components
    private JTable moviesTable;
    private DefaultTableModel moviesTableModel;
    private JComboBox<Movie> bookingMovieBox;
    private JTable adminTable;
    private DefaultTableModel adminTableModel;

    // Navbar Buttons
    private java.util.List<JButton> navButtons = new ArrayList<>();

    public MovieBookingSystem() {
        setTitle("CineBook Pro - Dashboard");
        setSize(1200, 800);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Custom Gradient Content Pane
        JPanel contentPane = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth();
                int h = getHeight();
                // Deep Space Gradient
                GradientPaint gp = new GradientPaint(0, 0, new Color(15, 23, 42), w, h, new Color(51, 65, 85));
                g2.setPaint(gp);
                g2.fillRect(0, 0, w, h);

                // Ambient Orbs
                g2.setPaint(new RadialGradientPaint(w / 2, h / 2, w / 2, new float[] { 0f, 1f },
                        new Color[] { new Color(79, 70, 229, 60), new Color(0, 0, 0, 0) }));
                g2.fillOval(0, 0, w, h);
            }
        };
        contentPane.setLayout(new BorderLayout());
        setContentPane(contentPane);

        // 1. Floating Glass Navbar
        JPanel navbar = createFloatingNavbar();
        add(navbar, BorderLayout.NORTH);

        // 2. Main Content Area
        cardLayout = new CardLayout();
        mainContentPanel = new JPanel(cardLayout);
        mainContentPanel.setOpaque(false);

        mainContentPanel.add(createHomePanel(), "Home");
        mainContentPanel.add(createViewMoviesPanel(), "Movies");
        mainContentPanel.add(createBookingPanel(), "Book");
        mainContentPanel.add(createPrintPanel(), "Print");
        mainContentPanel.add(createAdminLoginPanel(), "AdminLogin");
        mainContentPanel.add(createManagerPanel(), "Manager");

        add(mainContentPanel, BorderLayout.CENTER);
    }

    // --- NAVBAR ---

    private JPanel createFloatingNavbar() {
        JPanel container = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 20));
        container.setOpaque(false);

        JPanel navbar = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Glass Pill
                g2.setColor(new Color(255, 255, 255, 30));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 50, 50);

                // Border
                g2.setColor(new Color(255, 255, 255, 100));
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 50, 50);
            }
        };
        navbar.setOpaque(false);
        navbar.setPreferredSize(new Dimension(900, 70));

        // Logo
        JLabel logo = new JLabel("CINEBOOK");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        logo.setForeground(Color.WHITE);
        logo.setBorder(new EmptyBorder(0, 20, 0, 20));
        navbar.add(logo);

        // Nav Items
        addNavButton(navbar, "Dashboard", "Home");
        addNavButton(navbar, "Movies", "Movies");
        addNavButton(navbar, "Book Ticket", "Book");
        addNavButton(navbar, "Receipt", "Print");
        addNavButton(navbar, "Admin", "AdminLogin");

        JButton exitBtn = new JButton("Exit");
        styleNavButton(exitBtn, null);
        exitBtn.setForeground(new Color(255, 100, 100));
        exitBtn.addActionListener(e -> {
            DataManager.closeDatabase();
            System.exit(0);
        });
        navbar.add(exitBtn);

        container.add(navbar);
        return container;
    }

    private void addNavButton(JPanel parent, String text, String cardName) {
        JButton btn = new JButton(text);
        styleNavButton(btn, cardName);
        parent.add(btn);
        navButtons.add(btn);
    }

    private void styleNavButton(JButton btn, String cardName) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setForeground(new Color(255, 255, 255, 200));
        btn.setContentAreaFilled(false);
        btn.setBorder(new EmptyBorder(8, 15, 8, 15));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setForeground(Color.WHITE);
            }

            public void mouseExited(MouseEvent e) {
                if (!btn.getText().equals("Exit"))
                    btn.setForeground(new Color(255, 255, 255, 200));
            }
        });

        if (cardName != null) {
            btn.addActionListener(e -> {
                cardLayout.show(mainContentPanel, cardName);
            });
        }
    }

    // --- PANELS ---

    private JPanel createHomePanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);

        JPanel card = createGlassPanel();
        card.setLayout(new GridLayout(3, 1, 10, 10));
        card.setPreferredSize(new Dimension(600, 300));
        card.setBorder(new EmptyBorder(40, 40, 40, 40));

        JLabel welcome = new JLabel("Welcome to CineBook Pro", SwingConstants.CENTER);
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 36));
        welcome.setForeground(Color.WHITE);

        JLabel sub = new JLabel("Experience the Future of Cinema Booking", SwingConstants.CENTER);
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        sub.setForeground(new Color(226, 232, 240));

        NeonButton bookBtn = new NeonButton("START BOOKING");
        bookBtn.setPreferredSize(new Dimension(200, 50));
        bookBtn.addActionListener(e -> cardLayout.show(mainContentPanel, "Book"));

        JPanel btnWrap = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnWrap.setOpaque(false);
        btnWrap.add(bookBtn);

        card.add(welcome);
        card.add(sub);
        card.add(btnWrap);

        panel.add(card);
        return panel;
    }

    private JPanel createViewMoviesPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(20, 40, 40, 40));

        JLabel header = new JLabel("NOW SHOWING");
        header.setFont(new Font("Segoe UI", Font.BOLD, 28));
        header.setForeground(Color.WHITE);
        header.setBorder(new EmptyBorder(0, 0, 20, 0));
        panel.add(header, BorderLayout.NORTH);

        String[] columns = { "Title", "Genre", "Showtime", "Price (PKR)" };
        moviesTableModel = new DefaultTableModel(columns, 0);
        refreshMoviesTable();

        moviesTable = new JTable(moviesTableModel);
        moviesTable.setRowHeight(45);
        moviesTable.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        moviesTable.setOpaque(false);
        moviesTable.setBackground(new Color(0, 0, 0, 0));
        ((DefaultTableCellRenderer) moviesTable.getDefaultRenderer(Object.class)).setOpaque(false);
        moviesTable.setForeground(Color.WHITE);
        moviesTable.setShowGrid(false);

        JTableHeader th = moviesTable.getTableHeader();
        th.setFont(new Font("Segoe UI", Font.BOLD, 16));
        th.setBackground(new Color(0, 0, 0, 0));
        th.setForeground(new Color(236, 72, 153));
        ((DefaultTableCellRenderer) th.getDefaultRenderer()).setOpaque(false);

        JScrollPane scroll = new JScrollPane(moviesTable);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        JPanel glassWrap = createGlassPanel();
        glassWrap.setLayout(new BorderLayout());
        glassWrap.add(scroll, BorderLayout.CENTER);

        panel.add(glassWrap, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createBookingPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);

        JPanel card = createGlassPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(500, 550));
        card.setBorder(new EmptyBorder(40, 40, 40, 40));

        JLabel header = new JLabel("BOOK YOUR TICKET");
        header.setFont(new Font("Segoe UI", Font.BOLD, 24));
        header.setForeground(Color.WHITE);
        header.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(header);
        card.add(Box.createVerticalStrut(30));

        card.add(createLabel("Customer Name"));
        ModernTextField nameField = new ModernTextField("Enter Name");
        nameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        card.add(nameField);
        card.add(Box.createVerticalStrut(20));

        card.add(createLabel("Select Movie"));
        bookingMovieBox = new JComboBox<>(DataManager.movies.toArray(new Movie[0]));
        bookingMovieBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        card.add(bookingMovieBox);
        card.add(Box.createVerticalStrut(20));

        card.add(createLabel("Number of Seats"));
        ModernTextField seatField = new ModernTextField("1");
        seatField.setHorizontalAlignment(SwingConstants.LEFT); // Ensure left alignment
        seatField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        card.add(seatField);

        JLabel seatHint = new JLabel("Select number from 1 to 50", SwingConstants.CENTER);
        seatHint.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        seatHint.setForeground(new Color(200, 200, 200));
        seatHint.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(seatHint);

        card.add(Box.createVerticalStrut(40));

        NeonButton bookBtn = new NeonButton("CONFIRM BOOKING");
        bookBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        bookBtn.addActionListener(e -> {
            String name = nameField.getText();
            Movie selectedMovie = (Movie) bookingMovieBox.getSelectedItem();
            String seatsStr = seatField.getText();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter your name!");
                return;
            }

            int seats = 0;
            try {
                seats = Integer.parseInt(seatsStr);
                if (seats <= 0 || seats > 50) {
                    JOptionPane.showMessageDialog(this, "Please enter a valid number of seats (1-50).");
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number for seats.");
                return;
            }

            Ticket ticket = new Ticket(name, selectedMovie, seats);
            DataManager.addTicket(ticket);

            ticketArea.setText(ticket.getFormattedReceipt());

            JOptionPane.showMessageDialog(this, "Booking Successful!");
            nameField.setText("");
            seatField.setText("1");
            cardLayout.show(mainContentPanel, "Print");
        });

        card.add(bookBtn);
        panel.add(card);
        return panel;
    }

    private JPanel createPrintPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(20, 40, 40, 40));

        JLabel header = new JLabel("TICKET RECEIPT");
        header.setFont(new Font("Segoe UI", Font.BOLD, 24));
        header.setForeground(Color.WHITE);
        header.setBorder(new EmptyBorder(0, 0, 20, 0));
        panel.add(header, BorderLayout.NORTH);

        ticketArea = new JTextArea();
        ticketArea.setFont(new Font("Monospaced", Font.BOLD, 14));
        ticketArea.setEditable(false);
        ticketArea.setOpaque(false);
        ticketArea.setForeground(Color.WHITE);
        ticketArea.setText("\n  No ticket generated yet.\n  Please go to 'Book Ticket' tab.");
        ticketArea.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel glassWrap = createGlassPanel();
        glassWrap.setLayout(new BorderLayout());
        glassWrap.add(ticketArea, BorderLayout.CENTER);

        panel.add(glassWrap, BorderLayout.CENTER);

        NeonButton printBtn = new NeonButton("PRINT TO PRINTER");
        printBtn.setPreferredSize(new Dimension(200, 50));
        printBtn.addActionListener(e -> {
            try {
                boolean complete = ticketArea.print();
                if (complete)
                    JOptionPane.showMessageDialog(this, "Printing Complete");
            } catch (PrinterException ex) {
                JOptionPane.showMessageDialog(this, "Printing Failed: " + ex.getMessage());
            }
        });

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnPanel.setOpaque(false);
        btnPanel.add(printBtn);
        panel.add(btnPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createAdminLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);

        JPanel card = createGlassPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(400, 350));
        card.setBorder(new EmptyBorder(40, 40, 40, 40));

        JLabel header = new JLabel("ADMIN ACCESS");
        header.setFont(new Font("Segoe UI", Font.BOLD, 24));
        header.setForeground(Color.WHITE);
        header.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(header);
        card.add(Box.createVerticalStrut(40));

        card.add(createLabel("Password"));
        ModernPasswordField passField = new ModernPasswordField();
        passField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        card.add(passField);
        card.add(Box.createVerticalStrut(40));

        NeonButton loginBtn = new NeonButton("SECURE LOGIN");
        loginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginBtn.addActionListener(e -> {
            String pass = new String(passField.getPassword());
            if (pass.equals("admin123")) {
                passField.setText("");
                refreshAdminTable();
                cardLayout.show(mainContentPanel, "Manager");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Password!", "Access Denied", JOptionPane.ERROR_MESSAGE);
            }
        });

        card.add(loginBtn);
        panel.add(card);
        return panel;
    }

    private JPanel createManagerPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(20, 40, 40, 40));

        JLabel header = new JLabel("MANAGER DASHBOARD");
        header.setFont(new Font("Segoe UI", Font.BOLD, 28));
        header.setForeground(Color.WHITE);
        header.setBorder(new EmptyBorder(0, 0, 20, 0));
        panel.add(header, BorderLayout.NORTH);

        String[] columns = { "Title", "Genre", "Showtime", "Price (PKR)" };
        adminTableModel = new DefaultTableModel(columns, 0);

        adminTable = new JTable(adminTableModel);
        adminTable.setRowHeight(30);
        adminTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        adminTable.setOpaque(false);
        adminTable.setBackground(new Color(0, 0, 0, 0));
        ((DefaultTableCellRenderer) adminTable.getDefaultRenderer(Object.class)).setOpaque(false);
        adminTable.setForeground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(adminTable);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        JPanel glassWrap = createGlassPanel();
        glassWrap.setLayout(new BorderLayout());
        glassWrap.add(scroll, BorderLayout.CENTER);

        panel.add(glassWrap, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        btnPanel.setOpaque(false);

        NeonButton addBtn = new NeonButton("ADD MOVIE");
        NeonButton updateBtn = new NeonButton("UPDATE SELECTED");
        NeonButton deleteBtn = new NeonButton("DELETE SELECTED");

        addBtn.setPreferredSize(new Dimension(180, 45));
        updateBtn.setPreferredSize(new Dimension(180, 45));
        deleteBtn.setPreferredSize(new Dimension(180, 45));

        addBtn.addActionListener(e -> showMovieDialog(null));

        updateBtn.addActionListener(e -> {
            int row = adminTable.getSelectedRow();
            if (row != -1) {
                showMovieDialog(DataManager.movies.get(row));
            } else {
                JOptionPane.showMessageDialog(this, "Please select a movie to update.");
            }
        });

        deleteBtn.addActionListener(e -> {
            int row = adminTable.getSelectedRow();
            if (row != -1) {
                DataManager.deleteMovie(row);
                refreshAllData();
                JOptionPane.showMessageDialog(this, "Movie Deleted!");
            } else {
                JOptionPane.showMessageDialog(this, "Please select a movie to delete.");
            }
        });

        btnPanel.add(addBtn);
        btnPanel.add(updateBtn);
        btnPanel.add(deleteBtn);

        panel.add(btnPanel, BorderLayout.SOUTH);
        return panel;
    }

    // --- LOGIC HELPERS ---

    private void showMovieDialog(Movie movieToEdit) {
        JDialog d = new JDialog(this, movieToEdit == null ? "Add Movie" : "Update Movie", true);
        d.setUndecorated(true); // Remove default OS frame
        d.setSize(450, 500);
        d.setLocationRelativeTo(this);

        // Custom Content Pane with Gradient
        JPanel content = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gp = new GradientPaint(0, 0, new Color(30, 41, 59), 0, getHeight(),
                        new Color(15, 23, 42));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());

                g2.setColor(new Color(255, 255, 255, 50));
                g2.drawRect(0, 0, getWidth() - 1, getHeight() - 1);
            }
        };
        d.setContentPane(content);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 20, 5, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;

        // Header
        JLabel header = new JLabel(movieToEdit == null ? "ADD NEW MOVIE" : "EDIT MOVIE");
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setForeground(Color.WHITE);
        header.setHorizontalAlignment(SwingConstants.CENTER);
        header.setBorder(new EmptyBorder(0, 0, 20, 0));
        d.add(header, gbc);

        gbc.gridy++;

        // Fields
        ModernTextField titleF = new ModernTextField("");
        titleF.setText(movieToEdit != null ? movieToEdit.getTitle() : "");
        ModernTextField genreF = new ModernTextField("");
        genreF.setText(movieToEdit != null ? movieToEdit.getGenre() : "");
        ModernTextField timeF = new ModernTextField("");
        timeF.setText(movieToEdit != null ? movieToEdit.getTime() : "");
        ModernTextField priceF = new ModernTextField("");
        priceF.setText(movieToEdit != null ? String.valueOf(movieToEdit.getPrice()) : "");

        addDialogField(d, "MOVIE TITLE", titleF, gbc);
        addDialogField(d, "GENRE", genreF, gbc);
        addDialogField(d, "SHOWTIME", timeF, gbc);
        addDialogField(d, "PRICE (PKR)", priceF, gbc);

        // Buttons
        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        btnPanel.setOpaque(false);
        btnPanel.setBorder(new EmptyBorder(20, 0, 0, 0));

        JButton cancelBtn = new JButton("CANCEL");
        cancelBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cancelBtn.setForeground(new Color(200, 200, 200));
        cancelBtn.setContentAreaFilled(false);
        cancelBtn.setBorderPainted(false);
        cancelBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancelBtn.addActionListener(e -> d.dispose());

        NeonButton saveBtn = new NeonButton("SAVE MOVIE");
        saveBtn.addActionListener(e -> {
            try {
                String t = titleF.getText();
                String g = genreF.getText();
                String tm = timeF.getText();
                double p = Double.parseDouble(priceF.getText());

                if (movieToEdit == null) {
                    DataManager.addMovie(new Movie(t, g, tm, p));
                } else {
                    String oldTitle = movieToEdit.getTitle();
                    movieToEdit.setTitle(t);
                    movieToEdit.setGenre(g);
                    movieToEdit.setTime(tm);
                    movieToEdit.setPrice(p);
                    DataManager.updateMovie(oldTitle, movieToEdit);
                }
                refreshAllData();
                d.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(d, "Invalid Input! Please check all fields.");
            }
        });

        btnPanel.add(cancelBtn);
        btnPanel.add(saveBtn);

        gbc.gridy++;
        d.add(btnPanel, gbc);

        d.setVisible(true);
    }

    private void addDialogField(JDialog d, String label, JTextField field, GridBagConstraints gbc) {
        JLabel l = new JLabel(label, SwingConstants.CENTER); // Center text
        l.setFont(new Font("Segoe UI", Font.BOLD, 12));
        l.setForeground(new Color(148, 163, 184)); // Slate-400
        d.add(l, gbc);
        gbc.gridy++;
        field.setPreferredSize(new Dimension(200, 45));
        d.add(field, gbc);
        gbc.gridy++;
    }

    private void refreshAllData() {
        refreshMoviesTable();
        refreshAdminTable();
        bookingMovieBox.removeAllItems();
        for (Movie m : DataManager.movies) {
            bookingMovieBox.addItem(m);
        }
    }

    private void refreshMoviesTable() {
        if (moviesTableModel == null)
            return;
        moviesTableModel.setRowCount(0);
        for (Movie m : DataManager.movies) {
            moviesTableModel.addRow(new Object[] { m.getTitle(), m.getGenre(), m.getTime(), m.getPrice() });
        }
    }

    private void refreshAdminTable() {
        if (adminTableModel == null)
            return;
        adminTableModel.setRowCount(0);
        for (Movie m : DataManager.movies) {
            adminTableModel.addRow(new Object[] { m.getTitle(), m.getGenre(), m.getTime(), m.getPrice() });
        }
    }

    private JPanel createGlassPanel() {
        JPanel p = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 255, 255, 25));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.setColor(new Color(255, 255, 255, 100));
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
            }
        };
        p.setOpaque(false);
        return p;
    }

    private JLabel createLabel(String text) {
        JLabel l = new JLabel(text, SwingConstants.CENTER); // Center text
        l.setFont(new Font("Segoe UI", Font.BOLD, 14));
        l.setForeground(new Color(226, 232, 240));
        l.setAlignmentX(Component.CENTER_ALIGNMENT); // Center component
        return l;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
            }
            new MovieBookingSystem().setVisible(true);
        });
    }
}