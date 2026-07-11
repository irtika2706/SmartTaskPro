package ui;

import components.ButtonPanel;
import components.SearchPanel;
import components.StatisticsPanel;
import components.TaskTable;
import dao.TaskDAO;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;

public class Dashboard extends JFrame {

    private SearchPanel searchPanel;
    private StatisticsPanel statisticsPanel;
    private TaskTable taskTable;
    private ButtonPanel buttonPanel;

    public Dashboard() {

        setTitle("SmartTask Pro");
        setSize(1100, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ================= MENU BAR =================

        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenu helpMenu = new JMenu("Help");

        JMenuItem exitItem = new JMenuItem("Exit");
        JMenuItem aboutItem = new JMenuItem("About SmartTask Pro");

        exitItem.addActionListener(e -> System.exit(0));

        aboutItem.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                    this,
                    """
                    SmartTask Pro 

                    Developed by:
                    Irtika Chaudhary

                    Technologies Used:
                    • Java Swing
                    • SQLite
                    • Maven

                    Features:
                    • Add Task
                    • Edit Task
                    • Delete Task
                    • Complete Task
                    • Live Search
                    • Priority Filter
                    • Statistics Dashboard

                    """,
                    "About SmartTask Pro",
                    JOptionPane.INFORMATION_MESSAGE
            );

        });

        fileMenu.add(exitItem);
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);

        // ================= MAIN PANEL =================

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(245, 247, 250));

        // ================= HEADER =================

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(new Color(76, 175, 80));
        header.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        JLabel title = new JLabel("SMARTTASK PRO");
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 36));

        JLabel subtitle = new JLabel("Organize Your Tasks Efficiently");
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitle.setForeground(new Color(235, 235, 235));
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 17));

        header.add(title);
        header.add(Box.createVerticalStrut(5));
        header.add(subtitle);

        // ================= CONTENT =================

        JPanel content = new JPanel();
        content.setBackground(new Color(245, 247, 250));
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        searchPanel = new SearchPanel();
        statisticsPanel = new StatisticsPanel();
        taskTable = new TaskTable();
        buttonPanel = new ButtonPanel(taskTable);

        content.add(searchPanel);
        content.add(Box.createVerticalStrut(20));

        content.add(statisticsPanel);
        content.add(Box.createVerticalStrut(20));

        content.add(taskTable);
        content.add(Box.createVerticalStrut(20));

        content.add(buttonPanel);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(content, BorderLayout.CENTER);

        add(mainPanel);

        // ================= SEARCH =================

        searchPanel.getSearchField().getDocument().addDocumentListener(new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                search();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                search();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                search();
            }

        });

        // ================= FILTER =================

        searchPanel.getPriorityBox().addActionListener(e -> search());

    }

    // ================= SEARCH METHOD =================

    private void search() {

        String keyword = searchPanel.getSearchField().getText().trim();

        String priority = searchPanel
                .getPriorityBox()
                .getSelectedItem()
                .toString();

        TaskDAO dao = new TaskDAO();

        taskTable.loadTasks(
                dao.searchTasks(keyword, priority)
        );

        statisticsPanel.refreshStatistics();

    }

}