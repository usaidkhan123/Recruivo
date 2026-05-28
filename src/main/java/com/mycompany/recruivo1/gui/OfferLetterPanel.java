package com.mycompany.recruivo1.gui;

import com.mycompany.recruivo1.models.Applicant;
import com.mycompany.recruivo1.models.FullTimeJob;
import com.mycompany.recruivo1.models.JobPosting;
import com.mycompany.recruivo1.models.OfferLetter;
import com.mycompany.recruivo1.utils.FileHandler;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Panel for generating and previewing offer letters.
 */
public class OfferLetterPanel extends JPanel {
    private List<Applicant> applicants;
    private List<JobPosting> jobs;
    private DefaultListModel<String> hiredModel;
    private JList<String> hiredList;
    private JTextArea previewArea;

    public OfferLetterPanel() {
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
        hiredModel = new DefaultListModel<>();
        hiredList = new JList<>(hiredModel);
        hiredList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        hiredList.setBorder(BorderFactory.createTitledBorder("Hired Applicants"));

        previewArea = new JTextArea();
        previewArea.setEditable(false);
        previewArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        previewArea.setBorder(BorderFactory.createTitledBorder("Letter Preview"));

        hiredList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showPreview();
            }
        });

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, new JScrollPane(hiredList), new JScrollPane(previewArea));
        splitPane.setDividerLocation(250);
        add(splitPane, BorderLayout.CENTER);

        JButton saveBtn = new JButton("Save to File");
        saveBtn.addActionListener(e -> saveLetter());
        add(saveBtn, BorderLayout.SOUTH);

        refreshList();
    }

    private void refreshList() {
        hiredModel.clear();
        for (Applicant a : applicants) {
            if ("Hired".equals(a.getStage())) {
                hiredModel.addElement(a.getName());
            }
        }
    }

    private void showPreview() {
        String name = hiredList.getSelectedValue();
        if (name == null) {
            previewArea.setText("");
            return;
        }

        Applicant a = applicants.stream().filter(app -> app.getName().equals(name)).findFirst().orElse(null);
        if (a != null) {
            JobPosting job = jobs.stream().filter(j -> j.getTitle().equals(a.getAppliedJobTitle())).findFirst().orElse(null);
            double salary = (job instanceof FullTimeJob) ? ((FullTimeJob) job).getSalary() : 0;
            
            OfferLetter offer = new OfferLetter(a.getName(), a.getAppliedJobTitle(), "Engineering", "2026-07-01", salary);
            previewArea.setText(offer.generateContent());
        }
    }

    private void saveLetter() {
        String name = hiredList.getSelectedValue();
        String content = previewArea.getText();

        if (name == null || content.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a hired applicant first.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        FileHandler.saveOfferLetter(name, content);
        JOptionPane.showMessageDialog(this, "Offer letter saved to output/offers/" + name + "_OfferLetter.txt");
    }
}
