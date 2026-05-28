package com.mycompany.recruivo1.gui;

import com.mycompany.recruivo1.models.FullTimeJob;
import com.mycompany.recruivo1.models.InternshipJob;
import com.mycompany.recruivo1.models.JobPosting;
import com.mycompany.recruivo1.utils.FileHandler;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Panel for managing job postings.
 */
public class JobPostingsPanel extends JPanel {
    private List<JobPosting> jobs;
    private DefaultTableModel tableModel;
    private JTable table;

    public JobPostingsPanel() {
        setLayout(new BorderLayout());
        loadData();
        initComponents();
    }

    private void loadData() {
        jobs = (List<JobPosting>) FileHandler.loadData("data/jobs.dat");
        if (jobs == null) jobs = new ArrayList<>();
    }

    private void initComponents() {
        String[] columns = {"Title", "Type", "Required Skills", "Deadline", "Salary/Duration"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        refreshTable();

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        JButton addBtn = new JButton("Add Job");
        addBtn.addActionListener(e -> openAddJobDialog());
        btnPanel.add(addBtn);

        add(btnPanel, BorderLayout.SOUTH);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (JobPosting job : jobs) {
            String type = (job instanceof FullTimeJob) ? "Full-Time" : "Internship";
            String extra = (job instanceof FullTimeJob) 
                    ? String.valueOf(((FullTimeJob) job).getSalary()) 
                    : ((InternshipJob) job).getDuration();
            
            tableModel.addRow(new Object[]{
                job.getTitle(),
                type,
                String.join(", ", job.getRequiredSkills()),
                job.getDeadline(),
                extra
            });
        }
    }

    private void openAddJobDialog() {
        JDialog dialog = new JDialog((Frame) null, "Add Job Posting", true);
        dialog.setLayout(new GridLayout(6, 2, 10, 10));
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);

        JTextField titleField = new JTextField();
        JComboBox<String> typeCombo = new JComboBox<>(new String[]{"Full-Time", "Internship"});
        JTextField skillsField = new JTextField(); // Comma separated
        JTextField deadlineField = new JTextField();
        JTextField extraField = new JTextField(); // Salary or Duration
        JLabel extraLabel = new JLabel("Salary:");

        typeCombo.addActionListener(e -> {
            if (typeCombo.getSelectedItem().equals("Full-Time")) {
                extraLabel.setText("Salary:");
            } else {
                extraLabel.setText("Duration:");
            }
        });

        dialog.add(new JLabel("Title:"));
        dialog.add(titleField);
        dialog.add(new JLabel("Type:"));
        dialog.add(typeCombo);
        dialog.add(new JLabel("Skills (comma separated):"));
        dialog.add(skillsField);
        dialog.add(new JLabel("Deadline:"));
        dialog.add(deadlineField);
        dialog.add(extraLabel);
        dialog.add(extraField);

        JButton okBtn = new JButton("OK");
        okBtn.addActionListener(e -> {
            try {
                String title = titleField.getText();
                List<String> skills = Arrays.asList(skillsField.getText().split("\\s*,\\s*"));
                String deadline = deadlineField.getText();
                String type = (String) typeCombo.getSelectedItem();

                if (title.isEmpty() || deadline.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (type.equals("Full-Time")) {
                    double salary = Double.parseDouble(extraField.getText());
                    jobs.add(new FullTimeJob(title, skills, deadline, salary));
                } else {
                    String duration = extraField.getText();
                    jobs.add(new InternshipJob(title, skills, deadline, duration));
                }

                FileHandler.saveData("data/jobs.dat", jobs);
                refreshTable();
                dialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Invalid salary value.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        dialog.add(okBtn);
        dialog.setVisible(true);
    }
}
