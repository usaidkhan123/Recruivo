package com.mycompany.recruivo1.gui;

import com.mycompany.recruivo1.models.Applicant;
import com.mycompany.recruivo1.utils.FileHandler;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * Panel for advanced analytics showing custom charts.
 */
public class AnalyticsPanel extends JPanel {
    private List<Applicant> applicants;

    public AnalyticsPanel() {
        setLayout(new GridLayout(1, 2, 20, 0));
        setBackground(Color.WHITE);
        loadData();
        initComponents();
    }

    private void loadData() {
        applicants = (List<Applicant>) FileHandler.loadData("data/applicants.dat");
        if (applicants == null) applicants = new ArrayList<>();
    }

    private void initComponents() {
        add(new BarChartPanel());
        add(new PieChartPanel());
    }

    /**
     * Bar chart: Applicant count per stage.
     */
    private class BarChartPanel extends JPanel {
        public BarChartPanel() {
            setBorder(BorderFactory.createTitledBorder("Applicants per Stage"));
            setBackground(Color.WHITE);
        }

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

            int padding = 60;
            int width = getWidth() - 2 * padding;
            int height = getHeight() - 2 * padding;
            int barWidth = width / (data.length * 2);
            int x = padding + barWidth / 2;

            int maxVal = 0;
            for (int v : data) if (v > maxVal) maxVal = v;
            if (maxVal == 0) maxVal = 1;

            for (int i = 0; i < data.length; i++) {
                int barHeight = (int) ((double) data[i] / maxVal * (height - 40));
                g2.setColor(colors[i]);
                g2.fillRect(x, padding + (height - barHeight), barWidth, barHeight);
                
                g2.setColor(Color.BLACK);
                g2.drawRect(x, padding + (height - barHeight), barWidth, barHeight);
                
                g2.setFont(new Font("Arial", Font.PLAIN, 10));
                g2.drawString(stages[i], x - 10, padding + height + 20);
                g2.drawString(String.valueOf(data[i]), x + barWidth / 2 - 5, padding + height - barHeight - 5);
                
                x += 2 * barWidth;
            }
        }
    }

    /**
     * Pie chart: Hired vs In-Progress.
     */
    private class PieChartPanel extends JPanel {
        public PieChartPanel() {
            setBorder(BorderFactory.createTitledBorder("Hiring Proportions"));
            setBackground(Color.WHITE);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int hired = 0;
            int inProgress = 0;

            for (Applicant a : applicants) {
                if ("Hired".equals(a.getStage())) hired++;
                else inProgress++;
            }

            int total = hired + inProgress;
            if (total == 0) {
                g2.drawString("No data available", getWidth() / 2 - 40, getHeight() / 2);
                return;
            }

            double hiredAngle = 360.0 * hired / total;
            double inProgressAngle = 360.0 * inProgress / total;

            int size = Math.min(getWidth(), getHeight()) - 100;
            int x = (getWidth() - size) / 2;
            int y = (getHeight() - size) / 2;

            g2.setColor(new Color(231, 76, 60)); // Hired
            g2.fillArc(x, y, size, size, 0, (int) hiredAngle);

            g2.setColor(new Color(52, 152, 219)); // In Progress
            g2.fillArc(x, y, size, size, (int) hiredAngle, (int) inProgressAngle);

            // Legend
            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.PLAIN, 12));
            g2.fillRect(padding(), getHeight() - 40, 15, 15);
            g2.setColor(new Color(231, 76, 60));
            g2.fillRect(padding(), getHeight() - 40, 15, 15);
            g2.setColor(Color.BLACK);
            g2.drawString("Hired (" + hired + ")", padding() + 20, getHeight() - 28);

            g2.setColor(new Color(52, 152, 219));
            g2.fillRect(padding() + 100, getHeight() - 40, 15, 15);
            g2.setColor(Color.BLACK);
            g2.drawString("In Progress (" + inProgress + ")", padding() + 120, getHeight() - 28);
        }

        private int padding() { return 20; }
    }
}
