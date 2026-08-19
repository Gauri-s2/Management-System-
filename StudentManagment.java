import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;

public class StudentManagement extends JFrame {

    JPanel mainPanel;
    JTextField nameField;
    JTextField courseField;
    JTextField ageField;
    String selectedFile = "no file selected";

    public StudentManagement() {

        setTitle("Student Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(9, 2, 10, 10));

        // Student name
        mainPanel.add(new JLabel("Student name:"));
        nameField = new JTextField();
        mainPanel.add(nameField);

        // Age
        mainPanel.add(new JLabel("Age:"));
        ageField = new JTextField();
        mainPanel.add(ageField);

        // Course
        mainPanel.add(new JLabel("Course:"));
        courseField = new JTextField();
        mainPanel.add(courseField);

        // Save button
        JButton saveButton = new JButton("Save student");
        mainPanel.add(new JLabel());
        mainPanel.add(saveButton);

        // Choose file button
        JButton chooseFile = new JButton("Choose file");
        mainPanel.add(new JLabel());
        mainPanel.add(chooseFile);

        // Student details button
        JButton studentDetails = new JButton("See student details");
        mainPanel.add(new JLabel());
        mainPanel.add(studentDetails);

        // Color button
        JButton colorChoose = new JButton("Choose a color");
        mainPanel.add(new JLabel());
        mainPanel.add(colorChoose);

        // Exit button
        JButton exitButton = new JButton("Exit");
        mainPanel.add(new JLabel());
        mainPanel.add(exitButton);

        add(mainPanel);

        // Save student
        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String name = nameField.getText();
                String age = ageField.getText();
                String course = courseField.getText();

                if (name.isEmpty() || age.isEmpty() || course.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            StudentManagement.this,
                            "Please fill all fields",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }

                JOptionPane.showMessageDialog(
                        StudentManagement.this,
                        "Student saved successfully\n\n" +
                                "Name: " + name + "\n" +
                                "Age: " + age + "\n" +
                                "Course: " + course,
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        // Choose file
        chooseFile.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                JFileChooser chooser = new JFileChooser();
                int result = chooser.showOpenDialog(StudentManagement.this);

                if (result == JFileChooser.APPROVE_OPTION) {
                    File file = chooser.getSelectedFile();
                    selectedFile = file.getAbsolutePath();

                    JOptionPane.showMessageDialog(
                            StudentManagement.this,
                            "Selected file:\n" + selectedFile,
                            "File Selected",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                }
            }
        });

        // Student details
        studentDetails.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                JDialog dialog = new JDialog(
                        StudentManagement.this,
                        "Student Details",
                        true
                );

                dialog.setSize(350, 250);
                dialog.setLocationRelativeTo(StudentManagement.this);

                JPanel panel = new JPanel();
                panel.setLayout(new GridLayout(5, 1, 10, 10));

                JLabel title = new JLabel(
                        "Student Information",
                        SwingConstants.CENTER
                );

                JLabel name = new JLabel(
                        "Name: " + nameField.getText()
                );

                JLabel age = new JLabel(
                        "Age: " + ageField.getText()
                );

                JLabel course = new JLabel(
                        "Course: " + courseField.getText()
                );

                JButton closeButton = new JButton("Close");

                closeButton.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        dialog.dispose();
                    }
                });

                panel.add(title);
                panel.add(name);
                panel.add(age);
                panel.add(course);
                panel.add(closeButton);

                dialog.add(panel);
                dialog.setVisible(true);
            }
        });

        // Choose background color
        colorChoose.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                Color color = JColorChooser.showDialog(
                        StudentManagement.this,
                        "Choose Background Color",
                        Color.WHITE
                );

                if (color != null) {
                    mainPanel.setBackground(color);
                }
            }
        });

        // Exit
        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int answer = JOptionPane.showConfirmDialog(
                        StudentManagement.this,
                        "Are you sure you want to exit?",
                        "Exit",
                        JOptionPane.YES_NO_OPTION
                );

                if (answer == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                StudentManagement app = new StudentManagement();
                app.setVisible(true);
            }
        });
    }
}
