package components;

import dao.TaskDAO;
import model.Task;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

public class StatisticsPanel extends JPanel {

    private JLabel totalValue;
    private JLabel pendingValue;
    private JLabel completedValue;

    public StatisticsPanel() {

        setLayout(new GridLayout(1, 3, 20, 0));
        setBackground(new Color(245, 247, 250));
        setBorder(new EmptyBorder(10, 20, 10, 20));

        add(createCard("📋 Total Tasks", new Color(33, 150, 243)));
        add(createCard("🟡 Pending", new Color(255, 193, 7)));
        add(createCard("🟢 Completed", new Color(76, 175, 80)));

        refreshStatistics();
    }

    private JPanel createCard(String title, Color color) {

        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(color, 2, true));
        card.setPreferredSize(new Dimension(220, 90));

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        titleLabel.setForeground(color);

        JLabel valueLabel = new JLabel("0", SwingConstants.CENTER);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));

        if (title.contains("Total")) {
            totalValue = valueLabel;
        } else if (title.contains("Pending")) {
            pendingValue = valueLabel;
        } else {
            completedValue = valueLabel;
        }

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    public void refreshStatistics() {

        TaskDAO dao = new TaskDAO();
        ArrayList<Task> tasks = dao.getAllTasks();

        int total = tasks.size();
        int pending = 0;
        int completed = 0;

        for (Task task : tasks) {

            if ("Pending".equalsIgnoreCase(task.getStatus())) {
                pending++;
            } else if ("Completed".equalsIgnoreCase(task.getStatus())) {
                completed++;
            }

        }

        totalValue.setText(String.valueOf(total));
        pendingValue.setText(String.valueOf(pending));
        completedValue.setText(String.valueOf(completed));
    }
}