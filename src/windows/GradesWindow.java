
package windows;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

import ui.components.MyPanel;
import ui.components.MyTable;
import ui.components.MyButton;
import ui.components.MyTextField;
import ui.themes.BaseTheme;

public class GradesWindow extends JFrame {

    private final BaseTheme theme = new BaseTheme();

    private MyTable table;
    private MyTextField subjectInput;
    private MyTextField gradeInput;
    private JLabel averageLabel;

    public GradesWindow() {
        setTitle("Registro de notas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(920, 640);
        setMinimumSize(new Dimension(520, 620));
        setLocationRelativeTo(null);

        getContentPane().setBackground(theme.primaryBase());

        MyPanel panel = new MyPanel(
                theme, 10, new BorderLayout(0, 15));

        panel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20));

        add(panel);

        JLabel title = new JLabel(
                "Registro de calificaciones", SwingConstants.CENTER);

        title.setFont(theme.font(Font.BOLD, 24));
        title.setForeground(theme.textOverColor());

        panel.add(title, BorderLayout.NORTH);

        String[] columns = { "Subject", "Grade" };

        Object[][] data = {
                { "Math", 85 },
                { "Science", 72 },
                { "History", 64 },
                { "Programming", 95 },
                { "English", 48 }
        };

        table = new MyTable(columns, data, theme);

        JScrollPane scrollPane = table.inScrollPane();

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(createControls(), BorderLayout.SOUTH);

        table.getModel().addTableModelListener(
                event -> refreshAverage());

        refreshAverage();

        setVisible(true);
    }

    private MyPanel createControls() {

        MyPanel controls = new MyPanel(
                theme, 10, new BorderLayout(0, 15));

        controls.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        MyPanel formPanel = new MyPanel(
                theme, 10, new GridLayout(1, 3, 10, 0));

        formPanel.setBorderColor(null);

        subjectInput = new MyTextField("Materia", theme);
        gradeInput = new MyTextField("0 - 100", theme);

        subjectInput.setPreferredSize(new Dimension(120, 35));
        gradeInput.setPreferredSize(new Dimension(80, 35));

        MyButton registerButton = new MyButton(
                "Agregar", theme, 10);

        MyButton removeButton = new MyButton(
                "Borrar", theme, 10);

        MyButton averageButton = new MyButton(
                "Promedio", theme, 10);

        registerButton.setPreferredSize(new Dimension(100, 35));
        removeButton.setPreferredSize(new Dimension(100, 35));
        averageButton.setPreferredSize(new Dimension(100, 35));

        formPanel.add(subjectInput);
        formPanel.add(gradeInput);
        formPanel.add(registerButton);

        MyPanel actionsPanel = new MyPanel(
                theme, 10, new GridLayout(1, 3, 10, 0));

        actionsPanel.setBorderColor(null);

        averageLabel = new JLabel(
                "Promedio: --", SwingConstants.CENTER);

        averageLabel.setFont(theme.font(Font.BOLD, 14));
        averageLabel.setForeground(theme.textOverColor());

        actionsPanel.add(removeButton);
        actionsPanel.add(averageButton);
        actionsPanel.add(averageLabel);

        controls.add(formPanel, BorderLayout.NORTH);
        controls.add(actionsPanel, BorderLayout.SOUTH);

        registerButton.addActionListener(event -> registerGrade());
        removeButton.addActionListener(event -> removeGrade());
        averageButton.addActionListener(event -> calculateAverage());

        return controls;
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

    private void refreshAverage() {
        double average = table.getAverage();

        if (Double.isNaN(average)) {
            averageLabel.setText("Promedio: --");
        } else {
            averageLabel.setText(
                    String.format("Promedio: %.2f", average));
        }
    }

    private void calculateAverage() {
        refreshAverage();

        if (Double.isNaN(table.getAverage())) {
            JOptionPane.showMessageDialog(
                    this, "No hay notas");
        }
    }
}

