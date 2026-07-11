package components;

import javax.swing.*;
import java.awt.*;

public class SearchPanel extends JPanel {

    private JTextField searchField;
    private JComboBox<String> priorityBox;

    public SearchPanel() {

        setLayout(new FlowLayout(FlowLayout.LEFT));

        setBackground(new Color(245,247,250));

        JLabel searchLabel = new JLabel("🔍 Search:");

        searchField = new JTextField(20);

        JLabel priorityLabel = new JLabel("Priority:");

        priorityBox = new JComboBox<>(
                new String[]{
                        "All",
                        "High",
                        "Medium",
                        "Low"
                }
        );

        add(searchLabel);
        add(searchField);

        add(Box.createHorizontalStrut(20));

        add(priorityLabel);
        add(priorityBox);

    }

    public JTextField getSearchField() {
        return searchField;
    }

    public JComboBox<String> getPriorityBox() {
        return priorityBox;
    }

}