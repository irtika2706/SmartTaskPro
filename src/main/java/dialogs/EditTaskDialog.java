package dialogs;

import components.RoundedButton;
import dao.TaskDAO;
import model.Task;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class EditTaskDialog extends JDialog {

    public EditTaskDialog(Task task) {

        setTitle("Edit Task");
        setSize(450, 380);
        setLocationRelativeTo(null);
        setModal(true);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(20,20,20,20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);

        JLabel taskLabel = new JLabel("Task");
        taskLabel.setFont(labelFont);

        JTextField taskField = new JTextField(task.getTask(),20);

        JLabel categoryLabel = new JLabel("Category");
        categoryLabel.setFont(labelFont);

        JComboBox<String> category = new JComboBox<>(
                new String[]{"Study","Personal","Work"});
        category.setSelectedItem(task.getCategory());

        JLabel priorityLabel = new JLabel("Priority");
        priorityLabel.setFont(labelFont);

        JComboBox<String> priority = new JComboBox<>(
                new String[]{"High","Medium","Low"});
        priority.setSelectedItem(task.getPriority());

        JLabel dueDateLabel = new JLabel("Due Date");
        dueDateLabel.setFont(labelFont);

        JTextField dueDate = new JTextField(task.getDueDate());

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(taskLabel, gbc);

        gbc.gridx = 1;
        panel.add(taskField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(categoryLabel, gbc);

        gbc.gridx = 1;
        panel.add(category, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(priorityLabel, gbc);

        gbc.gridx = 1;
        panel.add(priority, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(dueDateLabel, gbc);

        gbc.gridx = 1;
        panel.add(dueDate, gbc);

        RoundedButton update = new RoundedButton(
                "Update",
                new Color(33,150,243),
                new Color(25,118,210));

        RoundedButton cancel = new RoundedButton(
                "Cancel",
                new Color(244,67,54),
                new Color(211,47,47));

        update.setPreferredSize(new Dimension(120,40));
        cancel.setPreferredSize(new Dimension(120,40));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);

        buttonPanel.add(update);
        buttonPanel.add(cancel);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;

        panel.add(buttonPanel, gbc);

        add(panel);

        update.addActionListener(e -> {

            if(taskField.getText().trim().isEmpty()){

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a task."
                );

                return;
            }

            task.setTask(taskField.getText().trim());
            task.setCategory(category.getSelectedItem().toString());
            task.setPriority(priority.getSelectedItem().toString());
            task.setDueDate(dueDate.getText().trim());

            TaskDAO dao = new TaskDAO();
            dao.updateTask(task);

            JOptionPane.showMessageDialog(
                    this,
                    "Task Updated Successfully!"
            );

            dispose();

        });

        cancel.addActionListener(e -> dispose());

    }

}