import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GradeCalculatorUI {

    private JFrame frame;
    private JTextField subjectField;
    private JPanel marksPanel;
    private JLabel totalLabel, avgLabel, gradeLabel;
    private JPanel resultPanel;

    public GradeCalculatorUI() {
        frame = new JFrame("Student Grade Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);

        JPanel bgPanel = new JPanel(new GridBagLayout());
        bgPanel.setBackground(new Color(173, 216, 230));

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setPreferredSize(new Dimension(750, 600));
        mainPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;


        JLabel title = new JLabel("Student Grade Calculator", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 34));
        title.setForeground(new Color(127, 0, 255));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        mainPanel.add(title, gbc);

        gbc.gridwidth = 1;


        JLabel subjectLabel = new JLabel("Number of Subjects : ");
        subjectLabel.setFont(new Font("Arial", Font.BOLD, 18));

        subjectField = new JTextField(10);
        subjectField.setFont(new Font("Arial", Font.PLAIN, 18));

        JButton addButton = new JButton("Add");
        addButton.setBackground(new Color(144, 238, 144));
        addButton.setFont(new Font("Arial", Font.BOLD, 16));

        gbc.gridy++;
        gbc.gridx = 0;
        mainPanel.add(subjectLabel, gbc);

        gbc.gridx = 1;
        mainPanel.add(subjectField, gbc);

        gbc.gridx = 2;
        mainPanel.add(addButton, gbc);

        
        marksPanel = new JPanel();
        marksPanel.setLayout(new BoxLayout(marksPanel, BoxLayout.Y_AXIS));
        marksPanel.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(marksPanel);
        scrollPane.setPreferredSize(new Dimension(650, 220));
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 3;
        mainPanel.add(scrollPane, gbc);

        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);

        JButton calcButton = new JButton("Calculate");
        calcButton.setBackground(new Color(100, 149, 237));
        calcButton.setFont(new Font("Arial", Font.BOLD, 18));

        JButton clearButton = new JButton("Clear");
        clearButton.setBackground(new Color(255, 182, 193));
        clearButton.setFont(new Font("Arial", Font.BOLD, 18));

        buttonPanel.add(calcButton);
        buttonPanel.add(clearButton);

        gbc.gridy++;
        mainPanel.add(buttonPanel, gbc);

       
        resultPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        resultPanel.setBackground(Color.WHITE);
        resultPanel.setVisible(false);

        totalLabel = new JLabel("", JLabel.CENTER);
        avgLabel = new JLabel("", JLabel.CENTER);
        gradeLabel = new JLabel("", JLabel.CENTER);

        Font resultFont = new Font("Arial", Font.BOLD, 20);
        totalLabel.setFont(resultFont);
        avgLabel.setFont(resultFont);
        gradeLabel.setFont(resultFont);

        resultPanel.add(totalLabel);
        resultPanel.add(avgLabel);
        resultPanel.add(gradeLabel);

        gbc.gridy++;
        mainPanel.add(resultPanel, gbc);

        bgPanel.add(mainPanel);
        frame.add(bgPanel);
        frame.setVisible(true);

       

    
        addButton.addActionListener(e -> {

            marksPanel.removeAll();

            int count;
            try {
                count = Integer.parseInt(subjectField.getText());

                if (count <= 0) {
                    JOptionPane.showMessageDialog(frame,
                            "Number of subjects must be greater than 0!");
                    return;
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter a valid number of subjects!");
                return;
            }

            for (int i = 1; i <= count; i++) {

                JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT));
                row.setBackground(Color.WHITE);

                JLabel label = new JLabel("Subject " + i + " Marks : ");
                label.setFont(new Font("Arial", Font.BOLD, 18));

                JTextField field = new JTextField(10);
                field.setFont(new Font("Arial", Font.PLAIN, 18));

                
                field.addActionListener(ev -> {
                    Component[] rows = marksPanel.getComponents();

                    for (int j = 0; j < rows.length; j++) {
                        JPanel currentRow = (JPanel) rows[j];
                        JTextField currentField =
                                (JTextField) currentRow.getComponent(1);

                        if (currentField == field) {
                            if (j + 1 < rows.length) {
                                JPanel nextRow = (JPanel) rows[j + 1];
                                JTextField nextField =
                                        (JTextField) nextRow.getComponent(1);
                                nextField.requestFocus();
                            } else {
                                calcButton.requestFocus(); // last field → calculate
                            }
                            break;
                        }
                    }
                });

                row.add(label);
                row.add(field);
                marksPanel.add(row);
            }

            marksPanel.revalidate();
            marksPanel.repaint();
        });

       


    
        calcButton.addActionListener(e -> {

            Component[] rows = marksPanel.getComponents();

            if (rows.length == 0) {
                JOptionPane.showMessageDialog(frame,
                        "⚠ Please add subjects first!");
                return;
            }

            double total = 0;

            for (Component comp : rows) {
                JPanel row = (JPanel) comp;
                JTextField field = (JTextField) row.getComponent(1);

                double mark;
                try {
                    mark = Double.parseDouble(field.getText());

                    if (mark < 0) {
                        JOptionPane.showMessageDialog(frame,
                                "Marks cannot be negative!");
                        return;
                    }

                    if (mark > 100) {
                        JOptionPane.showMessageDialog(frame,
                                "Marks cannot be greater than 100!");
                        return;
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame,
                            "Please enter valid numeric marks!");
                    return;
                }

                total += mark;
            }

            double avg = total / rows.length;

            String grade;
            if (avg >= 90) grade = "A";
            else if (avg >= 75) grade = "B";
            else if (avg >= 60) grade = "C";
            else if (avg >= 50) grade = "D";
            else grade = "F";

            resultPanel.setVisible(true);

            totalLabel.setText("Total Marks : " + total);
            avgLabel.setText("Average Percentage: " + String.format("%.2f", avg));
            gradeLabel.setText("Grade : " + grade);
        });



        
        clearButton.addActionListener(e -> {
            subjectField.setText("");
            marksPanel.removeAll();
            resultPanel.setVisible(false);
            frame.repaint();
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GradeCalculatorUI::new);
    }
}
