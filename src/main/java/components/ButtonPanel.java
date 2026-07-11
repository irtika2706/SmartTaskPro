package components;

import dao.TaskDAO;
import dialogs.AddTaskDialog;
import dialogs.EditTaskDialog;
import model.Task;

import javax.swing.*;
import java.awt.*;

public class ButtonPanel extends JPanel {

    private RoundedButton addButton;
    private RoundedButton editButton;
    private RoundedButton deleteButton;
    private RoundedButton completeButton;

    private TaskTable taskTable;

    public ButtonPanel(TaskTable taskTable) {

        this.taskTable = taskTable;

        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 15));
        setBackground(new Color(245,247,250));

        addButton = new RoundedButton(
                "➕ Add Task",
                new Color(33,150,243),
                new Color(25,118,210));

        editButton = new RoundedButton(
                "✏ Edit Task",
                new Color(255,152,0),
                new Color(245,124,0));

        deleteButton = new RoundedButton(
                "🗑 Delete",
                new Color(244,67,54),
                new Color(211,47,47));

        completeButton = new RoundedButton(
                "✔ Complete",
                new Color(76,175,80),
                new Color(56,142,60));

        RoundedButton[] buttons = {
                addButton,
                editButton,
                deleteButton,
                completeButton
        };

        for (RoundedButton button : buttons) {

            button.setPreferredSize(new Dimension(170,45));
            add(button);

        }

        // ================= ADD =================

        addButton.addActionListener(e -> {

            AddTaskDialog dialog = new AddTaskDialog();
            dialog.setVisible(true);

            taskTable.refreshTable();

        });

        // ================= EDIT =================

        editButton.addActionListener(e -> {

            Task task = taskTable.getSelectedTask();

            if(task == null){

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a task."
                );

                return;
            }

            EditTaskDialog dialog = new EditTaskDialog(task);

            dialog.setVisible(true);

            taskTable.refreshTable();

        });

        // ================= DELETE =================

        deleteButton.addActionListener(e -> {

            int id = taskTable.getSelectedTaskId();

            if(id == -1){

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a task."
                );

                return;
            }

            int option = JOptionPane.showConfirmDialog(
                    this,
                    "Delete selected task?",
                    "Confirm",
                    JOptionPane.YES_NO_OPTION
            );

            if(option == JOptionPane.YES_OPTION){

                TaskDAO dao = new TaskDAO();

                dao.deleteTask(id);

                taskTable.refreshTable();

                JOptionPane.showMessageDialog(
                        this,
                        "Task Deleted Successfully!"
                );

            }

        });

        // ================= COMPLETE =================

        completeButton.addActionListener(e -> {

            int id = taskTable.getSelectedTaskId();

            if(id == -1){

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a task."
                );

                return;
            }

            TaskDAO dao = new TaskDAO();

            dao.completeTask(id);

            taskTable.refreshTable();

            JOptionPane.showMessageDialog(
                    this,
                    "Task marked as Completed!"
            );

        });

    }

}