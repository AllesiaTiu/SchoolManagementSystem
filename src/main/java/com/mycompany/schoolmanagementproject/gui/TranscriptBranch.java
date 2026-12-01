package com.mycompany.schoolmanagementproject.gui;

import com.mycompany.schoolmanagementproject.databaseAccess.TranscriptDAO;
import com.mycompany.schoolmanagementproject.datastructures.BinarySearch;
import com.mycompany.schoolmanagementproject.datastructures.LinearSearch;
import com.mycompany.schoolmanagementproject.designsupport.BackgroundPanel;
import com.mycompany.schoolmanagementproject.designsupport.HogwartsTheme;
import com.mycompany.schoolmanagementproject.manager.StudentManager;
import com.mycompany.schoolmanagementproject.model.Student;
import com.mycompany.schoolmanagementproject.model.TranscriptRecord;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.print.PrinterException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class TranscriptBranch extends JFrame implements ActionListener {

    private JButton students, courses, grades, transcript, report, attendance, btnLogout;
    private JButton btnSearch, btnClear, btnPrint;
    private JTextField txtSearch;
    private JComboBox<String> cmbStudents;

    private JPanel panelTitle, infoCard, gwaCard;
    private JLabel crestLogo, bannerLogo, title, lblSelect, lblSearch;
    private JLabel lblIdTitle, lblNameTitle, lblProgramTitle, lblYearTitle;
    private JLabel lblStudentIdVal, lblNameVal, lblProgramVal, lblYearVal;
    private JLabel lblGwaTitle, lblRatingTitle, lblGwaVal, lblRatingVal, lblTotalUnits;

    private DefaultTableModel tableModel;
    private JTable table;
    private JScrollPane scrollPane;
    private DefaultTableCellRenderer centerRenderer;

    private ArrayList<Student> allStudents;
    private TranscriptDAO transcriptDAO;

    public TranscriptBranch() {
        setTitle("School Management System - Transcript");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        setContentPane(new BackgroundPanel("/images/hogwarts_bg.jpg"));

        transcriptDAO = new TranscriptDAO();
        allStudents = new ArrayList<>();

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
        HogwartsTheme.styleSidebarButton(transcript, true);
        add(transcript);

        report = new JButton("Report");
        report.setBounds(20, 365, 150, 46);
        HogwartsTheme.styleSidebarButton(report, false);
        add(report);

        attendance = new JButton("Attendance");
        attendance.setBounds(20, 420, 150, 46);
        HogwartsTheme.styleSidebarButton(attendance, false);
        add(attendance);

        panelTitle = HogwartsTheme.createBannerPanel();
        panelTitle.setBounds(180, 135, 780, 30);

        title = new JLabel("Official Student Transcript");
        title.setBounds(20, 0, 300, 30);
        HogwartsTheme.styleBannerTitle(title);
        panelTitle.add(title);
        add(panelTitle);

        lblSelect = new JLabel("Quick Select:");
        lblSelect.setBounds(180, 175, 90, 26);
        add(lblSelect);

        cmbStudents = new JComboBox<>();
        cmbStudents.setBounds(270, 175, 215, 26);
        cmbStudents.setBorder(BorderFactory.createLineBorder(HogwartsTheme.ANTIQUE_GOLD, 1));
        cmbStudents.addActionListener(this);
        add(cmbStudents);

        lblSearch = new JLabel("ID / Name:");
        lblSearch.setBounds(495, 175, 70, 26);
        add(lblSearch);

        txtSearch = new JTextField();
        txtSearch.setBounds(565, 175, 175, 26);
        txtSearch.setToolTipText("Type full/partial Student ID or Name and press Enter");
        txtSearch.addActionListener(e -> performSmartSearch());
        add(txtSearch);

        btnSearch = new JButton("Binary Search");
        btnSearch.setBounds(748, 175, 122, 26);
        HogwartsTheme.styleActionButton(btnSearch);
        btnSearch.addActionListener(this);
        add(btnSearch);

        btnClear = new JButton("Clear");
        btnClear.setBounds(878, 175, 82, 26);
        HogwartsTheme.styleActionButton(btnClear);
        btnClear.addActionListener(this);
        add(btnClear);

        infoCard = HogwartsTheme.createCardPanel();
        infoCard.setBounds(180, 212, 540, 115);

        lblIdTitle = new JLabel("Student ID:");
        lblIdTitle.setBounds(18, 12, 95, 22);
        infoCard.add(lblIdTitle);

        lblStudentIdVal = new JLabel("-");
        lblStudentIdVal.setBounds(118, 12, 220, 22);
        infoCard.add(lblStudentIdVal);

        lblNameTitle = new JLabel("Name:");
        lblNameTitle.setBounds(18, 37, 95, 22);
        infoCard.add(lblNameTitle);

        lblNameVal = new JLabel("-");
        lblNameVal.setBounds(118, 37, 220, 22);
        infoCard.add(lblNameVal);

        lblProgramTitle = new JLabel("Program:");
        lblProgramTitle.setBounds(18, 62, 95, 22);
        infoCard.add(lblProgramTitle);

        lblProgramVal = new JLabel("BS Information Technology");
        lblProgramVal.setBounds(118, 62, 220, 22);
        infoCard.add(lblProgramVal);

        lblYearTitle = new JLabel("Year Level:");
        lblYearTitle.setBounds(18, 87, 95, 22);
        infoCard.add(lblYearTitle);

        lblYearVal = new JLabel("2nd Year");
        lblYearVal.setBounds(118, 87, 220, 22);
        infoCard.add(lblYearVal);

        bannerLogo = new JLabel(HogwartsTheme.loadScaledIcon("/images/hogwarts_banner.png", 165, 95));
        bannerLogo.setBounds(355, 10, 165, 95);
        infoCard.add(bannerLogo);

        add(infoCard);

        gwaCard = HogwartsTheme.createCardPanel();
        gwaCard.setBounds(730, 212, 230, 115);

        lblGwaTitle = new JLabel("General Weighted Average");
        lblGwaTitle.setBounds(18, 10, 200, 22);
        gwaCard.add(lblGwaTitle);

        lblGwaVal = new JLabel("0.0");
        lblGwaVal.setBounds(18, 34, 195, 34);
        lblGwaVal.setFont(new Font("Georgia", Font.BOLD, 28));
        gwaCard.add(lblGwaVal);

        lblRatingTitle = new JLabel("Equivalent Rating:");
        lblRatingTitle.setBounds(18, 70, 195, 18);
        gwaCard.add(lblRatingTitle);

        lblRatingVal = new JLabel("-");
        lblRatingVal.setBounds(18, 90, 195, 20);
        gwaCard.add(lblRatingVal);

        add(gwaCard);

        tableModel = new DefaultTableModel(new String[]{"No.", "Subject Code", "Subject Title", "Units", "Grade", "Remarks"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        table = new JTable(tableModel);
        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(180, 337, 780, 265);
        HogwartsTheme.styleTable(table, scrollPane);
        add(scrollPane);

        lblTotalUnits = new JLabel("Total Units: 0");
        lblTotalUnits.setBounds(180, 612, 220, 26);
        add(lblTotalUnits);

        btnPrint = new JButton("Print Transcript");
        btnPrint.setBounds(800, 610, 160, 32);
        HogwartsTheme.styleActionButton(btnPrint);
        btnPrint.addActionListener(this);
        add(btnPrint);

        HogwartsTheme.applyComponentTheme(getContentPane());
        lblGwaVal.setForeground(HogwartsTheme.SOFT_GOLD);
        lblRatingVal.setForeground(HogwartsTheme.SOFT_GOLD);
        lblTotalUnits.setForeground(HogwartsTheme.SOFT_GOLD);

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

        centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);

        table.getColumnModel().getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(tbl, value, isSelected, hasFocus, row, column);
                setHorizontalAlignment(SwingConstants.CENTER);
                setFont(getFont().deriveFont(Font.BOLD));
                String remark = (value != null) ? value.toString() : "";
                if ("Passed".equalsIgnoreCase(remark)) {
                    c.setForeground(new Color(85, 215, 130));
                } else if ("Failed".equalsIgnoreCase(remark)) {
                    c.setForeground(new Color(235, 95, 95));
                } else {
                    c.setForeground(new Color(240, 195, 75));
                }
                return c;
            }
        });

        students.addActionListener(this);
        courses.addActionListener(this);
        grades.addActionListener(this);
        transcript.addActionListener(this);
        report.addActionListener(this);
        attendance.addActionListener(this);

        loadStudentDropdown();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == cmbStudents) {
            int idx = cmbStudents.getSelectedIndex();
            if (idx <= 0) {
                clearTranscript();
            } else {
                String selectedId = cmbStudents.getSelectedItem().toString().split(" - ")[0].trim();
                Student s = LinearSearch.findStudentById(allStudents, selectedId);
                if (s != null) {
                    txtSearch.setText(s.getID());
                    displayTranscript(s);
                }
            }
            return;
        }

        if (e.getSource() == btnSearch) {
            performSmartSearch();
        } else if (e.getSource() == btnClear) {
            cmbStudents.setSelectedIndex(0);
            clearTranscript();
        } else if (e.getSource() == btnPrint) {
            printOrExportTranscript();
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
        } else if (e.getSource() == report) {
            new ReportBranch().setVisible(true);
            this.dispose();
        } else if (e.getSource() == attendance) {
            new AttendanceBranch().setVisible(true);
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

    private void loadStudentDropdown() {
        cmbStudents.removeActionListener(this);
        cmbStudents.removeAllItems();
        cmbStudents.addItem("-- Select a Student --");

        allStudents = StudentManager.getAllStudents();
        for (Student s : allStudents) {
            cmbStudents.addItem(s.getID() + " - " + s.getName());
        }
        cmbStudents.addActionListener(this);
    }

    private void performSmartSearch() {
        String query = txtSearch.getText().trim();
        if (query.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter a partial/full Student ID or Name, or use Quick Select.");
            return;
        }

        allStudents = StudentManager.getAllStudents();

        int exactIdx = BinarySearch.searchStudentById(allStudents, query);
        if (exactIdx == -1) {
            exactIdx = BinarySearch.searchStudentByName(allStudents, query);
        }
        if (exactIdx != -1) {
            Student found = allStudents.get(exactIdx);
            selectInDropdown(found.getID());
            displayTranscript(found);
            return;
        }

        ArrayList<Student> matches = LinearSearch.searchStudentsPartial(allStudents, query);
        if (matches.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No student found matching \"" + query + "\".");
        } else if (matches.size() == 1) {
            Student found = matches.get(0);
            txtSearch.setText(found.getID());
            selectInDropdown(found.getID());
            displayTranscript(found);
        } else {
            String[] options = new String[matches.size()];
            for (int i = 0; i < matches.size(); i++) {
                options[i] = matches.get(i).getID() + " - " + matches.get(i).getName();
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
                Student chosenStudent = LinearSearch.findStudentById(matches, chosenId);
                if (chosenStudent != null) {
                    txtSearch.setText(chosenStudent.getID());
                    selectInDropdown(chosenStudent.getID());
                    displayTranscript(chosenStudent);
                }
            }
        }
    }

    private void selectInDropdown(String studentId) {
        cmbStudents.removeActionListener(this);
        for (int i = 1; i < cmbStudents.getItemCount(); i++) {
            if (cmbStudents.getItemAt(i).startsWith(studentId)) {
                cmbStudents.setSelectedIndex(i);
                break;
            }
        }
        cmbStudents.addActionListener(this);
    }

    private void displayTranscript(Student s) {
        lblStudentIdVal.setText(s.getID());
        lblNameVal.setText(s.getName());

        ArrayList<TranscriptRecord> records = transcriptDAO.getTranscriptByStudentId(s.getID());
        tableModel.setRowCount(0);

        int totalUnits = 0;
        double weightedSum = 0.0;
        int gradedUnits = 0;

        for (TranscriptRecord r : records) {
            int units = r.getUnits();
            double grade = r.getGrade();
            totalUnits += units;

            String gradeStr;
            String remarks;
            if (grade > 0.0) {
                gradeStr = String.format("%.2f", grade);
                remarks = (grade >= 75.0 || (grade <= 3.0 && grade >= 1.0)) ? "Passed" : "Failed";
                weightedSum += grade * units;
                gradedUnits += units;
            } else {
                gradeStr = "N/A";
                remarks = "Pending";
            }

            tableModel.addRow(new Object[]{
                r.getNo(),
                r.getSubjectCode(),
                r.getSubjectTitle(),
                units,
                gradeStr,
                remarks
            });
        }

        double gwa = (s.getGwa() > 0.0) ? s.getGwa() : (gradedUnits > 0 ? weightedSum / gradedUnits : 0.0);
        lblGwaVal.setText(gwa > 0.0 ? String.format("%.2f", gwa) : "0.0");
        lblRatingVal.setText(getEquivalentRating(gwa));
        lblTotalUnits.setText("Total Units: " + totalUnits);
    }

    private void printOrExportTranscript() {
        String studentId = lblStudentIdVal.getText();
        if ("-".equals(studentId) || tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Please select a student with transcript records first.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("==================================================================\n");
        sb.append("                    OFFICIAL STUDENT TRANSCRIPT                   \n");
        sb.append("==================================================================\n");
        sb.append("Student ID : ").append(studentId).append("\n");
        sb.append("Name       : ").append(lblNameVal.getText()).append("\n");
        sb.append("Program    : ").append(lblProgramVal.getText()).append("\n");
        sb.append("Year Level : ").append(lblYearVal.getText()).append("\n");
        sb.append("------------------------------------------------------------------\n");
        sb.append(String.format("%-4s %-11s %-26s %-6s %-7s %-8s%n",
                "No.", "Code", "Subject Title", "Units", "Grade", "Remarks"));
        sb.append("------------------------------------------------------------------\n");

        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String no = tableModel.getValueAt(i, 0).toString();
            String code = tableModel.getValueAt(i, 1).toString();
            String subject = tableModel.getValueAt(i, 2).toString();
            if (subject.length() > 25) {
                subject = subject.substring(0, 22) + "...";
            }
            String units = tableModel.getValueAt(i, 3).toString();
            String grade = tableModel.getValueAt(i, 4).toString();
            String remarks = tableModel.getValueAt(i, 5).toString();

            sb.append(String.format("%-4s %-11s %-26s %-6s %-7s %-8s%n",
                    no, code, subject, units, grade, remarks));
        }

        sb.append("------------------------------------------------------------------\n");
        sb.append(lblTotalUnits.getText()).append("\n");
        sb.append("General Weighted Average : ").append(lblGwaVal.getText()).append("\n");
        sb.append("Equivalent Rating        : ").append(lblRatingVal.getText()).append("\n");
        sb.append("==================================================================\n");

        String[] options = {"Print / Save PDF", "Export TXT", "Cancel"};
        int choice = JOptionPane.showOptionDialog(
                this,
                "Choose how you want to output this transcript:",
                "Generate Transcript",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (choice == 0) {
            JTextArea printArea = new JTextArea(sb.toString());
            printArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 10));
            try {
                boolean completed = printArea.print();
                if (completed) {
                    JOptionPane.showMessageDialog(this, "Transcript sent to printer.");
                }
            } catch (PrinterException ex) {
                JOptionPane.showMessageDialog(this, "Print Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (choice == 1) {
            String fileName = "Transcript_" + studentId.replaceAll("[^a-zA-Z0-9_-]", "_") + ".txt";
            try (PrintWriter out = new PrintWriter(new FileWriter(fileName))) {
                out.print(sb.toString());
                JOptionPane.showMessageDialog(this, "Transcript exported successfully to " + fileName + " in your project folder!");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Export Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearTranscript() {
        txtSearch.setText("");
        lblStudentIdVal.setText("-");
        lblNameVal.setText("-");
        lblGwaVal.setText("0.0");
        lblRatingVal.setText("-");
        lblTotalUnits.setText("Total Units: 0");
        tableModel.setRowCount(0);
    }

    private String getEquivalentRating(double gwa) {
        if (gwa <= 0.0) return "-";
        if (gwa <= 5.0) {
            if (gwa <= 1.25) return "1.00 - 1.25 (Excellent)";
            if (gwa <= 1.75) return "1.50 - 1.75 (Very Good)";
            if (gwa <= 2.25) return "2.00 - 2.25 (Good)";
            if (gwa <= 2.75) return "2.50 - 2.75 (Satisfactory)";
            if (gwa <= 3.00) return "3.00 (Passed)";
            return "5.00 (Failed)";
        }
        if (gwa >= 96) return "1.00 (Excellent)";
        if (gwa >= 92) return "1.25 (Very Good)";
        if (gwa >= 88) return "1.50 (Good)";
        if (gwa >= 84) return "1.75 (Satisfactory)";
        if (gwa >= 75) return "2.00 - 3.00 (Passed)";
        return "5.00 (Failed)";
    }
}