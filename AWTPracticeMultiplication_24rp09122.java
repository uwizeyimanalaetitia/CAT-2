import java.awt.*;
import java.awt.event.*;

public class AWTPracticeMultiplication_24rp09122 {
    private Frame mainFrame;
    private TextField numberField;
    private Button displayButton;
    private TextArea resultArea;

    public AWTPracticeMultiplication_24rp09122() {
        prepareGUI();
    }

    public static void main(String[] args) {
        AWTPracticeMultiplication_24rp09122 program = new AWTPracticeMultiplication_24rp09122();
        program.showGUI();
    }

    private void prepareGUI() {
        // Create main frame
        mainFrame = new Frame("AWT Practice Multiplication Table - 24rp01920");
        mainFrame.setSize(600, 500);
        mainFrame.setLayout(new BorderLayout());

        // Create header
        Label header = new Label("AWT Practice", Label.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 16));

        // Create center panel for input
        Panel centerPanel = new Panel();
        centerPanel.setLayout(new FlowLayout());

        numberField = new TextField(5);
        numberField.setFont(new Font("Arial", Font.PLAIN, 14));

        displayButton = new Button("DISPLAY");
        displayButton.setFont(new Font("Arial", Font.BOLD, 12));

        centerPanel.add(numberField);
        centerPanel.add(displayButton);

        // Create result area
        resultArea = new TextArea(15, 25);
        resultArea.setFont(new Font("Courier New", Font.PLAIN, 12));
        resultArea.setEditable(false);

        // Add action listener
        displayButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showTable();
            }
        });

        // Add components to frame
        mainFrame.add(header, BorderLayout.NORTH);
        mainFrame.add(centerPanel, BorderLayout.WEST);
        mainFrame.add(resultArea, BorderLayout.EAST);

        // Window listener for closing
        mainFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    private void showTable() {
        try {
            int number = Integer.parseInt(numberField.getText());
            StringBuilder table = new StringBuilder();

            for (int i = 1; i <= 10; i++) {
                table.append(number).append(" * ").append(i).append(" = ").append(number * i).append("\n");
            }

            resultArea.setText(table.toString());

        } catch (NumberFormatException e) {
            resultArea.setText("Please enter a valid number!");
        }
    }

    private void showGUI() {
        mainFrame.setVisible(true);
    }
}