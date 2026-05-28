package com.mycompany.recruivo1.gui;

import com.mycompany.recruivo1.models.Applicant;
import com.mycompany.recruivo1.models.JobPosting;
import com.mycompany.recruivo1.utils.FileHandler;
import com.mycompany.recruivo1.utils.ScoringEngine;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Panel for managing applicants.
 */
public class ApplicantsPanel extends JPanel {
    private List<Applicant> applicants;
    private List<JobPosting> jobs;
    private DefaultTableModel tableModel;
    private JTable table;

    public ApplicantsPanel() {
        setLayout(new BorderLayout());
        loadData();
        initComponents();
    }

    private void loadData() {
        applicants = (List<Applicant>) FileHandler.loadData("data/applicants.dat");
        if (applicants == null) applicants = new ArrayList<>();

        jobs = (List<JobPosting>) FileHandler.loadData("data/jobs.dat");
        if (jobs == null) jobs = new ArrayList<>();
    }

    private void initComponents() {
        String[] columns = {"Name", "Email", "Applied Job", "Score", "Stage"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        refreshTable();

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        JButton addBtn = new JButton("Add Applicant");
        addBtn.addActionListener(e -> openAddApplicantDialog());
        btnPanel.add(addBtn);

        add(btnPanel, BorderLayout.SOUTH);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Applicant a : applicants) {
            tableModel.addRow(new Object[]{
                a.getName(),
                a.getEmail(),
                a.getAppliedJobTitle(),
                String.format("%.2f%%", a.getScore()),
                a.getStage()
            });
        }
    }

    private void openAddApplicantDialog() {
        if (jobs.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please add some job postings first.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JDialog dialog = new JDialog((Frame) null, "Add Applicant", true);
        dialog.setLayout(new GridLayout(7, 2, 10, 10));
        dialog.setSize(450, 400);
        dialog.setLocationRelativeTo(this);

        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField skillsField = new JTextField();
        JTextField eduField = new JTextField();
        JComboBox<String> jobCombo = new JComboBox<>();
        for (JobPosting job : jobs) jobCombo.addItem(job.getTitle());

        dialog.add(new JLabel("Name:"));
        dialog.add(nameField);
        dialog.add(new JLabel("Email:"));
        dialog.add(emailField);
        dialog.add(new JLabel("Phone:"));
        dialog.add(phoneField);
        dialog.add(new JLabel("Skills (comma separated):"));
        dialog.add(skillsField);
        dialog.add(new JLabel("Education:"));
        dialog.add(eduField);
        dialog.add(new JLabel("Job Posting:"));
        dialog.add(jobCombo);

        JButton okBtn = new JButton("OK");
        okBtn.addActionListener(e -> {
            String name = nameField.getText();
            String email = emailField.getText();
            String phone = phoneField.getText();
            String skillsStr = skillsField.getText();
            String edu = eduField.getText();
            String jobTitle = (String) jobCombo.getSelectedItem();

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || skillsStr.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Please fill all required fields.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Simple validation
            if (!email.contains("@") || !email.contains(".")) {
                JOptionPane.showMessageDialog(dialog, "Invalid email address.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!phone.matches("\\d{10,13}")) {
                JOptionPane.showMessageDialog(dialog, "Phone must be 10-13 digits.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            List<String> skills = Arrays.asList(skillsStr.split("\\s*,\\s*"));
            Applicant newApplicant = new Applicant(name, email, phone, skills, edu, jobTitle);
            
            // Calculate Score
            JobPosting selectedJob = jobs.stream().filter(j -> j.getTitle().equals(jobTitle)).findFirst().orElse(null);
            newApplicant.setScore(ScoringEngine.score(newApplicant, selectedJob));

            applicants.add(newApplicant);
            FileHandler.saveData("data/applicants.dat", applicants);
            refreshTable();
            dialog.dispose();
        });

        dialog.add(okBtn);
        dialog.setVisible(true);
    }
}
