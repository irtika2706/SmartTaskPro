package components;

import javax.swing.*;
import java.awt.*;

public class StatsPanel extends JPanel {

    private JLabel totalLabel;
    private JLabel completedLabel;
    private JLabel pendingLabel;

    public StatsPanel() {

        setLayout(new FlowLayout(FlowLayout.CENTER,40,10));

        setBackground(new Color(245,247,250));

        totalLabel = new JLabel("📋 Total : 0");
        completedLabel = new JLabel("✅ Completed : 0");
        pendingLabel = new JLabel("⏳ Pending : 0");

        Font font = new Font("Segoe UI",Font.BOLD,15);

        totalLabel.setFont(font);
        completedLabel.setFont(font);
        pendingLabel.setFont(font);

        add(totalLabel);
        add(completedLabel);
        add(pendingLabel);

    }

}
