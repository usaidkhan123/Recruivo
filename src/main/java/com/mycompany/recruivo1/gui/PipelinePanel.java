package com.mycompany.recruivo1.gui;

import com.mycompany.recruivo1.models.Applicant;
import com.mycompany.recruivo1.utils.FileHandler;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Panel for managing the recruitment pipeline.
 */
public class PipelinePanel extends JPanel {
    private List<Applicant> applicants;
    private DefaultListModel<String> appliedModel;
    private DefaultListModel<String> shortlistedModel;
    private DefaultListModel<String> interviewedModel;
    private DefaultListModel<String> hiredModel;

    public PipelinePanel() {
        setLayout(new GridLayout(1, 4, 10, 0));
        loadData();
        initComponents();
    }

    private void loadData() {
        applicants = (List<Applicant>) FileHandler.loadData("data/applicants.dat");
        if (applicants == null) applicants = new ArrayList<>();
    }

    private void initComponents() {
        appliedModel = new DefaultListModel<>();
        shortlistedModel = new DefaultListModel<>();
        interviewedModel = new DefaultListModel<>();
        hiredModel = new DefaultListModel<>();

        add(createColumn("Applied", appliedModel, "Shortlisted"));
        add(createColumn("Shortlisted", shortlistedModel, "Interviewed"));
        add(createColumn("Interviewed", interviewedModel, "Hired"));
        add(createColumn("Hired", hiredModel, null));

        refreshLists();
    }

    private JPanel createColumn(String title, DefaultListModel<String> model, String nextStage) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(title));

        JList<String> list = new JList<>(model);
        panel.add(new JScrollPane(list), BorderLayout.CENTER);

        if (nextStage != null) {
            JButton moveBtn = new JButton("Move to " + nextStage + " ->");
            moveBtn.addActionListener(e -> {
                String selectedName = list.getSelectedValue();
                if (selectedName != null) {
                    moveApplicant(selectedName, nextStage);
                }
            });
            panel.add(moveBtn, BorderLayout.SOUTH);
        }

        return panel;
    }

    private void refreshLists() {
        appliedModel.clear();
        shortlistedModel.clear();
        interviewedModel.clear();
        hiredModel.clear();

        for (Applicant a : applicants) {
            switch (a.getStage()) {
                case "Applied" -> appliedModel.addElement(a.getName());
                case "Shortlisted" -> shortlistedModel.addElement(a.getName());
                case "Interviewed" -> interviewedModel.addElement(a.getName());
                case "Hired" -> hiredModel.addElement(a.getName());
            }
        }
    }

    private void moveApplicant(String name, String nextStage) {
        for (Applicant a : applicants) {
            if (a.getName().equals(name)) {
                a.setStage(nextStage);
                break;
            }
        }
        FileHandler.saveData("data/applicants.dat", applicants);
        refreshLists();
    }
}
