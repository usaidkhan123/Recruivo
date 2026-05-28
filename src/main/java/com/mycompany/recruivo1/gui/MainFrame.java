package com.mycompany.recruivo1.gui;

import javax.swing.*;
import java.awt.*;

/**
 * The main frame of the Recruivo application.
 */
public class MainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel contentArea;

    public MainFrame() {
        setTitle("Recruivo - Recruitment Management System");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        cardLayout = new CardLayout();
        contentArea = new JPanel(cardLayout);

        // Sidebar
        JPanel sidebar = buildSidebar();
        add(sidebar, BorderLayout.WEST);

        // Initializing panels (Placeholders for now)
        contentArea.add(new DashboardPanel(), "Dashboard");
        contentArea.add(new JobPostingsPanel(), "Jobs");
        contentArea.add(new ApplicantsPanel(), "Applicants");
        contentArea.add(new PipelinePanel(), "Pipeline");
        contentArea.add(new InterviewPanel(), "Interviews");
        contentArea.add(new OfferLetterPanel(), "Offers");
        contentArea.add(new AnalyticsPanel(), "Analytics");

        add(contentArea, BorderLayout.CENTER);
    }

    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setPreferredSize(new Dimension(200, 0));
        sidebar.setBackground(new Color(30, 30, 40));

        String[] screens = {"Dashboard", "Jobs", "Applicants", "Pipeline", "Interviews", "Offers", "Analytics"};
        
        // Add Title/Logo area
        JLabel titleLabel = new JLabel(" RECRUIVO");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 30, 10));
        sidebar.add(titleLabel);

        for (String name : screens) {
            JButton btn = new JButton(name);
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setMaximumSize(new Dimension(200, 50));
            btn.setFont(new Font("Arial", Font.PLAIN, 16));
            btn.setForeground(Color.WHITE);
            btn.setBackground(new Color(30, 30, 40));
            btn.setFocusPainted(false);
            btn.setBorderPainted(false);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

            btn.addActionListener(e -> cardLayout.show(contentArea, name));
            
            // Hover effect
            btn.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    btn.setBackground(new Color(50, 50, 60));
                }
                public void mouseExited(java.awt.event.MouseEvent evt) {
                    btn.setBackground(new Color(30, 30, 40));
                }
            });

            sidebar.add(btn);
            sidebar.add(Box.createRigidArea(new Dimension(0, 5)));
        }

        return sidebar;
    }
}
