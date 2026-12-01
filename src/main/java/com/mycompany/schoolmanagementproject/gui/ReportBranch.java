package com.mycompany.schoolmanagementproject.gui;

import com.mycompany.schoolmanagementproject.datastructures.BinarySearch;
import com.mycompany.schoolmanagementproject.datastructures.LinearSearch;
import com.mycompany.schoolmanagementproject.designsupport.BackgroundPanel;
import com.mycompany.schoolmanagementproject.designsupport.HogwartsTheme;
import com.mycompany.schoolmanagementproject.designsupport.PieChartPanel;
import com.mycompany.schoolmanagementproject.manager.ReportManager;
import com.mycompany.schoolmanagementproject.model.StudentReport;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;

public class ReportBranch extends JFrame implements ActionListener {

    private ReportManager reportManager;
    private ArrayList<StudentReport> reportList;

    private JButton studentsButton, coursesButton, gradesButton;
    private JButton transcriptButton, reportButton, attendanceButton, logoutButton;

    private JPanel titlePanel, chartCard, chartHeader;
    private JTextField searchTextField;
    private JComboBox<String> statusFilterComboBox;
    private JButton filterButton, exportButton, searchButton;
    private JLabel crestLogo, reportTitle, searchLabel;
    private JLabel filterLabel, chartTitle;

    private DefaultTableModel reportModel;
    private JTable reportTable;
    private JScrollPane reportScrollPane;
    private PieChartPanel pieChartPanel;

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

        studentsButton = new JButton("Students");
        studentsButton.setBounds(20, 145, 150, 46);
        HogwartsTheme.styleSidebarButton(studentsButton, false);
        add(studentsButton);

        coursesButton = new JButton("Courses");
        coursesButton.setBounds(20, 200, 150, 46);
        HogwartsTheme.styleSidebarButton(coursesButton, false);
        add(coursesButton);

        gradesButton = new JButton("Grades");
        gradesButton.setBounds(20, 255, 150, 46);
        HogwartsTheme.styleSidebarButton(gradesButton, false);
        add(gradesButton);

        transcriptButton = new JButton("Transcript");
        transcriptButton.setBounds(20, 310, 150, 46);
        HogwartsTheme.styleSidebarButton(transcriptButton, false);
        add(transcriptButton);

        reportButton = new JButton("Report");
        reportButton.setBounds(20, 365, 150, 46);
        HogwartsTheme.styleSidebarButton(reportButton, true);
        add(reportButton);

        attendanceButton = new JButton("Attendance");
        attendanceButton.setBounds(20, 420, 150, 46);
        HogwartsTheme.styleSidebarButton(attendanceButton, false);
        add(attendanceButton);

        reportTitle = new JLabel("Academic Performance Reports");
        reportTitle.setBounds(20, 0, 280, 30);
        HogwartsTheme.styleBannerTitle(reportTitle);

        titlePanel = HogwartsTheme.createBannerPanel();
        titlePanel.setBounds(180, 135, 780, 30);
        titlePanel.add(reportTitle);
        add(titlePanel);

        searchLabel = new JLabel("ID / Name:");
        searchLabel.setBounds(180, 175, 75, 25);
        add(searchLabel);

        searchTextField = new JTextField();
        searchTextField.setBounds(255, 175, 160, 25);
        searchTextField.setToolTipText("Type full/partial Student ID or Name and press Enter");
        searchTextField.addActionListener(e -> performSmartSearch());
        add(searchTextField);

        searchButton = new JButton("Binary Search");
        searchButton.setBounds(420, 175, 120, 25);
        searchButton.addActionListener(this);
        HogwartsTheme.styleActionButton(searchButton);
        add(searchButton);

        filterLabel = new JLabel("Status:");
        filterLabel.setBounds(550, 175, 50, 25);
        add(filterLabel);

        statusFilterComboBox = new JComboBox<>(new String[]{
            "All", "Dean's Lister", "Passed", "Warning / Failed", "No Grade"
        });
        statusFilterComboBox.setBounds(600, 175, 120, 25);
        statusFilterComboBox.addActionListener(this);
        add(statusFilterComboBox);

        filterButton = new JButton("Filter");
        filterButton.setBounds(725, 175, 75, 25);
        filterButton.addActionListener(this);
        HogwartsTheme.styleActionButton(filterButton);
        add(filterButton);

        exportButton = new JButton("Export CSV");
        exportButton.setBounds(840, 175, 120, 25);
        exportButton.addActionListener(this);
        HogwartsTheme.styleActionButton(exportButton);
        add(exportButton);

