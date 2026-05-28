package com.mycompany.recruivo1.gui;

import com.mycompany.recruivo1.models.Applicant;
import com.mycompany.recruivo1.models.Interview;
import com.mycompany.recruivo1.models.JobPosting;
import com.mycompany.recruivo1.utils.FileHandler;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * Dashboard screen showing statistics and a custom bar chart.
 */
public class DashboardPanel extends JPanel {
    private List<JobPosting> jobs;
    private List<Applicant> applicants;
    private List<Interview> interviews;

    public DashboardPanel() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        loadData();
        initComponents();
    }

    private void loadData() {
        jobs = (List<JobPosting>) FileHandler.loadData("data/jobs.dat");
        if (jobs == null) jobs = new ArrayList<>();

        applicants = (List<Applicant>) FileHandler.loadData("data/applicants.dat");
        if (applicants == null) applicants = new ArrayList<>();

        interviews = (List<Interview>) FileHandler.loadData("data/interviews.dat");
        if (interviews == null) interviews = new ArrayList<>();
    }

    private void initComponents() {
        // Stats Panel
        JPanel statsPanel = new JPanel(new GridLayout(1, 3, 20, 0));
        statsPanel.setBackground(Color.WHITE);
        statsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        statsPanel.add(createStatCard("Total Jobs", String.valueOf(jobs.size()), new Color(52, 152, 219)));
        statsPanel.add(createStatCard("Total Applicants", String.valueOf(applicants.size()), new Color(46, 204, 113)));
        statsPanel.add(createStatCard("Interviews", String.valueOf(interviews.size()), new Color(155, 89, 182)));

        add(statsPanel, BorderLayout.NORTH);

        // Chart Panel
        JPanel chartContainer = new JPanel(new BorderLayout());
        chartContainer.setBackground(Color.WHITE);
        chartContainer.setBorder(BorderFactory.createTitledBorder("Applicants by Stage"));
        
        BarChartPanel barChart = new BarChartPanel();
        chartContainer.add(barChart, BorderLayout.CENTER);
        
        add(chartContainer, BorderLayout.CENTER);
    }

    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(color);
        card.setPreferredSize(new Dimension(200, 100));

        JLabel titleLbl = new JLabel(title);
        titleLbl.setForeground(Color.WHITE);
        titleLbl.setFont(new Font("Arial", Font.BOLD, 16));
        titleLbl.setHorizontalAlignment(JLabel.CENTER);
        titleLbl.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        JLabel valueLbl = new JLabel(value);
        valueLbl.setForeground(Color.WHITE);
        valueLbl.setFont(new Font("Arial", Font.BOLD, 36));
        valueLbl.setHorizontalAlignment(JLabel.CENTER);

        card.add(titleLbl, BorderLayout.NORTH);
        card.add(valueLbl, BorderLayout.CENTER);

        return card;
    }

    /**
     * Inner class for the custom bar chart.
     */
    private class BarChartPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            String[] stages = {"Applied", "Shortlisted", "Interviewed", "Hired"};
            Map<String, Integer> counts = new HashMap<>();
            for (String s : stages) counts.put(s, 0);
            for (Applicant a : applicants) {
                counts.put(a.getStage(), counts.getOrDefault(a.getStage(), 0) + 1);
            }

            int[] data = {counts.get("Applied"), counts.get("Shortlisted"), counts.get("Interviewed"), counts.get("Hired")};
            Color[] colors = {new Color(52, 152, 219), new Color(46, 204, 113), new Color(241, 196, 15), new Color(231, 76, 60)};

            int padding = 50;
            int width = getWidth() - 2 * padding;
            int height = getHeight() - 2 * padding;
            int barWidth = width / (data.length * 2);
            int x = padding + barWidth;

            int maxVal = 0;
            for (int v : data) if (v > maxVal) maxVal = v;
            if (maxVal == 0) maxVal = 1;

            for (int i = 0; i < data.length; i++) {
                int barHeight = (int) ((double) data[i] / maxVal * (height - 20));
                g2.setColor(colors[i]);
                g2.fillRect(x, padding + (height - barHeight), barWidth, barHeight);
                
                g2.setColor(Color.BLACK);
                g2.drawRect(x, padding + (height - barHeight), barWidth, barHeight);
                
                g2.drawString(stages[i], x - 10, padding + height + 20);
                g2.drawString(String.valueOf(data[i]), x + barWidth / 2 - 5, padding + height - barHeight - 5);
                
                x += 2 * barWidth;
            }
        }
    }
}
