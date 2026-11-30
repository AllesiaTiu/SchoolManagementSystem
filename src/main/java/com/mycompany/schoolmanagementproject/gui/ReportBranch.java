package com.mycompany.schoolmanagementproject.gui;

import com.mycompany.schoolmanagementproject.designsupport.PieChartPanel;
import com.mycompany.schoolmanagementproject.designsupport.HogwartsTheme;
import com.mycompany.schoolmanagementproject.designsupport.BackgroundPanel;
import com.mycompany.schoolmanagementproject.manager.ReportManager;
import com.mycompany.schoolmanagementproject.model.StudentReport;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ReportBranch extends JFrame implements ActionListener {

    private ReportManager reportManager;
    private ArrayList<StudentReport> reportList;

    JButton students, courses, grades, transcript, report, attendance;

    JTextField txtSearch;
    JComboBox<String> cmbFilter;
    JButton btnFilter, btnExport, btnSearch;
    JLabel crestLogo, bannerLogo;

    DefaultTableModel reportModel;
    JTable reportTable;
    JScrollPane sp;
    PieChartPanel pieChartPanel;

    public ReportBranch() {
        setTitle("School Management System - Report Branch");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        setContentPane(new BackgroundPanel("/images/hogwarts_bg.jpg"));

        reportManager = new ReportManager();
        reportList = new ArrayList<>();

        crestLogo = new JLabel(HogwartsTheme.loadScaledIcon("/images/hogwarts_crest.png", 120, 120));
        crestLogo.setBounds(485, 0, 120, 120);
        add(crestLogo);

//        bannerLogo = new JLabel(HogwartsTheme.loadScaledIcon("/images/hogwarts_banner.png", 175, 130));
//        bannerLogo.setBounds(485, 0, 175, 130);
//        add(bannerLogo);

        students = new JButton("Students");
        students.setBounds(20, 145, 150, 46);
        HogwartsTheme.styleSidebarButton(students, false);
        add(students);

        courses = new JButton("Courses");
        courses.setBounds(20, 200, 150, 46);
        HogwartsTheme.styleSidebarButton(courses, false);
        add(courses);

        grades = new JButton("Grades");
        grades.setBounds(20, 255, 150, 46);
        HogwartsTheme.styleSidebarButton(grades, false);
        add(grades);

        transcript = new JButton("Transcript");
        transcript.setBounds(20, 310, 150, 46);
        HogwartsTheme.styleSidebarButton(transcript, false);
        add(transcript);

        report = new JButton("Report");
        report.setBounds(20, 365, 150, 46);
        HogwartsTheme.styleSidebarButton(report, true);
        add(report);

        attendance = new JButton("Attendance");
        attendance.setBounds(20, 420, 150, 46);
        HogwartsTheme.styleSidebarButton(attendance, false);
        add(attendance);

        JLabel reportTitle = new JLabel("Academic Performance Reports");
        reportTitle.setBounds(20, 0, 280, 30);
        HogwartsTheme.styleBannerTitle(reportTitle);

        JPanel panelTitle = HogwartsTheme.createBannerPanel();
        panelTitle.setBounds(180, 135, 780, 30);
        panelTitle.add(reportTitle);
        add(panelTitle);

        JLabel lblSearch = new JLabel("Search Name:");
        lblSearch.setBounds(180, 175, 90, 25);
        add(lblSearch);

        txtSearch = new JTextField();
        txtSearch.setBounds(275, 175, 140, 25);
        add(txtSearch);

        btnSearch = new JButton("Binary Search");
        btnSearch.setBounds(420, 175, 120, 25);
        btnSearch.addActionListener(this);
        HogwartsTheme.styleActionButton(btnSearch);
        add(btnSearch);

        JLabel lblFilter = new JLabel("Status:");
        lblFilter.setBounds(550, 175, 50, 25);
        add(lblFilter);

        cmbFilter = new JComboBox<>(new String[]{"All", "Dean's Lister", "Passed", "Warning / Failed", "No Grade"});
        cmbFilter.setBounds(600, 175, 120, 25);
        add(cmbFilter);

        btnFilter = new JButton("Filter");
        btnFilter.setBounds(725, 175, 75, 25);
        btnFilter.addActionListener(this);
        HogwartsTheme.styleActionButton(btnFilter);
        add(btnFilter);

        btnExport = new JButton("Export CSV");
        btnExport.setBounds(840, 175, 120, 25);
        btnExport.addActionListener(this);
        HogwartsTheme.styleActionButton(btnExport);
        add(btnExport);

        // Left: Performance Table
        String[] columns = {"Student ID", "Name", "Program", "GWA", "Status"};
        reportModel = new DefaultTableModel(columns, 0);

        reportTable = new JTable(reportModel);
        sp = new JScrollPane(reportTable);
        sp.setBounds(180, 212, 505, 430);
        HogwartsTheme.styleTable(reportTable, sp);
        add(sp);

        // Right: Student Statistics Pie Graph Card
        JPanel chartCard = HogwartsTheme.createCardPanel();
        chartCard.setBounds(695, 212, 265, 430);

        JPanel chartHeader = HogwartsTheme.createBannerPanel();
        chartHeader.setBounds(0, 0, 265, 30);
        JLabel chartTitle = new JLabel("Student Statistics", SwingConstants.CENTER);
        chartTitle.setBounds(0, 0, 265, 30);
        HogwartsTheme.styleBannerTitle(chartTitle);
        chartHeader.add(chartTitle);
        chartCard.add(chartHeader);

        pieChartPanel = new PieChartPanel();
        pieChartPanel.setBounds(5, 35, 255, 390);
        chartCard.add(pieChartPanel);
        add(chartCard);

        HogwartsTheme.applyComponentTheme(getContentPane());

        students.addActionListener(this);
        courses.addActionListener(this);
        grades.addActionListener(this);
        transcript.addActionListener(this);
        report.addActionListener(this);
        attendance.addActionListener(this);

        loadReportsFromDatabase();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == students) {
            new StudentBranch().setVisible(true);
            this.dispose();
        } else if (e.getSource() == courses) {
            new CourseBranch().setVisible(true);
            this.dispose();
        } else if (e.getSource() == grades) {
            new GradesBranch().setVisible(true);
            this.dispose();
        } else if (e.getSource() == attendance) {
            new AttendanceBranch().setVisible(true);
            this.dispose();
        } else if (e.getSource() == transcript) {
            new TranscriptBranch().setVisible(true);
            this.dispose();
        }

        if (e.getSource() == btnSearch) {
            String query = txtSearch.getText().trim();
            if (query.isEmpty()) {
                loadReportsFromDatabase();
                return;
            }

            reportList = reportManager.getAllReports();
            reportManager.sortReportsByName(reportList);

            int foundIdx = reportManager.binarySearchByName(reportList, query);

            if (foundIdx != -1) {
                ArrayList<StudentReport> singleMatch = new ArrayList<>();
                singleMatch.add(reportList.get(foundIdx));
                refreshTable(singleMatch);
                JOptionPane.showMessageDialog(this, "Student found via Binary Search at sorted position [" + foundIdx + "]!");
            } else {
                JOptionPane.showMessageDialog(this, "Student '" + query + "' not found in reports (Binary Search).");
                loadReportsFromDatabase();
            }
        }

        if (e.getSource() == btnFilter) {
            String selectedStatus = cmbFilter.getSelectedItem().toString();
            reportList = reportManager.filterByStatus(selectedStatus);
            refreshTable(reportList);
        }

        if (e.getSource() == btnExport) {
            if (reportList.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No records to export.");
                return;
            }

            boolean ok = reportManager.exportToCSV("Student_Report.csv", reportList);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Report exported successfully to Student_Report.csv in your project folder!");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to export report.");
            }
        }
    }

    private void loadReportsFromDatabase() {
        reportList = reportManager.getAllReports();
        refreshTable(reportList);
        pieChartPanel.updateStats(reportList);
    }

    private void refreshTable(ArrayList<StudentReport> list) {
        reportModel.setRowCount(0);
        for (StudentReport r : list) {
            String gwaStr = (r.getGwa() > 0.0) ? String.format("%.2f", r.getGwa()) : "N/A";
            reportModel.addRow(new Object[]{
                r.getStudentId(),
                r.getName(),
                r.getProgram(),
                gwaStr,
                r.getStatus()
            });
        }
    }
}