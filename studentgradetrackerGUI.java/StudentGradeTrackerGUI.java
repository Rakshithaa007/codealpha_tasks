import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class StudentGradeTrackerGUI {

    // ArrayLists to store student data
    static ArrayList<String> names = new ArrayList<>();
    static ArrayList<Integer> marks = new ArrayList<>();

    public static void main(String[] args) {

        // Frame
        JFrame frame = new JFrame("Student Grade Tracker");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Title Label
        JLabel title = new JLabel("Student Grade Tracker");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(140, 20, 300, 30);
        frame.add(title);

        // Name Label
        JLabel nameLabel = new JLabel("Student Name:");
        nameLabel.setBounds(50, 80, 120, 30);
        frame.add(nameLabel);

        // Name TextField
        JTextField nameField = new JTextField();
        nameField.setBounds(180, 80, 200, 30);
        frame.add(nameField);

        // Marks Label
        JLabel marksLabel = new JLabel("Student Marks:");
        marksLabel.setBounds(50, 130, 120, 30);
        frame.add(marksLabel);

        // Marks TextField
        JTextField marksField = new JTextField();
        marksField.setBounds(180, 130, 200, 30);
        frame.add(marksField);

        // TextArea for Display
        JTextArea displayArea = new JTextArea();
        displayArea.setBounds(50, 220, 380, 180);
        displayArea.setEditable(false);
        frame.add(displayArea);

        // Add Button
        JButton addButton = new JButton("Add Student");
        addButton.setBounds(50, 180, 150, 30);
        frame.add(addButton);

        // Summary Button
        JButton summaryButton = new JButton("Show Summary");
        summaryButton.setBounds(230, 180, 150, 30);
        frame.add(summaryButton);

        // Add Student Button Action
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String name = nameField.getText();
                String markText = marksField.getText();

                if (name.isEmpty() || markText.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter all details!");
                    return;
                }

                int mark = Integer.parseInt(markText);

                names.add(name);
                marks.add(mark);

                displayArea.append("Student: " + name + " | Marks: " + mark + "\n");

                nameField.setText("");
                marksField.setText("");
            }
        });

        // Summary Button Action
        summaryButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (marks.size() == 0) {
                    JOptionPane.showMessageDialog(frame, "No student data available!");
                    return;
                }

                int total = 0;
                int highest = marks.get(0);
                int lowest = marks.get(0);

                for (int m : marks) {
                    total += m;

                    if (m > highest)
                        highest = m;

                    if (m < lowest)
                        lowest = m;
                }

                double average = (double) total / marks.size();

                JOptionPane.showMessageDialog(frame,
                        "📌 Summary Report\n\n" +
                        "Total Students: " + marks.size() + "\n" +
                        "Average Marks: " + average + "\n" +
                        "Highest Marks: " + highest + "\n" +
                        "Lowest Marks: " + lowest
                );
            }
        });

        // Show Frame
        frame.setVisible(true);
    }
}