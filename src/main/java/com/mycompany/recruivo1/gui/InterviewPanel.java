package com.mycompany.recruivo1.gui;

import com.mycompany.recruivo1.models.Applicant;
import com.mycompany.recruivo1.models.Interview;
import com.mycompany.recruivo1.utils.FileHandler;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Panel for scheduling and managing interviews.
 */
public class InterviewPanel extends JPanel {
    private List<Interview> interviews;
    private List<Applicant> applicants;
    private DefaultTableModel tableModel;
    private JTable table;

    public InterviewPanel() {
        setLayout(new BorderLayout());
        loadData();
        initComponents();
    }

    private void loadData() {
        interviews = (List<Interview>) FileHandler.loadData("data/interviews.dat");
        if (interviews == null) interviews = new ArrayList<>();

        applicants = (List<Applicant>) FileHandler.loadData("data/applicants.dat");
        if (applicants == null) applicants = new ArrayList<>();
    }

    private void initComponents() {
        String[] columns = {"Applicant", "Job", "Date", "Time", "Interviewer"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        refreshTable();

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Schedule New Interview"));

        JComboBox<String> applicantCombo = new JComboBox<>();
        for (Applicant a : applicants) applicantCombo.addItem(a.getName());

        JTextField dateField = new JTextField("2026-06-10");
        JTextField timeField = new JTextField("10:00 AM");
        JTextField interviewerField = new JTextField();

        formPanel.add(new JLabel("Select Applicant:"));
        formPanel.add(applicantCombo);
        formPanel.add(new JLabel("Date (YYYY-MM-DD):"));
        formPanel.add(dateField);
        formPanel.add(new JLabel("Time:"));
        formPanel.add(timeField);
        formPanel.add(new JLabel("Interviewer Name:"));
        formPanel.add(interviewerField);

        JButton bookBtn = new JButton("Book Interview");
        bookBtn.addActionListener(e -> {
            String applicantName = (String) applicantCombo.getSelectedItem();
            if (applicantName == null) {
                JOptionPane.showMessageDialog(this, "No applicant selected.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Applicant selectedApplicant = applicants.stream().filter(a -> a.getName().equals(applicantName)).findFirst().orElse(null);
            String jobTitle = (selectedApplicant != null) ? selectedApplicant.getAppliedJobTitle() : "Unknown";
            String date = dateField.getText();
            String time = timeField.getText();
            String interviewer = interviewerField.getText();

            if (interviewer.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter interviewer name.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Interview newInterview = new Interview(applicantName, jobTitle, date, time, interviewer);

            // Conflict Check
            boolean conflict = false;
            for (Interview existing : interviews) {
                if (newInterview.conflictsWith(existing)) {
                    conflict = true;
                    break;
                }
            }

            if (conflict) {
                JOptionPane.showMessageDialog(this, "Conflict detected: The interviewer is already booked at this time.", "Warning", JOptionPane.WARNING_MESSAGE);
            } else {
                interviews.add(newInterview);
                FileHandler.saveData("data/interviews.dat", interviews);
                refreshTable();
                JOptionPane.showMessageDialog(this, "Interview scheduled successfully!");
            }
        });

        add(formPanel, BorderLayout.SOUTH);
        add(bookBtn, BorderLayout.EAST); // Simple placement for now
        
        // Let's refine the SOUTH layout
        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(formPanel, BorderLayout.CENTER);
        southPanel.add(bookBtn, BorderLayout.SOUTH);
        add(southPanel, BorderLayout.SOUTH);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Interview i : interviews) {
            tableModel.addRow(new Object[]{
                i.getApplicantName(),
                i.getJobTitle(),
                i.getDate(),
                i.getTime(),
                i.getInterviewerName()
            });
        }
    }
}
