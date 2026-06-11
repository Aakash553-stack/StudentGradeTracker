import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class GradeTrackerApp {

    private ArrayList<Student> students = new ArrayList<>();
    private DefaultListModel<String> listModel = new DefaultListModel<>();

    private JFrame frame;
    private JTextField nameField;
    private JTextField gradeField;
    private JList<String> studentList;
    private JLabel averageLabel;
    private JLabel highestLabel;
    private JLabel lowestLabel;

    public GradeTrackerApp() {
        buildWindow();
    }

    private void buildWindow() {
        frame = new JFrame("Student Grade Tracker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 580);
        frame.setLayout(new BorderLayout(10, 10));

        // TOP PANEL
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 8, 8));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Student"));
        inputPanel.setBackground(new Color(245, 245, 245));

        inputPanel.add(new JLabel("  Student Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("  Grade (0-100):"));
        gradeField = new JTextField();
        inputPanel.add(gradeField);

        JButton addButton = new JButton("Add Student");
        addButton.setOpaque(true);
        addButton.setBorderPainted(false);
        addButton.setBackground(new Color(70, 130, 180));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        inputPanel.add(addButton);

        JButton removeButton = new JButton("Remove Selected");
        removeButton.setOpaque(true);
        removeButton.setBorderPainted(false);
        removeButton.setBackground(new Color(200, 60, 60));
        removeButton.setForeground(Color.WHITE);
        removeButton.setFocusPainted(false);
        inputPanel.add(removeButton);

        // MIDDLE PANEL
        studentList = new JList<>(listModel);
        studentList.setFont(new Font("Arial", Font.PLAIN, 14));
        studentList.setSelectionBackground(new Color(70, 130, 180));
        JScrollPane scrollPane = new JScrollPane(studentList);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Students"));

        // BOTTOM PANEL
        JPanel statsPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        statsPanel.setBorder(BorderFactory.createTitledBorder("Statistics"));
        statsPanel.setBackground(new Color(245, 245, 245));

        averageLabel = new JLabel("  Class Average: N/A");
        highestLabel = new JLabel("  Highest Grade: N/A");
        lowestLabel  = new JLabel("  Lowest Grade:  N/A");

        averageLabel.setFont(new Font("Arial", Font.BOLD, 13));
        highestLabel.setFont(new Font("Arial", Font.BOLD, 13));
        lowestLabel.setFont(new Font("Arial", Font.BOLD, 13));

        statsPanel.add(averageLabel);
        statsPanel.add(highestLabel);
        statsPanel.add(lowestLabel);

        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(statsPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addStudent());
        removeButton.addActionListener(e -> removeStudent());

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void addStudent() {
        String name = nameField.getText().trim();
        String gradeText = gradeField.getText().trim();

        if (name.isEmpty() || gradeText.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please fill in both fields.");
            return;
        }

        if (!name.matches("[a-zA-Z ]+")) {
            JOptionPane.showMessageDialog(frame, "Name must contain letters only.");
            return;
        }

        try {
            double grade = Double.parseDouble(gradeText);
            if (grade < 0 || grade > 100) {
                JOptionPane.showMessageDialog(frame, "Grade must be between 0 and 100.");
                return;
            }
            Student student = new Student(name, grade);
            students.add(student);
            listModel.addElement(student.toString());
            nameField.setText("");
            gradeField.setText("");
            updateStats();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid number for grade.");
        }
    }

    private void removeStudent() {
        int index = studentList.getSelectedIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(frame, "Please select a student to remove.");
            return;
        }
        students.remove(index);
        listModel.remove(index);
        updateStats();
    }

    private void updateStats() {
        if (students.isEmpty()) {
            averageLabel.setText("  Class Average: N/A");
            highestLabel.setText("  Highest Grade: N/A");
            lowestLabel.setText("  Lowest Grade:  N/A");
            return;
        }

        double total = 0;
        double highest = students.get(0).getGrade();
        double lowest = students.get(0).getGrade();
        String highestName = students.get(0).getName();
        String lowestName = students.get(0).getName();

        for (Student s : students) {
            total += s.getGrade();
            if (s.getGrade() > highest) {
                highest = s.getGrade();
                highestName = s.getName();
            }
            if (s.getGrade() < lowest) {
                lowest = s.getGrade();
                lowestName = s.getName();
            }
        }

        double average = total / students.size();
        averageLabel.setText(String.format("  Class Average: %.1f%%", average));
        highestLabel.setText(String.format("  Highest Grade: %s (%.1f%%)", highestName, highest));
        lowestLabel.setText(String.format("  Lowest Grade:  %s (%.1f%%)", lowestName, lowest));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GradeTrackerApp::new);
    }
}