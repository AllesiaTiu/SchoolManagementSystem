package com.mycompany.schoolmanagementproject.gui;

import com.mycompany.schoolmanagementproject.datastructures.BinarySearch;
import com.mycompany.schoolmanagementproject.datastructures.LinearSearch;
import com.mycompany.schoolmanagementproject.designsupport.BackgroundPanel;
import com.mycompany.schoolmanagementproject.designsupport.HogwartsTheme;
import com.mycompany.schoolmanagementproject.designsupport.PieChartPanel;
import com.mycompany.schoolmanagementproject.manager.GradesManager;
import com.mycompany.schoolmanagementproject.manager.ReportManager;
import com.mycompany.schoolmanagementproject.manager.StudentManager;
import com.mycompany.schoolmanagementproject.model.Grades;
import com.mycompany.schoolmanagementproject.model.StudentReport;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ReportBranch extends JFrame implements ActionListener {

    private ReportManager reportManager;
    private GradesManager gradesManager;
    private ArrayList<StudentReport> reportList;

    private JButton students, courses, grades, transcript, report, attendance;

    private JPanel panelTitle, chartCard, chartHeader;
    private JTextField txtSearch;
    private JComboBox<String> cmbFilter;
    private JButton btnFilter, btnExport, btnSearch;
    private JLabel crestLogo, reportTitle, lblSearch, lblFilter, chartTitle;

    private DefaultTableModel reportModel;
    private JTable reportTable;
    private JScrollPane sp;
    private PieChartPanel pieChartPanel;

    public ReportBranch() {
        setTitle("School Management System - Report Branch");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        setContentPane(new BackgroundPanel("/images/hogwarts_bg.jpg"));

        reportManager = new ReportManager();
        gradesManager = new GradesManager();
        reportList = new ArrayList<>();

        crestLogo = new JLabel(HogwartsTheme.loadScaledIcon("/images/hogwarts_crest.png", 120, 120));
        crestLogo.setBounds(485, 0, 120, 120);
        add(crestLogo);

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

        reportTitle = new JLabel("Academic Performance Reports");
        reportTitle.setBounds(20, 0, 280, 30);
        HogwartsTheme.styleBannerTitle(reportTitle);

        panelTitle = HogwartsTheme.createBannerPanel();
        panelTitle.setBounds(180, 135, 780, 30);
        panelTitle.add(reportTitle);
        add(panelTitle);

        lblSearch = new JLabel("ID / Name:");
        lblSearch.setBounds(180, 175, 75, 25);
        add(lblSearch);

        txtSearch = new JTextField();
        txtSearch.setBounds(255, 175, 160, 25);
        txtSearch.setToolTipText("Type full/partial Student ID or Name and press Enter");
        txtSearch.addActionListener(e -> performSmartSearch());
        add(txtSearch);

        btnSearch = new JButton("Binary Search");
        btnSearch.setBounds(420, 175, 120, 25);
        btnSearch.addActionListener(this);
        HogwartsTheme.styleActionButton(btnSearch);
        add(btnSearch);

        lblFilter = new JLabel("Status:");
        lblFilter.setBounds(550, 175, 50, 25);
        add(lblFilter);

        cmbFilter = new JComboBox<>(new String[]{"All", "Dean's Lister", "Passed", "Warning / Failed", "No Grade"});
        cmbFilter.setBounds(600, 175, 120, 25);
        cmbFilter.addActionListener(this);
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

        reportModel = new DefaultTableModel(new String[]{"Student ID", "Name", "Program", "GWA", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        reportTable = new JTable(reportModel);
        sp = new JScrollPane(reportTable);
        sp.setBounds(180, 212, 505, 430);
        HogwartsTheme.styleTable(reportTable, sp);
        add(sp);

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
            performSmartSearch();
        }

        if (e.getSource() == btnFilter || e.getSource() == cmbFilter) {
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

    private void performSmartSearch() {
        String query = txtSearch.getText().trim();
        if (query.isEmpty()) {
            loadReportsFromDatabase();
            return;
        }

        reportList = reportManager.getAllReports();
        int foundIdx = BinarySearch.searchReportByName(reportList, query);
        if (foundIdx == -1) {
            foundIdx = BinarySearch.searchReportById(reportList, query);
        }

        if (foundIdx != -1) {
            StudentReport found = reportList.get(foundIdx);
            ArrayList<StudentReport> singleMatch = new ArrayList<>();
            singleMatch.add(found);
            refreshTable(singleMatch);
            showStudentReportPopup(found);
            return;
        }

        ArrayList<StudentReport> matches = LinearSearch.searchReportsPartial(reportList, query);
        if (matches.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Student \"" + query + "\" not found in reports.");
            loadReportsFromDatabase();
        } else if (matches.size() == 1) {
            StudentReport found = matches.get(0);
            refreshTable(matches);
            showStudentReportPopup(found);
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
                    ArrayList<StudentReport> singleMatch = new ArrayList<>();
                    singleMatch.add(chosenReport);
                    refreshTable(singleMatch);
                    showStudentReportPopup(chosenReport);
                }
            } else {
                refreshTable(matches);
            }
        }
    }

    private void showStudentReportPopup(StudentReport r) {
        JDialog dialog = new JDialog(this, "Student Performance Information", true);
        dialog.setSize(540, 455);
        dialog.setLayout(null);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);
        dialog.setContentPane(new BackgroundPanel("/images/hogwarts_bg.jpg"));

        JPanel header = HogwartsTheme.createBannerPanel();
        header.setBounds(0, 0, 540, 38);
        JLabel hdrLbl = new JLabel("Student Academic Report", SwingConstants.CENTER);
        hdrLbl.setBounds(0, 4, 540, 30);
        HogwartsTheme.styleBannerTitle(hdrLbl);
        header.add(hdrLbl);
        dialog.add(header);

        JPanel infoCard = HogwartsTheme.createCardPanel();
        infoCard.setBounds(20, 50, 485, 115);

        JLabel popCrest = new JLabel(HogwartsTheme.loadScaledIcon("/images/hogwarts_crest.png", 76, 76));
        popCrest.setBounds(15, 19, 76, 76);
        infoCard.add(popCrest);

        JLabel lblId = new JLabel("Student ID:  " + r.getStudentId());
        lblId.setBounds(105, 12, 360, 22);
        infoCard.add(lblId);

        JLabel lblName = new JLabel("Name:  " + r.getName());
        lblName.setBounds(105, 36, 360, 22);
        infoCard.add(lblName);

        JLabel lblProgram = new JLabel("Program:  " + r.getProgram());
        lblProgram.setBounds(105, 60, 360, 22);
        infoCard.add(lblProgram);

        String gwaStr = (r.getGwa() > 0.0) ? String.format("%.2f", r.getGwa()) : "N/A";
        String standing = reportManager.getStandingText(r.getGwa());
        JLabel lblStatus = new JLabel("GWA:  " + gwaStr + "   |   Status:  " + standing);
        lblStatus.setBounds(105, 84, 370, 22);
        infoCard.add(lblStatus);
        dialog.add(infoCard);

        DefaultTableModel popModel = new DefaultTableModel(new String[]{"Enrolled Course", "Score", "Remarks"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        ArrayList<String> enrolled = StudentManager.getEnrolledCourses(r.getStudentId());
        ArrayList<Grades> sGrades = gradesManager.getGradesByStudentId(r.getStudentId());

        for (String cName : enrolled) {
            Grades g = LinearSearch.findGradeByCourse(sGrades, cName);
            String scoreVal = (g != null) ? String.format("%.2f", g.getScore()) : "Not Graded";
            String remarkVal = (g != null)
                    ? ((g.getScore() >= 75.0 || (g.getScore() <= 3.0 && g.getScore() >= 1.0)) ? "Passed" : "Failed")
                    : "Pending";
            popModel.addRow(new Object[]{cName, scoreVal, remarkVal});
        }

        JTable popTable = new JTable(popModel);
        JScrollPane popScroll = new JScrollPane(popTable);
        popScroll.setBounds(20, 177, 485, 180);
        HogwartsTheme.styleTable(popTable, popScroll);
        dialog.add(popScroll);

        JButton btnClose = new JButton("Close");
        btnClose.setBounds(205, 370, 120, 34);
        HogwartsTheme.styleActionButton(btnClose);
        btnClose.addActionListener(ev -> dialog.dispose());
        dialog.add(btnClose);

        HogwartsTheme.applyComponentTheme(dialog.getContentPane());
        lblStatus.setForeground(HogwartsTheme.SOFT_GOLD);
        dialog.setVisible(true);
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
                reportManager.getStandingText(r.getGwa())
            });
        }
    }
}