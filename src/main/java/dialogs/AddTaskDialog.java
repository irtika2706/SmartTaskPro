package dialogs;

import components.RoundedButton;
import dao.TaskDAO;
import model.Task;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AddTaskDialog extends JDialog {

    public AddTaskDialog() {

        setTitle("Add New Task");
        setSize(450, 380);
        setLocationRelativeTo(null);
        setModal(true);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBorder(new EmptyBorder(20,20,20,20));
        panel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);

        JLabel taskLabel = new JLabel("Task");
        taskLabel.setFont(labelFont);

        JTextField taskField = new JTextField(20);

        JLabel categoryLabel = new JLabel("Category");
        categoryLabel.setFont(labelFont);

        JComboBox<String> category = new JComboBox<>(
                new String[]{"Study","Personal","Work"});

        JLabel priorityLabel = new JLabel("Priority");
        priorityLabel.setFont(labelFont);

        JComboBox<String> priority = new JComboBox<>(
                new String[]{"High","Medium","Low"});

        JLabel dueDateLabel = new JLabel("Due Date");
        dueDateLabel.setFont(labelFont);

        JTextField dueDate = new JTextField();

        gbc.gridx=0;
        gbc.gridy=0;
        panel.add(taskLabel,gbc);

        gbc.gridx=1;
        panel.add(taskField,gbc);

        gbc.gridx=0;
        gbc.gridy=1;
        panel.add(categoryLabel,gbc);

        gbc.gridx=1;
        panel.add(category,gbc);

        gbc.gridx=0;
        gbc.gridy=2;
        panel.add(priorityLabel,gbc);

        gbc.gridx=1;
        panel.add(priority,gbc);

        gbc.gridx=0;
        gbc.gridy=3;
        panel.add(dueDateLabel,gbc);

        gbc.gridx=1;
        panel.add(dueDate,gbc);

        RoundedButton save = new RoundedButton(
                "Save",
                new Color(76,175,80),
                new Color(56,142,60));

        RoundedButton cancel = new RoundedButton(
                "Cancel",
                new Color(244,67,54),
                new Color(211,47,47));

        save.setPreferredSize(new Dimension(120,40));
        cancel.setPreferredSize(new Dimension(120,40));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);

        buttonPanel.add(save);
        buttonPanel.add(cancel);

        gbc.gridx=0;
        gbc.gridy=4;
        gbc.gridwidth=2;

        panel.add(buttonPanel,gbc);

        add(panel);

        save.addActionListener(e -> {

            if(taskField.getText().trim().isEmpty()){

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a task."
                );

                return;

            }

            Task task = new Task(
                    0,
                    taskField.getText().trim(),
                    category.getSelectedItem().toString(),
                    priority.getSelectedItem().toString(),
                    "Pending",
                    dueDate.getText().trim()
            );

            TaskDAO dao = new TaskDAO();
            dao.addTask(task);

            JOptionPane.showMessageDialog(
                    this,
                    "Task Added Successfully!"
            );

            dispose();

        });

        cancel.addActionListener(e -> dispose());

    }

}