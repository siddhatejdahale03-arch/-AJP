import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ResultWindow extends JFrame {
    public ResultWindow(String studentName, String studentId, ArrayList<String> subjects, 
                        ArrayList<Double> marks, double totalMarks, double average, 
                        double percentage, String grade) {
        setTitle("Student Examination Result");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(new Color(240, 248, 255));

        // Header section
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new GridLayout(2, 2, 20, 10));
        headerPanel.setBackground(new Color(70, 130, 180));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel nameLabel = new JLabel("Student Name: " + studentName);
        nameLabel.setForeground(Color.WHITE);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel idLabel = new JLabel("Student ID: " + studentId);
        idLabel.setForeground(Color.WHITE);
        idLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel emptyLabel1 = new JLabel();
        JLabel emptyLabel2 = new JLabel();

        headerPanel.add(nameLabel);
        headerPanel.add(idLabel);
        headerPanel.add(emptyLabel1);
        headerPanel.add(emptyLabel2);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Details section
        JPanel detailsPanel = new JPanel();
        detailsPanel.setLayout(new BorderLayout());
        detailsPanel.setBorder(BorderFactory.createTitledBorder("Subject-wise Marks"));
        detailsPanel.setBackground(Color.WHITE);

        StringBuilder detailsText = new StringBuilder();
        detailsText.append("<html>");
        detailsText.append("<table border='1' cellpadding='8' style='border-collapse: collapse;'>");
        detailsText.append("<tr style='background-color: #4682B4; color: white;'>");
        detailsText.append("<th>Subject</th><th>Marks (Out of 100)</th>");
        detailsText.append("</tr>");

        for (int i = 0; i < subjects.size(); i++) {
            String bgColor = (i % 2 == 0) ? "#E8F4F8" : "#FFFFFF";
            detailsText.append("<tr style='background-color: ").append(bgColor).append(";'>");
            detailsText.append("<td>").append(subjects.get(i)).append("</td>");
            detailsText.append("<td style='text-align: center;'>").append(String.format("%.2f", marks.get(i))).append("</td>");
            detailsText.append("</tr>");
        }

        detailsText.append("</table></html>");

        JLabel detailsLabel = new JLabel(detailsText.toString());
        JScrollPane scrollPane = new JScrollPane(detailsLabel);
        scrollPane.setPreferredSize(new Dimension(550, 250));
        detailsPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(detailsPanel, BorderLayout.CENTER);

        // Result summary section
        JPanel summaryPanel = new JPanel();
        summaryPanel.setLayout(new GridLayout(2, 2, 15, 15));
        summaryPanel.setBorder(BorderFactory.createTitledBorder("Result Summary"));
        summaryPanel.setBackground(Color.WHITE);

        JLabel totalMarksLabelTitle = new JLabel("Total Marks:");
        JLabel totalMarksLabelValue = new JLabel(String.format("%.2f", totalMarks));
        totalMarksLabelValue.setFont(new Font("Arial", Font.BOLD, 14));
        totalMarksLabelValue.setForeground(new Color(34, 139, 34));

        JLabel averageLabelTitle = new JLabel("Average:");
        JLabel averageLabelValue = new JLabel(String.format("%.2f", average));
        averageLabelValue.setFont(new Font("Arial", Font.BOLD, 14));
        averageLabelValue.setForeground(new Color(34, 139, 34));

        JLabel percentageLabelTitle = new JLabel("Percentage:");
        JLabel percentageLabelValue = new JLabel(String.format("%.2f%%", percentage));
        percentageLabelValue.setFont(new Font("Arial", Font.BOLD, 14));
        percentageLabelValue.setForeground(new Color(34, 139, 34));

        JLabel gradeLabelTitle = new JLabel("Grade:");
        JLabel gradeLabelValue = new JLabel(grade);
        gradeLabelValue.setFont(new Font("Arial", Font.BOLD, 16));
        gradeLabelValue.setForeground(new Color(220, 20, 60));

        summaryPanel.add(totalMarksLabelTitle);
        summaryPanel.add(totalMarksLabelValue);
        summaryPanel.add(averageLabelTitle);
        summaryPanel.add(averageLabelValue);
        summaryPanel.add(percentageLabelTitle);
        summaryPanel.add(percentageLabelValue);
        summaryPanel.add(gradeLabelTitle);
        summaryPanel.add(gradeLabelValue);

        mainPanel.add(summaryPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }
}
