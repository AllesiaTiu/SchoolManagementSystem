package com.mycompany.schoolmanagementproject.gui;

import com.mycompany.schoolmanagementproject.databaseAccess.AttendanceDAO;
import com.mycompany.schoolmanagementproject.datastructures.BinarySearch;
import com.mycompany.schoolmanagementproject.datastructures.LinearSearch;
import com.mycompany.schoolmanagementproject.designsupport.BackgroundPanel;
import com.mycompany.schoolmanagementproject.designsupport.HogwartsTheme;
import com.mycompany.schoolmanagementproject.manager.CourseManager;
import com.mycompany.schoolmanagementproject.model.AttendanceRecord;
import com.mycompany.schoolmanagementproject.model.Course;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class AttendanceBranch extends JFrame implements ActionListener {

    private JButton students, courses, grades, transcript, report, attendance, btnLogout;
    private JButton btnLoad, btnSave, btnSearch, btnMarkAll, btnToday, btnExport;

    private JPanel panelTitle, controlCard, summaryCard;
    private JLabel crestLogo, title, lblSem, lblCourse, lblSection, lblDate, lblSearch, lblSummary;
    private JComboBox<String> cmbSemester, cmbCourse, cmbSection, statusEditor;
    private JTextField txtDate, txtSearch;

    private DefaultTableModel tableModel;
    private JTable table;
    private JScrollPane scrollPane;

    private CourseManager courseManager;
    private AttendanceDAO attendanceDAO;
    private ArrayList<AttendanceRecord> currentRecords;

    public AttendanceBranch() {
        setTitle("School Management System - Attendance");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        setContentPane(new BackgroundPanel("/images/hogwarts_bg.jpg"));

        courseManager = new CourseManager();
        attendanceDAO = new AttendanceDAO();
        currentRecords = new ArrayList<>();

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
        HogwartsTheme.styleSidebarButton(report, false);
        add(report);

        attendance = new JButton("Attendance");
        attendance.setBounds(20, 420, 150, 46);
        HogwartsTheme.styleSidebarButton(attendance, true);
        add(attendance);

        panelTitle = HogwartsTheme.createBannerPanel();
        panelTitle.setBounds(180, 135, 780, 30);

        title = new JLabel("Student Attendance Management");
        title.setBounds(20, 0, 320, 30);
        HogwartsTheme.styleBannerTitle(title);
        panelTitle.add(title);
        add(panelTitle);

        controlCard = HogwartsTheme.createCardPanel();
        controlCard.setBounds(180, 172, 780, 88);

        lblSem = new JLabel("Semester:");
        lblSem.setBounds(15, 10, 65, 24);
        controlCard.add(lblSem);

        cmbSemester = new JComboBox<>(new String[]{"1st Semester", "2nd Semester", "Summer"});
        cmbSemester.setBounds(82, 10, 115, 24);
        controlCard.add(cmbSemester);

        lblCourse = new JLabel("Course:");
        lblCourse.setBounds(207, 10, 52, 24);
        controlCard.add(lblCourse);

        cmbCourse = new JComboBox<>();
        cmbCourse.setBounds(260, 10, 145, 24);
        loadCourseDropdown();
        controlCard.add(cmbCourse);

        lblSection = new JLabel("Section:");
        lblSection.setBounds(415, 10, 52, 24);
        controlCard.add(lblSection);

        cmbSection = new JComboBox<>(new String[]{"2-1", "2-2", "2-3", "All"});
        cmbSection.setBounds(468, 10, 72, 24);
        controlCard.add(cmbSection);

        lblDate = new JLabel("Date:");
        lblDate.setBounds(550, 10, 38, 24);
        controlCard.add(lblDate);

        txtDate = new JTextField(LocalDate.now().toString());
        txtDate.setBounds(590, 10, 96, 24);
        controlCard.add(txtDate);

        btnToday = new JButton("Today");
        btnToday.setBounds(693, 10, 72, 24);
        HogwartsTheme.styleActionButton(btnToday);
        btnToday.addActionListener(this);
        controlCard.add(btnToday);

        lblSearch = new JLabel("Search:");
        lblSearch.setBounds(15, 46, 52, 26);
        controlCard.add(lblSearch);

        txtSearch = new JTextField();
        txtSearch.setBounds(70, 46, 175, 26);
        txtSearch.setToolTipText("Type full/partial Student ID or Name and press Enter");
        txtSearch.addActionListener(e -> performBinarySearchJump());
        controlCard.add(txtSearch);

        btnSearch = new JButton("Binary Search");
        btnSearch.setBounds(252, 46, 118, 26);
        HogwartsTheme.styleActionButton(btnSearch);
        btnSearch.addActionListener(this);
        controlCard.add(btnSearch);

        btnLoad = new JButton("Load Class");
        btnLoad.setBounds(378, 46, 110, 26);
        HogwartsTheme.styleActionButton(btnLoad);
        btnLoad.addActionListener(this);
        controlCard.add(btnLoad);

        btnMarkAll = new JButton("Mark All Present");
        btnMarkAll.setBounds(496, 46, 128, 26);
        HogwartsTheme.styleActionButton(btnMarkAll);
        btnMarkAll.addActionListener(this);
        controlCard.add(btnMarkAll);

        btnSave = new JButton("Save Attendance");
        btnSave.setBounds(632, 46, 133, 26);
        HogwartsTheme.styleActionButton(btnSave);
        btnSave.addActionListener(this);
        controlCard.add(btnSave);

        add(controlCard);

        summaryCard = HogwartsTheme.createCardPanel();
        summaryCard.setBounds(180, 268, 780, 36);

        lblSummary = new JLabel("Total: 0   |   Present: 0   |   Late: 0   |   Absent: 0   |   Attendance Rate: 0.0%");
        lblSummary.setBounds(15, 6, 610, 24);
        lblSummary.setFont(new Font("Georgia", Font.BOLD, 13));
        summaryCard.add(lblSummary);

        btnExport = new JButton("Export Report");
        btnExport.setBounds(635, 5, 130, 26);
        HogwartsTheme.styleActionButton(btnExport);
        btnExport.addActionListener(this);
        summaryCard.add(btnExport);

        add(summaryCard);

        tableModel = new DefaultTableModel(new String[]{"Student ID", "Student Name", "Section", "Date", "Attendance Status"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return col == 4;
            }
        };

        table = new JTable(tableModel);
        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(180, 312, 780, 332);
        HogwartsTheme.styleTable(table, scrollPane);
        add(scrollPane);

        statusEditor = new JComboBox<>(new String[]{"Present", "Late", "Absent"});
        table.getColumnModel().getColumn(4).setCellEditor(new DefaultCellEditor(statusEditor));

        table.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(tbl, value, isSelected, hasFocus, row, column);
                setHorizontalAlignment(SwingConstants.CENTER);
                setFont(getFont().deriveFont(Font.BOLD));
                String status = (value != null) ? value.toString() : "";
                if ("Present".equalsIgnoreCase(status)) {
                    c.setForeground(new Color(85, 215, 130));
                } else if ("Late".equalsIgnoreCase(status)) {
                    c.setForeground(new Color(240, 195, 75));
                } else if ("Absent".equalsIgnoreCase(status)) {
                    c.setForeground(new Color(235, 95, 95));
                }
                return c;
            }
        });

        tableModel.addTableModelListener(e -> updateSummaryStats());

        HogwartsTheme.applyComponentTheme(getContentPane());
        lblSummary.setForeground(HogwartsTheme.SOFT_GOLD);

        btnLogout = new JButton("Logout");
        btnLogout.setBounds(20, 595, 150, 44);
        btnLogout.setFont(new Font("Georgia", Font.BOLD, 13));
        btnLogout.setBackground(new Color(125, 28, 28));
        btnLogout.setForeground(new Color(248, 242, 228));
        btnLogout.setFocusPainted(false);
        btnLogout.setOpaque(true);
        btnLogout.setBorder(new LineBorder(new Color(220, 110, 110), 1));
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogout.addActionListener(this);
        add(btnLogout);

        students.addActionListener(this);
        courses.addActionListener(this);
        grades.addActionListener(this);
        transcript.addActionListener(this);
        report.addActionListener(this);
        attendance.addActionListener(this);

        loadClassList();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnToday) {
            txtDate.setText(LocalDate.now().toString());
        } else if (e.getSource() == btnLoad) {
            loadClassList();
        } else if (e.getSource() == btnSearch) {
            performBinarySearchJump();
        } else if (e.getSource() == btnMarkAll) {
            if (table.isEditing()) table.getCellEditor().stopCellEditing();
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                tableModel.setValueAt("Present", i, 4);
            }
            updateSummaryStats();
        } else if (e.getSource() == btnSave) {
            saveAttendanceToDatabase();
        } else if (e.getSource() == btnExport) {
            exportAttendanceReport();
        } else if (e.getSource() == btnLogout) {
            logout();
        } else if (e.getSource() == students) {
            new StudentBranch().setVisible(true);
            this.dispose();
        } else if (e.getSource() == courses) {
            new CourseBranch().setVisible(true);
            this.dispose();
        } else if (e.getSource() == grades) {
            new GradesBranch().setVisible(true);
            this.dispose();
        } else if (e.getSource() == transcript) {
            new TranscriptBranch().setVisible(true);
            this.dispose();
        } else if (e.getSource() == report) {
            new ReportBranch().setVisible(true);
            this.dispose();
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

    private void loadCourseDropdown() {
        cmbCourse.removeAllItems();
        for (Course c : courseManager.getAllCourses()) {
            cmbCourse.addItem(c.getcName());
        }
    }

    private void loadClassList() {
        if (cmbCourse.getSelectedItem() == null) return;

        String selectedCourse = cmbCourse.getSelectedItem().toString();
        String section = (cmbSection.getSelectedItem() != null) ? cmbSection.getSelectedItem().toString() : "2-1";
        String date = txtDate.getText().trim();

        currentRecords = attendanceDAO.getStudentsByCourse(selectedCourse, date);
        tableModel.setRowCount(0);

        for (AttendanceRecord r : currentRecords) {
            tableModel.addRow(new Object[]{
                r.getStudentId(),
                r.getStudentName(),
                section,
                r.getDate(),
                r.getStatus()
            });
        }
        updateSummaryStats();
    }

    private void saveAttendanceToDatabase() {
        if (table.isEditing()) table.getCellEditor().stopCellEditing();

        if (cmbCourse.getSelectedItem() == null || tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "No class records loaded to save.");
            return;
        }

        String courseName = cmbCourse.getSelectedItem().toString();
        String date = txtDate.getText().trim();
        ArrayList<AttendanceRecord> recordsToSave = new ArrayList<>();

        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String studentId = tableModel.getValueAt(i, 0).toString();
            String studentName = tableModel.getValueAt(i, 1).toString();
            String status = tableModel.getValueAt(i, 4).toString();
            recordsToSave.add(new AttendanceRecord(studentName, studentId, courseName, date, status));
        }

        if (attendanceDAO.saveAttendanceList(recordsToSave)) {
            JOptionPane.showMessageDialog(this,
                    "Attendance saved to database for " + recordsToSave.size() + " student(s) on " + date + "!");
        } else {
            JOptionPane.showMessageDialog(this, "Database Error: Could not save attendance.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void exportAttendanceReport() {
        if (table.isEditing()) table.getCellEditor().stopCellEditing();

        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "No attendance records to export.");
            return;
        }

        String semester = (cmbSemester.getSelectedItem() != null) ? cmbSemester.getSelectedItem().toString() : "";
        String course = (cmbCourse.getSelectedItem() != null) ? cmbCourse.getSelectedItem().toString() : "";
        String section = (cmbSection.getSelectedItem() != null) ? cmbSection.getSelectedItem().toString() : "";
        String date = txtDate.getText().trim();

        int total = tableModel.getRowCount();
        int present = 0, late = 0, absent = 0;

        try (PrintWriter out = new PrintWriter(new FileWriter("Attendance_Report.csv"))) {
            out.println("Attendance Report");
            out.println("Semester," + escapeCsv(semester));
            out.println("Course," + escapeCsv(course));
            out.println("Section," + escapeCsv(section));
            out.println("Date," + escapeCsv(date));
            out.println();
            out.println("Student ID,Student Name,Section,Date,Attendance Status");

            for (int i = 0; i < total; i++) {
                String studentId = tableModel.getValueAt(i, 0).toString();
                String studentName = tableModel.getValueAt(i, 1).toString();
                String rowSection = tableModel.getValueAt(i, 2).toString();
                String rowDate = tableModel.getValueAt(i, 3).toString();
                String status = tableModel.getValueAt(i, 4).toString();

                if ("Present".equalsIgnoreCase(status)) present++;
                else if ("Late".equalsIgnoreCase(status)) late++;
                else if ("Absent".equalsIgnoreCase(status)) absent++;

                out.println(String.format("%s,%s,%s,%s,%s",
                        escapeCsv(studentId),
                        escapeCsv(studentName),
                        escapeCsv(rowSection),
                        escapeCsv(rowDate),
                        escapeCsv(status)));
            }

            double rate = ((present + late * 0.5) / total) * 100.0;
            out.println();
            out.println("Total Students," + total);
            out.println("Present," + present);
            out.println("Late," + late);
            out.println("Absent," + absent);
            out.println(String.format("Attendance Rate,%.1f%%", rate));

            JOptionPane.showMessageDialog(
                    this,
                    "Attendance report exported successfully to Attendance_Report.csv in your project folder!"
            );
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Failed to export attendance report: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String escapeCsv(String value) {
        if (value == null) return "";
        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }

    private void updateSummaryStats() {
        int total = tableModel.getRowCount();
        int present = 0, late = 0, absent = 0;

        for (int i = 0; i < total; i++) {
            Object val = tableModel.getValueAt(i, 4);
            String status = (val != null) ? val.toString() : "";
            if ("Present".equalsIgnoreCase(status)) present++;
            else if ("Late".equalsIgnoreCase(status)) late++;
            else if ("Absent".equalsIgnoreCase(status)) absent++;
        }

        double rate = (total > 0) ? ((present + late * 0.5) / total) * 100.0 : 0.0;
        lblSummary.setText(String.format(
                "Total: %d   |   Present: %d   |   Late: %d   |   Absent: %d   |   Attendance Rate: %.1f%%",
                total, present, late, absent, rate
        ));
    }

    private void performBinarySearchJump() {
        String query = txtSearch.getText().trim();
        if (query.isEmpty()) {
            table.clearSelection();
            return;
        }

        ArrayList<AttendanceRecord> sorted = new ArrayList<>(currentRecords);
        int idx = BinarySearch.searchAttendanceByName(sorted, query);
        AttendanceRecord found = (idx != -1) ? sorted.get(idx) : null;

        if (found == null) {
            idx = BinarySearch.searchAttendanceById(sorted, query);
            if (idx != -1) found = sorted.get(idx);
        }

        if (found == null) {
            ArrayList<AttendanceRecord> matches = LinearSearch.searchAttendancePartial(currentRecords, query);
            if (matches.size() == 1) {
                found = matches.get(0);
            } else if (matches.size() > 1) {
                String[] options = new String[matches.size()];
                for (int i = 0; i < matches.size(); i++) {
                    options[i] = matches.get(i).getStudentId() + " - " + matches.get(i).getStudentName();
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
                    found = LinearSearch.findAttendanceById(matches, chosenId);
                } else {
                    return;
                }
            }
        }

        if (found != null) {
            for (int row = 0; row < table.getRowCount(); row++) {
                if (table.getValueAt(row, 0).toString().equalsIgnoreCase(found.getStudentId())) {
                    table.setRowSelectionInterval(row, row);
                    table.scrollRectToVisible(table.getCellRect(row, 0, true));
                    break;
                }
            }
            JOptionPane.showMessageDialog(this, "Found: " + found.getStudentName() + " (" + found.getStudentId() + ")");
        } else {
            JOptionPane.showMessageDialog(this, "No student found in this class matching \"" + query + "\".");
        }
    }
}