        reportModel = new DefaultTableModel(
                new String[]{"Student ID", "Name", "Program", "GWA", "Status"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        reportTable = new JTable(reportModel);
        reportScrollPane = new JScrollPane(reportTable);
        reportScrollPane.setBounds(180, 212, 505, 430);
        HogwartsTheme.styleTable(reportTable, reportScrollPane);
        add(reportScrollPane);

        chartCard = HogwartsTheme.createCardPanel();
        chartCard.setBounds(695, 212, 265, 430);

        chartHeader = HogwartsTheme.createBannerPanel();
        chartHeader.setBounds(0, 0, 265, 30);

        chartTitle = new JLabel("Student Statistics", SwingConstants.CENTER);
        chartTitle.setBounds(0, 0, 265, 30);
        HogwartsTheme.styleBannerTitle(chartTitle);
        chartHeader.add(chartTitle);
        chartCard.add(chartHeader);

        pieChartPanel = new PieChartPanel();
        pieChartPanel.setBounds(5, 35, 255, 390);
        chartCard.add(pieChartPanel);
        add(chartCard);

        HogwartsTheme.applyComponentTheme(getContentPane());

        logoutButton = new JButton("Logout");
        logoutButton.setBounds(20, 595, 150, 44);
        logoutButton.setFont(new Font("Georgia", Font.BOLD, 13));
        logoutButton.setBackground(new Color(125, 28, 28));
        logoutButton.setForeground(new Color(248, 242, 228));
        logoutButton.setFocusPainted(false);
        logoutButton.setOpaque(true);
        logoutButton.setBorder(new LineBorder(new Color(220, 110, 110), 1));
        logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutButton.addActionListener(this);
        add(logoutButton);

        studentsButton.addActionListener(this);
        coursesButton.addActionListener(this);
        gradesButton.addActionListener(this);
        transcriptButton.addActionListener(this);
        reportButton.addActionListener(this);
        attendanceButton.addActionListener(this);

        loadReportsFromDatabase();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == studentsButton) {
            navigateTo(new StudentBranch());
        } else if (e.getSource() == coursesButton) {
            navigateTo(new CourseBranch());
        } else if (e.getSource() == gradesButton) {
            navigateTo(new GradesBranch());
        } else if (e.getSource() == attendanceButton) {
            navigateTo(new AttendanceBranch());
        } else if (e.getSource() == transcriptButton) {
            navigateTo(new TranscriptBranch());
        } else if (e.getSource() == logoutButton) {
            logout();
        }

        if (e.getSource() == searchButton) {
            performSmartSearch();
        }

        if (e.getSource() == filterButton || e.getSource() == statusFilterComboBox) {
            String selectedStatus = statusFilterComboBox.getSelectedItem().toString();
            reportList = reportManager.filterByStatus(selectedStatus);
            refreshTable(reportList);
        }

        if (e.getSource() == exportButton) {
            if (reportList.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No records to export.");
                return;
            }

            boolean exported = reportManager.exportToCSV("Student_Report.csv", reportList);
            if (exported) {
                JOptionPane.showMessageDialog(
                        this,
                        "Report exported successfully to Student_Report.csv in your project folder!"
                );
            } else {
                JOptionPane.showMessageDialog(this, "Failed to export report.");
            }
        }
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to log out?",
                "Logout Confirmation",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            new LoginGUI().setVisible(true);
            this.dispose();
        }
    }

    private void navigateTo(JFrame branch) {
        branch.setVisible(true);
        this.dispose();
    }

    private void performSmartSearch() {
        String query = searchTextField.getText().trim();

        if (query.isEmpty()) {
            loadReportsFromDatabase();
            return;
        }

        reportList = reportManager.getAllReports();

        int foundIndex = BinarySearch.searchReportByName(reportList, query);
        if (foundIndex == -1) {
            foundIndex = BinarySearch.searchReportById(reportList, query);
        }

        if (foundIndex != -1) {
            StudentReport foundReport = reportList.get(foundIndex);
            displaySingleReport(foundReport);
            return;
        }

        ArrayList<StudentReport> matches = LinearSearch.searchReportsPartial(reportList, query);

        if (matches.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Student \"" + query + "\" not found in reports.");
            loadReportsFromDatabase();
        } else if (matches.size() == 1) {
            displaySingleReport(matches.get(0));
        } else {
            String[] options = new String[matches.size()];
            for (int i = 0; i < matches.size(); i++) {
                options[i] = matches.get(i).getStudentId() + " - " + matches.get(i).getName();
            }

            String chosen = (String) JOptionPane.showInputDialog(
                    this,
                    "Multiple students matched \"" + query + "\". Select one:",
                    "Select Student",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            if (chosen != null) {
                String chosenId = chosen.split(" - ")[0].trim();
                StudentReport chosenReport = LinearSearch.findReportById(matches, chosenId);
                if (chosenReport != null) {
                    displaySingleReport(chosenReport);
                }
            } else {
                refreshTable(matches);
            }
        }
    }

    private void displaySingleReport(StudentReport studentReport) {
        ArrayList<StudentReport> singleMatch = new ArrayList<>();
        singleMatch.add(studentReport);
        refreshTable(singleMatch);

        StudentReportPopup popup = new StudentReportPopup(this, studentReport);
        popup.setVisible(true);
    }

    private void loadReportsFromDatabase() {
        reportList = reportManager.getAllReports();
        refreshTable(reportList);
        pieChartPanel.updateStats(reportList);
    }

    private void refreshTable(ArrayList<StudentReport> reports) {
        reportModel.setRowCount(0);

        for (StudentReport studentReport : reports) {
            String gwaString = (studentReport.getGwa() > 0.0)
                    ? String.format("%.2f", studentReport.getGwa())
                    : "N/A";

            reportModel.addRow(new Object[]{
                studentReport.getStudentId(),
                studentReport.getName(),
                studentReport.getProgram(),
                gwaString,
                reportManager.getStandingText(studentReport.getGwa())
            });
        }
    }
}