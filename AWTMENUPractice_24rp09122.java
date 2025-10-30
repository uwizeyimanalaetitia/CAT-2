import java.awt.*;
import java.awt.event.*;

public class AWTMENUPractice_24rp09122 {
    private Frame mainFrame;
    private Panel currentPanel;
    private MenuBar menuBar;
    private CardLayout cardLayout;
    private Panel cardPanel;

    // Constructor to setup GUI components
    public AWTMENUPractice_24rp09122() {
        prepareGUI();
    }

    public static void main(String[] args) {
        AWTMENUPractice_24rp09122 awtMenuDemo = new AWTMENUPractice_24rp09122();
        awtMenuDemo.showGUI();
    }

    private void prepareGUI() {
        // Create main frame
        mainFrame = new Frame("AWT MENU Practice - 24rp01920");
        mainFrame.setSize(600, 400);
        mainFrame.setLayout(new BorderLayout());
        mainFrame.setBackground(Color.LIGHT_GRAY);

        // Create menu bar
        menuBar = new MenuBar();

        // Create Pages menu
        Menu pagesMenu = new Menu("Pages");

        // Create menu items
        MenuItem loginItem = new MenuItem("Login");
        MenuItem studentItem = new MenuItem("Student");

        // Add menu items to Pages menu
        pagesMenu.add(loginItem);
        pagesMenu.add(studentItem);


        // Create other menus
        Menu editMenu = new Menu("Edit");
        Menu helpMenu = new Menu("Help");

        // Add menus to menu bar
        menuBar.add(pagesMenu);
        menuBar.add(editMenu);
        menuBar.add(helpMenu);

        // Set menu bar to frame
        mainFrame.setMenuBar(menuBar);

        // Create card layout for switching between panels
        cardLayout = new CardLayout();
        cardPanel = new Panel(cardLayout);

        // Create login panel
        Panel loginPanel = createLoginPanel();

        // Create student panel
        Panel studentPanel = createStudentPanel();

        // Add panels to card layout
        cardPanel.add(loginPanel, "Login");
        cardPanel.add(studentPanel, "Student");

        // Add card panel to frame
        mainFrame.add(cardPanel, BorderLayout.CENTER);

        // Add window listener to handle closing
        mainFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent windowEvent) {
                System.exit(0);
            }
        });

        // Add action listeners for menu items
        loginItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "Login");
            }
        });

        studentItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "Student");
            }
        });
    }

    private Panel createLoginPanel() {
        Panel loginPanel = new Panel();
        loginPanel.setLayout(new BorderLayout());

        // Create header panel
        Panel headerPanel = new Panel();
        headerPanel.setLayout(new FlowLayout());
        Label headerLabel = new Label("EXAMPLE JAVA AWT LAYOUT");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        headerPanel.setBackground(Color.darkGray);
        headerPanel.add(headerLabel);

        // Create center panel for login form
        Panel centerPanel = new Panel();
        centerPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Sub-header
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        Label subHeader = new Label("LOGIN PAGE");
        subHeader.setFont(new Font("Arial", Font.BOLD, 14));
        centerPanel.add(subHeader, gbc);

        // Username label and field
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        Label usernameLabel = new Label("Username:");
        centerPanel.add(usernameLabel, gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        TextField usernameField = new TextField(15);
        centerPanel.add(usernameField, gbc);

        // Password label and field
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        Label passwordLabel = new Label("Password:");
        centerPanel.add(passwordLabel, gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        TextField passwordField = new TextField(15);
        passwordField.setEchoChar('*');
        centerPanel.add(passwordField, gbc);

        // Login button
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        Button loginButton = new Button("LOGIN");
        centerPanel.add(loginButton, gbc);

        // Add panels to main login panel
        loginPanel.add(headerPanel, BorderLayout.NORTH);
        loginPanel.add(centerPanel, BorderLayout.CENTER);

        return loginPanel;
    }

    private Panel createStudentPanel() {
        Panel studentPanel = new Panel();
        studentPanel.setLayout(new BorderLayout());

        // Create and configure the student info label
        Label studentInfo = new Label("UWIZEYIMANA Laetitia-Reg:24rp09122", Label.CENTER);
        studentInfo.setFont(new Font("Arial", Font.BOLD, 18));
        studentInfo.setForeground(Color.BLUE);

        studentPanel.add(studentInfo, BorderLayout.CENTER);

        return studentPanel;
    }

    private void showGUI() {
        mainFrame.setVisible(true);

        // Show login page by default
        cardLayout.show(cardPanel, "Login");
    }
}