package com.mycompany.schoolmanagementproject.gui;

import com.mycompany.schoolmanagementproject.datastructures.BinarySearch;
import com.mycompany.schoolmanagementproject.datastructures.LinearSearch;
import com.mycompany.schoolmanagementproject.designsupport.BackgroundPanel;
import com.mycompany.schoolmanagementproject.designsupport.HogwartsTheme;
import com.mycompany.schoolmanagementproject.manager.GradesManager;
import com.mycompany.schoolmanagementproject.manager.StudentManager;
import com.mycompany.schoolmanagementproject.model.Grades;
import com.mycompany.schoolmanagementproject.model.Student;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class GradesBranch extends JFrame implements ActionListener {

    private GradesManager gradesManager;
    private ArrayList<Student> allStudents;

    private JButton students, courses, grades, transcript, report, attendance;
    private JButton addBtn, updBtn, deleteBtn, computeAve, searchBtn;

    private JTextField searchTxt, scoreInput;
    private JLabel title, studentLbl, courseLbl, scoreLbl, gradesListTitle, crestLogo, bannerLogo, searchLbl;
    private JComboBox<String> studentCmb, courseCmb;

    private JPanel panelInputs, panelTitle, listToolbar;
    private DefaultTableModel tableModel;
    private JTable table;
    private JScrollPane scrollPane;

    public GradesBranch() {
        setTitle("School Management System - Grades Branch");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        setContentPane(new BackgroundPanel("/images/hogwarts_bg.jpg"));

        gradesManager = new GradesManager();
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
        HogwartsTheme.styleSidebarButton(grades, true);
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
        HogwartsTheme.styleSidebarButton(attendance, false);
        add(attendance);

        panelTitle = HogwartsTheme.createBannerPanel();
        panelTitle.setBounds(0, 0, 780, 30);

        title = new JLabel("Grades Management");
        title.setBounds(20, 0, 250, 30);
        HogwartsTheme.styleBannerTitle(title);
        panelTitle.add(title);

        studentLbl = new JLabel("Select Student:");
        studentLbl.setBounds(25, 42, 115, 26);

        studentCmb = new JComboBox<>();
        studentCmb.setBounds(145, 42, 310, 26);
        studentCmb.setBorder(BorderFactory.createLineBorder(HogwartsTheme.ANTIQUE_GOLD, 1));
        studentCmb.addActionListener(this);

        courseLbl = new JLabel("Enrolled Course:");
        courseLbl.setBounds(25, 76, 115, 26);

        courseCmb = new JComboBox<>();
        courseCmb.setBounds(145, 76, 310, 26);
        courseCmb.setBorder(BorderFactory.createLineBorder(HogwartsTheme.ANTIQUE_GOLD, 1));
        courseCmb.addActionListener(this);

        scoreLbl = new JLabel("Score:");
        scoreLbl.setBounds(25, 110, 115, 26);

        scoreInput = new JTextField();
        scoreInput.setBounds(145, 110, 310, 26);

        addBtn = new JButton("Add");
        addBtn.setBounds(25, 150, 100, 36);
        HogwartsTheme.styleActionButton(addBtn);

        updBtn = new JButton("Update");
        updBtn.setBounds(135, 150, 100, 36);
        HogwartsTheme.styleActionButton(updBtn);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(245, 150, 100, 36);
        HogwartsTheme.styleActionButton(deleteBtn);

        computeAve = new JButton("Average");
        computeAve.setBounds(355, 150, 100, 36);
        HogwartsTheme.styleActionButton(computeAve);

        bannerLogo = new JLabel(HogwartsTheme.loadScaledIcon("/images/hogwarts_banner.png", 230, 150));
        bannerLogo.setBounds(505, 38, 230, 150);

        panelInputs = HogwartsTheme.createCardPanel();
        panelInputs.setBounds(180, 135, 780, 200);
        panelInputs.add(panelTitle);
        panelInputs.add(studentLbl);
        panelInputs.add(studentCmb);
        panelInputs.add(courseLbl);
        panelInputs.add(courseCmb);
        panelInputs.add(scoreLbl);
        panelInputs.add(scoreInput);
        panelInputs.add(addBtn);
        panelInputs.add(updBtn);
        panelInputs.add(deleteBtn);
        panelInputs.add(computeAve);
        panelInputs.add(bannerLogo);
        add(panelInputs);

        listToolbar = HogwartsTheme.createCardPanel();
        listToolbar.setBounds(180, 345, 780, 42);

        gradesListTitle = new JLabel("Students Overall GWA Summary");
        gradesListTitle.setBounds(15, 6, 410, 30);
        gradesListTitle.setFont(new Font("Georgia", Font.BOLD, 14));
        listToolbar.add(gradesListTitle);

        searchLbl = new JLabel("ID / Name:");
        searchLbl.setBounds(435, 9, 75, 24);
        listToolbar.add(searchLbl);

        searchTxt = new JTextField();
        searchTxt.setBounds(510, 8, 135, 26);
        searchTxt.setToolTipText("Type full/partial Student ID or Name and press Enter");
        searchTxt.addActionListener(e -> performSmartSearch());
        listToolbar.add(searchTxt);

        searchBtn = new JButton("Binary Search");
        searchBtn.setBounds(652, 8, 118, 26);
        searchBtn.addActionListener(this);
        HogwartsTheme.styleActionButton(searchBtn);
        listToolbar.add(searchBtn);

        add(listToolbar);

        tableModel = new DefaultTableModel(new String[]{"Student ID", "Student Name", "Overall GWA", "Standing"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        table = new JTable(tableModel);
        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(180, 395, 780, 250);
        HogwartsTheme.styleTable(table, scrollPane);
        add(scrollPane);

        HogwartsTheme.applyComponentTheme(getContentPane());
        gradesListTitle.setForeground(HogwartsTheme.SOFT_GOLD);

        grades.addActionListener(this);
        students.addActionListener(this);
        courses.addActionListener(this);
        attendance.addActionListener(this);
        report.addActionListener(this);
        transcript.addActionListener(this);
        addBtn.addActionListener(this);
        updBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        computeAve.addActionListener(this);

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row == -1) return;

                if (getSelectedStudentId() == null) {
                    selectStudentInDropdown(tableModel.getValueAt(row, 0).toString());
                } else {
                    String selectedCourse = tableModel.getValueAt(row, 0).toString();
                    String score = tableModel.getValueAt(row, 1).toString();
                    courseCmb.setSelectedItem(selectedCourse);
                    scoreInput.setText(score.equals("Not Graded") ? "" : score);
                }
            }
        });

        loadStudentDropdown();
        updateCoursesForSelectedStudent();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == studentCmb) {
            updateCoursesForSelectedStudent();
        } else if (e.getSource() == courseCmb) {
            checkAndPreloadGrade();
        } else if (e.getSource() == searchBtn) {
            performSmartSearch();
        } else if (e.getSource() == addBtn) {
            addGrade();
        } else if (e.getSource() == updBtn) {
            updateGrade();
        } else if (e.getSource() == deleteBtn) {
            deleteGrade();
        } else if (e.getSource() == computeAve) {
            computeAverage();
        } else if (e.getSource() == courses) {
            new CourseBranch().setVisible(true);
            this.dispose();
        } else if (e.getSource() == students) {
            new StudentBranch().setVisible(true);
            this.dispose();
        } else if (e.getSource() == attendance) {
            new AttendanceBranch().setVisible(true);
            this.dispose();
        } else if (e.getSource() == report) {
            new ReportBranch().setVisible(true);
            this.dispose();
        } else if (e.getSource() == transcript) {
            new TranscriptBranch().setVisible(true);
            this.dispose();
        }
    }

    private void addGrade() {
        String id = getSelectedStudentId();
        if (id == null) {
            JOptionPane.showMessageDialog(this, "Please select a student first.");
            return;
        }
        if (courseCmb.getSelectedItem() == null || courseCmb.getSelectedItem().toString().startsWith("--")) {
            JOptionPane.showMessageDialog(this, "This student has no enrolled subjects to grade.");
            return;
        }

        String course = courseCmb.getSelectedItem().toString();
        String scoreStr = scoreInput.getText().trim();
        if (scoreStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a valid score.");
            return;
        }

        try {
            double scoreVal = Double.parseDouble(scoreStr);
            if (gradesManager.addGrade(new Grades(id, course, scoreVal))) {
                gradesManager.calculateGWA(id);
                refreshTable();
                JOptionPane.showMessageDialog(this, "Grade saved & GWA automatically updated!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Score must be a valid number.");
        }
    }

    private void updateGrade() {
        String id = getSelectedStudentId();
        if (id == null || courseCmb.getSelectedItem() == null
                || courseCmb.getSelectedItem().toString().startsWith("--")) {
            JOptionPane.showMessageDialog(this, "Select a student and enrolled course to update.");
            return;
        }

        String course = courseCmb.getSelectedItem().toString();
        try {
            double newScore = Double.parseDouble(scoreInput.getText().trim());
            if (gradesManager.updateGrade(id, course, newScore)) {
                gradesManager.calculateGWA(id);
                refreshTable();
                JOptionPane.showMessageDialog(this, "Grade updated & GWA automatically recalculated!");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update grade.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Score must be a valid number.");
        }
    }

    private void deleteGrade() {
        String currentStudentId = getSelectedStudentId();
        if (currentStudentId == null) {
            JOptionPane.showMessageDialog(this, "Please click a student first to view and delete their course grade.");
            return;
        }

        int selectedRow = table.getSelectedRow();
        String courseName = (selectedRow != -1)
                ? tableModel.getValueAt(selectedRow, 0).toString()
                : (courseCmb.getSelectedItem() != null ? courseCmb.getSelectedItem().toString() : "");

        if (courseName.isEmpty() || courseName.startsWith("--")) {
            JOptionPane.showMessageDialog(this, "Select an enrolled course to delete its grade.");
            return;
        }

        if (gradesManager.deleteGrade(currentStudentId, courseName)) {
            gradesManager.calculateGWA(currentStudentId);
            refreshTable();
            scoreInput.setText("");
            JOptionPane.showMessageDialog(this, "Grade deleted successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "No recorded grade found for " + courseName + ".");
        }
    }

    private void computeAverage() {
        String id = getSelectedStudentId();
        if (id == null) {
            JOptionPane.showMessageDialog(this, "Please select a student first.");
            return;
        }

        double gwa = gradesManager.calculateGWA(id);
        if (gwa > 0) {
            refreshTable();
            JOptionPane.showMessageDialog(this, "Student ID: " + id + "\nCalculated GWA: " + String.format("%.2f", gwa) + "\n(Updated in MySQL database!)");
        } else {
            JOptionPane.showMessageDialog(this, "No grades found for this student.");
        }
    }

    private void performSmartSearch() {
        String query = searchTxt.getText().trim();
        if (query.isEmpty()) {
            studentCmb.setSelectedIndex(0);
            refreshTable();
            return;
        }

        allStudents = StudentManager.getAllStudents();
        int idx = BinarySearch.searchStudentById(allStudents, query);
        if (idx == -1) {
            idx = BinarySearch.searchStudentByName(allStudents, query);
        }

        if (idx != -1) {
            showStudentDetailsPopup(allStudents.get(idx));
            return;
        }

        ArrayList<Student> matches = LinearSearch.searchStudentsPartial(allStudents, query);
        if (matches.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No student found matching \"" + query + "\".");
        } else if (matches.size() == 1) {
            Student found = matches.get(0);
            searchTxt.setText(found.getID());
            showStudentDetailsPopup(found);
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
                    searchTxt.setText(chosenStudent.getID());
                    showStudentDetailsPopup(chosenStudent);
                }
            }
        }
    }

    private void loadStudentDropdown() {
        studentCmb.removeActionListener(this);
        studentCmb.removeAllItems();
        studentCmb.addItem("-- All Students (Overview) --");

        allStudents = StudentManager.getAllStudents();
        for (Student s : allStudents) {
            studentCmb.addItem(s.getID() + " - " + s.getName());
        }
        studentCmb.addActionListener(this);
    }

    private String getSelectedStudentId() {
        if (studentCmb.getSelectedIndex() <= 0) return null;
        return studentCmb.getSelectedItem().toString().split(" - ")[0].trim();
    }

    private void updateCoursesForSelectedStudent() {
        courseCmb.removeActionListener(this);
        courseCmb.removeAllItems();
        scoreInput.setText("");

        String studentId = getSelectedStudentId();
        if (studentId == null) {
            courseCmb.addItem("-- Select a student first --");
            courseCmb.addActionListener(this);
            refreshTable();
            return;
        }

        ArrayList<String> enrolled = StudentManager.getEnrolledCourses(studentId);
        if (enrolled.isEmpty()) {
            courseCmb.addItem("-- No Enrolled Courses --");
        } else {
            for (String cName : enrolled) {
                courseCmb.addItem(cName);
            }
            checkAndPreloadGrade();
        }
        courseCmb.addActionListener(this);
        refreshTable();
    }

    private void checkAndPreloadGrade() {
        String studentId = getSelectedStudentId();
        if (studentId == null || courseCmb.getSelectedItem() == null) return;

        Grades g = LinearSearch.findGradeByCourse(
                gradesManager.getGradesByStudentId(studentId),
                courseCmb.getSelectedItem().toString()
        );
        scoreInput.setText(g != null ? String.format("%.2f", g.getScore()) : "");
    }

    private void selectStudentInDropdown(String studentId) {
        for (int i = 1; i < studentCmb.getItemCount(); i++) {
            if (studentCmb.getItemAt(i).startsWith(studentId)) {
                studentCmb.setSelectedIndex(i);
                break;
            }
        }
    }

    private String getStandingText(double gwa) {
        if (gwa <= 0.0) return "No Grade";
        if (gwa >= 90.0 || (gwa <= 1.75 && gwa >= 1.0)) return "Dean's Lister";
        if (gwa >= 75.0 || (gwa <= 3.0 && gwa > 1.75)) return "Passed";
        return "Warning / Failed";
    }

    public void refreshTable() {
        allStudents = StudentManager.getAllStudents();
        String studentId = getSelectedStudentId();

        if (studentId == null) {
            gradesListTitle.setText("Students Overall GWA Summary");
            tableModel.setColumnIdentifiers(new String[]{"Student ID", "Student Name", "Overall GWA", "Standing"});
            tableModel.setRowCount(0);

            for (Student s : allStudents) {
                String gwaStr = (s.getGwa() > 0.0) ? String.format("%.2f", s.getGwa()) : "N/A";
                tableModel.addRow(new Object[]{
                    s.getID(),
                    s.getName(),
                    gwaStr,
                    getStandingText(s.getGwa())
                });
            }
        } else {
            Student s = LinearSearch.findStudentById(allStudents, studentId);
            String name = (s != null) ? s.getName() : studentId;
            String gwaText = (s != null && s.getGwa() > 0.0) ? String.format("%.2f", s.getGwa()) : "N/A";
            gradesListTitle.setText(name + " — Enrolled Courses  |  GWA: " + gwaText);

            tableModel.setColumnIdentifiers(new String[]{"Enrolled Course", "Score", "Remarks"});
            tableModel.setRowCount(0);

            ArrayList<String> enrolled = StudentManager.getEnrolledCourses(studentId);
            ArrayList<Grades> studentGrades = gradesManager.getGradesByStudentId(studentId);

            for (String cName : enrolled) {
                Grades g = LinearSearch.findGradeByCourse(studentGrades, cName);
                String scoreStr = (g != null) ? String.format("%.2f", g.getScore()) : "Not Graded";
                String remarks = (g != null)
                        ? ((g.getScore() >= 75.0 || (g.getScore() <= 3.0 && g.getScore() >= 1.0)) ? "Passed" : "Failed")
                        : "Pending";
                tableModel.addRow(new Object[]{cName, scoreStr, remarks});
            }
        }
    }

    private void showStudentDetailsPopup(Student s) {
        JDialog dialog = new JDialog(this, "Student Academic Profile", true);
        dialog.setSize(540, 440);
        dialog.setLayout(null);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);
        dialog.setContentPane(new BackgroundPanel("/images/hogwarts_bg.jpg"));

        JPanel header = HogwartsTheme.createBannerPanel();
        header.setBounds(0, 0, 540, 38);
        JLabel hdrLbl = new JLabel("Student Grade Details", SwingConstants.CENTER);
        hdrLbl.setBounds(0, 4, 540, 30);
        HogwartsTheme.styleBannerTitle(hdrLbl);
        header.add(hdrLbl);
        dialog.add(header);

        JPanel infoCard = HogwartsTheme.createCardPanel();
        infoCard.setBounds(20, 50, 485, 100);

        JLabel popCrest = new JLabel(HogwartsTheme.loadScaledIcon("/images/hogwarts_crest.png", 72, 72));
        popCrest.setBounds(15, 14, 72, 72);
        infoCard.add(popCrest);

        JLabel lblId = new JLabel("Student ID:  " + s.getID());
        lblId.setBounds(105, 14, 360, 22);
        infoCard.add(lblId);

        JLabel lblName = new JLabel("Name:  " + s.getName());
        lblName.setBounds(105, 39, 360, 22);
        infoCard.add(lblName);

        double gwa = s.getGwa();
        String gwaStr = (gwa > 0.0) ? String.format("%.2f", gwa) : "N/A";
        JLabel lblGwa = new JLabel("GWA:  " + gwaStr + "   |   Standing: " + getStandingText(gwa));
        lblGwa.setBounds(105, 64, 370, 22);
        infoCard.add(lblGwa);
        dialog.add(infoCard);

        DefaultTableModel popModel = new DefaultTableModel(new String[]{"Enrolled Course", "Score", "Remarks"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        ArrayList<String> enrolled = StudentManager.getEnrolledCourses(s.getID());
        ArrayList<Grades> sGrades = gradesManager.getGradesByStudentId(s.getID());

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
        popScroll.setBounds(20, 162, 485, 180);
        HogwartsTheme.styleTable(popTable, popScroll);
        dialog.add(popScroll);

        JButton btnLoad = new JButton("Load in Editor");
        btnLoad.setBounds(125, 355, 140, 34);
        HogwartsTheme.styleActionButton(btnLoad);
        btnLoad.addActionListener(ev -> {
            selectStudentInDropdown(s.getID());
            dialog.dispose();
        });
        dialog.add(btnLoad);

        JButton btnClose = new JButton("Close");
        btnClose.setBounds(280, 355, 110, 34);
        HogwartsTheme.styleSidebarButton(btnClose, false);
        btnClose.addActionListener(ev -> dialog.dispose());
        dialog.add(btnClose);

        HogwartsTheme.applyComponentTheme(dialog.getContentPane());
        lblGwa.setForeground(HogwartsTheme.SOFT_GOLD);
        dialog.setVisible(true);
    }
}