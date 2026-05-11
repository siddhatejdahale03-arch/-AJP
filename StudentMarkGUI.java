import java.awt.*;
import java.awt.event.*;

public class StudentMarkGUI extends Frame {
    private TextField nameField;
    private TextField rollNoField;
    private TextField mathField;
    private TextField scienceField;
    private TextField englishField;
    private TextField historyField;
    private TextField computerField;
    private Button submitButton;
    private Button resetButton;
    private Label messageLabel;

    public StudentMarkGUI() {
        // Set frame properties
        setTitle("Student Marks Entry System");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setBackground(new Color(230, 240, 250));
        setLayout(new BorderLayout(10, 10));

        // Create center panel with input fields
        Panel centerPanel = new Panel();
        centerPanel.setLayout(new GridLayout(7, 2, 10, 10));
        centerPanel.setBackground(new Color(230, 240, 250));

        // Create and add labels and text fields
        centerPanel.add(new Label("Student Name:"));
        nameField = new TextField(20);
        centerPanel.add(nameField);

        centerPanel.add(new Label("Roll Number:"));
        rollNoField = new TextField(20);
        centerPanel.add(rollNoField);

        centerPanel.add(new Label("Mathematics:"));
        mathField = new TextField(20);
        centerPanel.add(mathField);

        centerPanel.add(new Label("Science:"));
        scienceField = new TextField(20);
        centerPanel.add(scienceField);

        centerPanel.add(new Label("English:"));
        englishField = new TextField(20);
        centerPanel.add(englishField);

        centerPanel.add(new Label("History:"));
        historyField = new TextField(20);
        centerPanel.add(historyField);

        centerPanel.add(new Label("Computer Science:"));
        computerField = new TextField(20);
        centerPanel.add(computerField);

        add(centerPanel, BorderLayout.CENTER);

        // Create button panel
        Panel buttonPanel = new Panel();
        buttonPanel.setLayout(new GridLayout(3, 1, 10, 10));
        buttonPanel.setBackground(new Color(230, 240, 250));

        // Add buttons
        submitButton = new Button("Calculate");
        submitButton.setBackground(new Color(100, 200, 100));
        submitButton.setForeground(Color.BLACK);
        submitButton.setFont(new Font("Arial", Font.BOLD, 14));
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                submitMarks();
            }
        });
        buttonPanel.add(submitButton);

        resetButton = new Button("Clear Input Data");
        resetButton.setBackground(new Color(200, 100, 100));
        resetButton.setForeground(Color.BLACK);
        resetButton.setFont(new Font("Arial", Font.BOLD, 14));
        resetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetFields();
            }
        });
        buttonPanel.add(resetButton);

        // Message label
        messageLabel = new Label("");
        messageLabel.setAlignment(Label.CENTER);
        messageLabel.setForeground(Color.RED);
        messageLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        buttonPanel.add(messageLabel);

        add(buttonPanel, BorderLayout.SOUTH);

        // Handle window close button
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    private void submitMarks() {
        try {
            // Get values from text fields
            String name = nameField.getText().trim();
            String rollNo = rollNoField.getText().trim();
            int math = Integer.parseInt(mathField.getText().trim());
            int science = Integer.parseInt(scienceField.getText().trim());
            int english = Integer.parseInt(englishField.getText().trim());
            int history = Integer.parseInt(historyField.getText().trim());
            int computer = Integer.parseInt(computerField.getText().trim());

            // Validate inputs
            if (name.isEmpty() || rollNo.isEmpty()) {
                messageLabel.setText("Error: Please enter name and roll number!");
                return;
            }

            if (math < 0 || math > 100 || science < 0 || science > 100 || 
                english < 0 || english > 100 || history < 0 || history > 100 ||
                computer < 0 || computer > 100) {
                messageLabel.setText("Error: Marks must be between 0 and 100!");
                return;
            }

            // Create result window
            new ResultWindow(name, rollNo, math, science, english, history, computer);
            messageLabel.setText("Result window opened!");

        } catch (NumberFormatException ex) {
            messageLabel.setText("Error: Please enter valid marks (numbers only)!");
        }
    }

    private void resetFields() {
        nameField.setText("");
        rollNoField.setText("");
        mathField.setText("");
        scienceField.setText("");
        englishField.setText("");
        historyField.setText("");
        computerField.setText("");
        messageLabel.setText("");
    }

    public static void main(String[] args) {
        new StudentMarkGUI();
    }
}

class ResultWindow extends Frame {
    private int math;
    private int science;
    private int english;
    private int history;
    private int computer;
    private int total;
    private double average;
    private String grade;

    public ResultWindow(String name, String rollNo, int math, int science, 
                        int english, int history, int computer) {
        this.math = math;
        this.science = science;
        this.english = english;
        this.history = history;
        this.computer = computer;

        // Calculate total and average
        this.total = math + science + english + history + computer;
        this.average = total / 5.0;
        this.grade = calculateGrade(average);

        // Set frame properties
        setTitle("Student Result - " + name);
        setSize(500, 400);
        setLocationRelativeTo(null);
        setBackground(new Color(255, 250, 240));
        setLayout(new BorderLayout());

        // Create panel for result display
        Panel resultPanel = new Panel();
        resultPanel.setLayout(new GridLayout(12, 1, 10, 10));
        resultPanel.setBackground(new Color(220, 240, 255));

        // Add result information
        resultPanel.add(createLabel("==== STUDENT RESULT CARD ====", true));
        resultPanel.add(createLabel("Name: " + name, false));
        resultPanel.add(createLabel("Roll Number: " + rollNo, false));
        resultPanel.add(createLabel("", false));
        resultPanel.add(createLabel("--- MARKS ---", true));
        resultPanel.add(createLabel("Mathematics: " + math + "/100", false));
        resultPanel.add(createLabel("Science: " + science + "/100", false));
        resultPanel.add(createLabel("English: " + english + "/100", false));
        resultPanel.add(createLabel("History: " + history + "/100", false));
        resultPanel.add(createLabel("Computer Science: " + computer + "/100", false));
        resultPanel.add(createLabel("", false));
        resultPanel.add(createLabel("--- RESULT ---", true));
        resultPanel.add(createLabel("Total Marks: " + total + "/500", false));
        resultPanel.add(createLabel("Average: " + String.format("%.2f", average) + "%", false));
        resultPanel.add(createLabel("Grade: " + grade, false));

        add(resultPanel, BorderLayout.CENTER);

        // Add buttons panel
        Panel buttonPanel = new Panel();
        buttonPanel.setBackground(new Color(255, 250, 240));
        
        Button goBackButton = new Button("Go Back");
        goBackButton.setBackground(new Color(150, 150, 150));
        goBackButton.setForeground(Color.WHITE);
        goBackButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        buttonPanel.add(goBackButton);
        
        add(buttonPanel, BorderLayout.SOUTH);

        // Handle window close button
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    private Label createLabel(String text, boolean isHeader) {
        Label label = new Label(text);
        label.setFont(new Font("Arial", isHeader ? Font.BOLD : Font.PLAIN, 
                              isHeader ? 14 : 12));
        label.setAlignment(Label.CENTER);
        if (isHeader) {
            label.setForeground(new Color(0, 51, 102));
        }
        return label;
    }

    private String calculateGrade(double average) {
        if (average >= 90) {
            return "A+ (Outstanding)";
        } else if (average >= 80) {
            return "A (Excellent)";
        } else if (average >= 70) {
            return "B (Good)";
        } else if (average >= 60) {
            return "C (Satisfactory)";
        } else if (average >= 50) {
            return "D (Passed)";
        } else {
            return "F (Failed)";
        }
    }
}
