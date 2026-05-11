import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

public class KeyboardEventDemo extends JFrame implements KeyListener {
    
    private JLabel eventLabel;
    private JLabel keyPressedLabel;
    private JLabel keyReleasedLabel;
    private JLabel keyTypedLabel;
    private JTextArea eventLog;
    private JPanel keyStatusPanel;
    
    private int keyPressedCount = 0;
    private int keyReleasedCount = 0;
    private int keyTypedCount = 0;
    
    public KeyboardEventDemo() {
        setTitle("Keyboard Event Demonstration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Create main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(new Color(240, 240, 240));
        
        // Title
        JLabel titleLabel = new JLabel("Keyboard Event Status Monitor");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        
        // Center panel with keyboard status
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(new Color(240, 240, 240));
        
        // Instruction
        JLabel instructionLabel = new JLabel("Click below and press any key to see events:");
        instructionLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        instructionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        centerPanel.add(instructionLabel);
        centerPanel.add(Box.createVerticalStrut(10));
        
        // Event input panel (focuses on keyboard input)
        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(Color.WHITE);
        inputPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        inputPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        inputPanel.setPreferredSize(new Dimension(Integer.MAX_VALUE, 80));
        inputPanel.add(new JLabel("Focus here and press keys"));
        inputPanel.addKeyListener(this);
        inputPanel.setFocusable(true);
        centerPanel.add(inputPanel);
        centerPanel.add(Box.createVerticalStrut(15));
        
        // Status panel
        keyStatusPanel = new JPanel();
        keyStatusPanel.setLayout(new GridLayout(3, 1, 5, 5));
        keyStatusPanel.setBackground(new Color(240, 240, 240));
        
        keyPressedLabel = createStatusLabel("Key Pressed Count: 0", new Color(76, 175, 80));
        keyReleasedLabel = createStatusLabel("Key Released Count: 0", new Color(33, 150, 243));
        keyTypedLabel = createStatusLabel("Key Typed Count: 0", new Color(255, 152, 0));
        
        keyStatusPanel.add(keyPressedLabel);
        keyStatusPanel.add(keyReleasedLabel);
        keyStatusPanel.add(keyTypedLabel);
        
        centerPanel.add(keyStatusPanel);
        centerPanel.add(Box.createVerticalStrut(10));
        
        // Last event
        eventLabel = new JLabel("Last Event: None");
        eventLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        eventLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        centerPanel.add(eventLabel);
        
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        
        // Event log
        JLabel logTitleLabel = new JLabel("Event Log:");
        logTitleLabel.setFont(new Font("Arial", Font.BOLD, 12));
        mainPanel.add(logTitleLabel, BorderLayout.SOUTH);
        
        eventLog = new JTextArea(4, 40);
        eventLog.setEditable(false);
        eventLog.setFont(new Font("Monospaced", Font.PLAIN, 10));
        JScrollPane scrollPane = new JScrollPane(eventLog);
        mainPanel.add(scrollPane, BorderLayout.SOUTH);
        
        add(mainPanel);
        setVisible(true);
        
        // Request focus for the input panel
        inputPanel.requestFocusInWindow();
    }
    
    private JLabel createStatusLabel(String text, Color bgColor) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setBackground(bgColor);
        label.setForeground(Color.WHITE);
        label.setOpaque(true);
        label.setBorder(new EmptyBorder(10, 10, 10, 10));
        return label;
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        keyPressedCount++;
        String keyInfo = "Key Pressed: " + KeyEvent.getKeyText(e.getKeyCode()) + 
                        " (Code: " + e.getKeyCode() + ")";
        updateDisplay(keyInfo, "PRESSED");
        keyPressedLabel.setText("Key Pressed Count: " + keyPressedCount);
    }
    
    @Override
    public void keyReleased(KeyEvent e) {
        keyReleasedCount++;
        String keyInfo = "Key Released: " + KeyEvent.getKeyText(e.getKeyCode()) + 
                        " (Code: " + e.getKeyCode() + ")";
        updateDisplay(keyInfo, "RELEASED");
        keyReleasedLabel.setText("Key Released Count: " + keyReleasedCount);
    }
    
    @Override
    public void keyTyped(KeyEvent e) {
        keyTypedCount++;
        String keyInfo = "Key Typed: '" + e.getKeyChar() + "'";
        updateDisplay(keyInfo, "TYPED");
        keyTypedLabel.setText("Key Typed Count: " + keyTypedCount);
    }
    
    private void updateDisplay(String message, String eventType) {
        eventLabel.setText("Last Event: " + message);
        String timestamp = java.time.LocalTime.now().format(
            java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss.SSS"));
        String logEntry = "[" + timestamp + "] " + eventType + ": " + message + "\n";
        eventLog.append(logEntry);
        
        // Keep only last 20 events in log
        String text = eventLog.getText();
        int lineCount = text.split("\n", -1).length;
        if (lineCount > 20) {
            int firstNewline = text.indexOf("\n");
            eventLog.setText(text.substring(firstNewline + 1));
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KeyboardEventDemo());
    }
}
