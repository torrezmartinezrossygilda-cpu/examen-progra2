
package windows;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import javax.swing.JLabel;

import ui.components.MyPanel;
import ui.components.MyTable;
import ui.components.MyButton;
import ui.components.MyTextField;
import ui.themes.BaseTheme;

public class GradesWindow extends JFrame {

    private MyTable table;
    private MyTextField subjectInput;
    private MyTextField gradeInput;
    private JLabel averageLabel;

    public GradesWindow() {
        setTitle("Grades Window");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(920, 640);
        setMinimumSize(new Dimension(520, 620));
        setLocationRelativeTo(null);

        BaseTheme baseTheme = new BaseTheme();

        getContentPane().setBackground(baseTheme.primaryBase());

        MyPanel panel = new MyPanel(
                baseTheme, 10, new BorderLayout(0, 15));

        panel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20));

        add(panel);

        String[] columns = { "Subject", "Grade" };

        Object[][] data = {
                { "Math", 85 },
                { "Science", 72 },
                { "History", 64 },
                { "Programming", 95 },
                { "English", 48 }
        };

        table = new MyTable(columns, data, baseTheme);

        JScrollPane scrollPane = table.inScrollPane();
        panel.add(scrollPane, BorderLayout.CENTER);

        MyPanel bottomPanel = new MyPanel(
                baseTheme, 10, new BorderLayout(0, 5));

        MyPanel inputPanel = new MyPanel(
                baseTheme, 10, new FlowLayout(FlowLayout.CENTER, 12, 12));

        MyPanel actionPanel = new MyPanel(
                baseTheme, 10, new FlowLayout(FlowLayout.CENTER, 12, 12));

        subjectInput = new MyTextField("Materia", baseTheme);
        subjectInput.setPreferredSize(new Dimension(170, 32));

        gradeInput = new MyTextField("Nota", baseTheme);
        gradeInput.setPreferredSize(new Dimension(80, 32));

        MyButton registerButton = new MyButton(
                "Agregar", baseTheme, 10);

        registerButton.setPreferredSize(new Dimension(100, 32));

        MyButton removeButton = new MyButton(
                "Borrar", baseTheme, 10);

        removeButton.setPreferredSize(new Dimension(100, 32));

        MyButton averageButton = new MyButton(
                "Promedio", baseTheme, 10);

        averageButton.setPreferredSize(new Dimension(100, 32));

        averageLabel = new JLabel("Promedio: --");
        averageLabel.setFont(baseTheme.font(Font.BOLD, 16));
        averageLabel.setForeground(baseTheme.textOverColor());

        inputPanel.add(subjectInput);
        inputPanel.add(gradeInput);
        inputPanel.add(registerButton);

        actionPanel.add(removeButton);
        actionPanel.add(averageButton);
        actionPanel.add(averageLabel);

        bottomPanel.add(inputPanel, BorderLayout.NORTH);
        bottomPanel.add(actionPanel, BorderLayout.SOUTH);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        registerButton.addActionListener(event -> registerGrade());
        removeButton.addActionListener(event -> removeGrade());
        averageButton.addActionListener(event -> calculateAverage());

        setVisible(true);
    }

    private void registerGrade() {

        String subject = subjectInput.getText().trim();

        if (subject.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Ingrese el nombre de la materia.");

            subjectInput.requestFocusInWindow();
            return;
        }

        int grade;

        try {
            grade = Integer.parseInt(gradeInput.getText().trim());
        } catch (NumberFormatException exception) {
            JOptionPane.showMessageDialog(
                    this, "Ingrese una nota entera.");

            gradeInput.requestFocusInWindow();
            return;
        }

        if (grade < 0 || grade > 100) {
            JOptionPane.showMessageDialog(
                    this, "La nota debe estar entre 0 y 100.");

            gradeInput.requestFocusInWindow();
            return;
        }

        table.addRow(new Object[] { subject, grade });

        subjectInput.setText("");
        gradeInput.setText("");

        subjectInput.requestFocusInWindow();
    }

    private void removeGrade() {
        boolean removed = table.removeSelectedRow();

        if (!removed) {
            JOptionPane.showMessageDialog(
                    this, "Debe seleccionar una materia de la tabla.");
        }
    }

    private void calculateAverage() {
        double average = table.getAverage();

        if (Double.isNaN(average)) {
            averageLabel.setText("Promedio: --");

            JOptionPane.showMessageDialog(
                    this, "No hay notas");
        } else {
            averageLabel.setText(
                    String.format("Promedio: %.2f", average));
        }
    }
}

