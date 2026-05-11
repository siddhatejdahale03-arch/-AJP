import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class StudentMarksGUI extends JFrame {
    private JTextField studentNameField;
    private JTextField studentIdField;
    private ArrayList<JTextField> markFields;
    private ArrayList<JTextField> subjectFields;
    private JPanel subjectsPanel;
    private JScrollPane scrollPane;
    private static final int INITIAL_SUBJECTS = 5;

    public StudentMarksGUI() {
        setTitle("Student Examination Marks System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 700);
        setLocationRelativeTo(null);
        setResizable(true);

        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Header panel
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new GridLayout(2, 2, 10, 10));
        headerPanel.setBorder(BorderFactory.createTitledBorder("Student Information"));

        headerPanel.add(new JLabel("Student Name:"));
        studentNameField = new JTextField();
        headerPanel.add(studentNameField);

        headerPanel.add(new JLabel("Student ID:"));
        studentIdField = new JTextField();
        headerPanel.add(studentIdField);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Subjects panel with scroll
        subjectsPanel = new JPanel();
        subjectsPanel.setLayout(new GridLayout(INITIAL_SUBJECTS, 2, 10, 10));
        subjectsPanel.setBorder(BorderFactory.createTitledBorder("Subjects and Marks (Out of 100)"));

        markFields = new ArrayList<>();
        subjectFields = new ArrayList<>();

        initializeSubjects();

        scrollPane = new JScrollPane(subjectsPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton addSubjectButton = new JButton("Add Subject");
        addSubjectButton.addActionListener(e -> addSubject());
        buttonPanel.add(addSubjectButton);

        JButton displayResultButton = new JButton("Display Result");
        displayResultButton.addActionListener(e -> displayResult());
        buttonPanel.add(displayResultButton);

        JButton clearButton = new JButton("Clear");
        clearButton.addActionListener(e -> clearFields());
        buttonPanel.add(clearButton);

        JButton exitButton = new JButton("Exit");
        exitButton.addActionListener(e -> System.exit(0));
        buttonPanel.add(exitButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private void initializeSubjects() {
        for (int i = 0; i < INITIAL_SUBJECTS; i++) {
            subjectsPanel.add(new JLabel("Subject " + (i + 1) + ":"));
            JTextField subjectField = new JTextField();
            subjectsPanel.add(subjectField);
            subjectFields.add(subjectField);

            subjectsPanel.add(new JLabel("Marks:"));
            JTextField markField = new JTextField();
            subjectsPanel.add(markField);
            markFields.add(markField);
        }
    }

    private void addSubject() {
        subjectFields.add(new JTextField());
        markFields.add(new JTextField());

        subjectsPanel.removeAll();
        subjectsPanel.setLayout(new GridLayout(subjectFields.size(), 2, 10, 10));

        for (int i = 0; i < subjectFields.size(); i++) {
            subjectsPanel.add(new JLabel("Subject " + (i + 1) + ":"));
            subjectsPanel.add(subjectFields.get(i));
            subjectsPanel.add(new JLabel("Marks:"));
            subjectsPanel.add(markFields.get(i));
        }

        subjectsPanel.revalidate();
        subjectsPanel.repaint();
    }

    private void displayResult() {
        String name = studentNameField.getText().trim();
        String id = studentIdField.getText().trim();

        if (name.isEmpty() || id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Student Name and ID", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        ArrayList<String> subjects = new ArrayList<>();
        ArrayList<Double> marks = new ArrayList<>();
        double totalMarks = 0;

        for (int i = 0; i < subjectFields.size(); i++) {
            String subject = subjectFields.get(i).getText().trim();
            String marksStr = markFields.get(i).getText().trim();

            if (!subject.isEmpty() && !marksStr.isEmpty()) {
                try {
                    double mark = Double.parseDouble(marksStr);
                    if (mark < 0 || mark > 100) {
                        JOptionPane.showMessageDialog(this, "Marks must be between 0 and 100 for " + subject, 
                            "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    subjects.add(subject);
                    marks.add(mark);
                    totalMarks += mark;
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid marks for " + subject, "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
        }

        if (subjects.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter at least one subject and marks", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Calculate result
        double average = totalMarks / subjects.size();
        double percentage = average;
        String grade = calculateGrade(percentage);

        // Display result window
        new ResultWindow(name, id, subjects, marks, totalMarks, average, percentage, grade);
    }

    private String calculateGrade(double percentage) {
        if (percentage >= 90) return "A+";
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";
        return "F";
    }

    private void clearFields() {
        studentNameField.setText("");
        studentIdField.setText("");
        for (JTextField field : subjectFields) {
            field.setText("");
        }
        for (JTextField field : markFields) {
            field.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentMarksGUI());
    }
}
