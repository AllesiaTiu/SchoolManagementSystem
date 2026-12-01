package com.mycompany.schoolmanagementproject.gui;

import com.mycompany.schoolmanagementproject.datastructures.BinarySearch;
import com.mycompany.schoolmanagementproject.datastructures.LinearSearch;
import com.mycompany.schoolmanagementproject.designsupport.BackgroundPanel;
import com.mycompany.schoolmanagementproject.designsupport.HogwartsTheme;
import com.mycompany.schoolmanagementproject.manager.GradesManager;
import com.mycompany.schoolmanagementproject.manager.StudentManager;
import com.mycompany.schoolmanagementproject.model.Grades;
import com.mycompany.schoolmanagementproject.model.Student;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;

public class GradesBranch extends JFrame implements ActionListener {

    private static final double MIN_SCORE = 0.0;
    private static final double MAX_SCORE = 100.0;
    private static final String OVERVIEW_TITLE = "Students Overall GWA Summary";
    private static final String[] OVERVIEW_COLUMNS = {"Student ID", "Student Name", "Overall GWA", "Standing"};
    private static final String[] DETAIL_COLUMNS = {"Enrolled Course", "Score", "Remarks"};

    private GradesManager gradesManager;
    private ArrayList<Student> allStudents;

    private JButton students, courses, grades, transcript, report, attendance, btnLogout;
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
        setLocationRelativeTo(null);

        // Set the content pane first, then null layout, so setBounds() applies to the real pane.
        setContentPane(new BackgroundPanel("/images/hogwarts_bg.jpg"));
        setLayout(null);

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
        scoreInput.setToolTipText("Enter a score from 0 to 100");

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

        gradesListTitle = new JLabel(OVERVIEW_TITLE);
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

        tableModel = new DefaultTableModel(OVERVIEW_COLUMNS, 0) {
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

        btnLogout = new JButton("Logout");
        btnLogout.setBounds(20, 595, 150, 44);
        btnLogout.setFont(new Font("Georgia", Font.BOLD, 13));
        btnLogout.setBackground(new Color(125, 28, 28));
        btnLogout.setForeground(new Color(248, 242, 228));
        btnLogout.setFocusPainted(false);
        btnLogout.setOpaque(true);
        btnLogout.setBorder(new LineBorder(new Color(220, 110, 110), 1));
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(btnLogout);

        // One place to wire up every button that uses this class as its listener.
        for (JButton b : new JButton[]{btnLogout, grades, students, courses, attendance,
                report, transcript, addBtn, updBtn, deleteBtn, computeAve}) {
            b.addActionListener(this);
        }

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
        Object src = e.getSource();

        if (src == studentCmb) {
            updateCoursesForSelectedStudent();
        } else if (src == courseCmb) {
            checkAndPreloadGrade();
        } else if (src == searchBtn) {
            performSmartSearch();
        } else if (src == addBtn) {
            addGrade();
        } else if (src == updBtn) {
            updateGrade();
        } else if (src == deleteBtn) {
            deleteGrade();
        } else if (src == computeAve) {
            computeAverage();
        } else if (src == btnLogout) {
            logout();
        } else if (src == courses) {
            navigateTo(new CourseBranch());
        } else if (src == students) {
            navigateTo(new StudentBranch());
        } else if (src == attendance) {
            navigateTo(new AttendanceBranch());
        } else if (src == report) {
            navigateTo(new ReportBranch());
        } else if (src == transcript) {
            navigateTo(new TranscriptBranch());
        }
    }

    private void navigateTo(JFrame next) {
        next.setVisible(true);
        this.dispose();
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to log out?",
                "Logout Confirmation",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            navigateTo(new LoginGUI());
        }
    }

    /**
     * The important little addition: validates the score field before it
     * ever reaches the database. Double.parseDouble happily accepts "NaN",
     * "Infinity" and negatives, so the range check is required.
     *
     * @return the valid score, or null (after showing an error) if invalid.
     */
    private Double parseScore(String text) {
        if (text == null || text.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a valid score.");
            return null;
        }
        try {
            double value = Double.parseDouble(text.trim());
            if (Double.isNaN(value) || Double.isInfinite(value)
                    || value < MIN_SCORE || value > MAX_SCORE) {
                JOptionPane.showMessageDialog(this,
                        "Score must be between " + (int) MIN_SCORE + " and " + (int) MAX_SCORE + ".");
                return null;
            }
            return value;
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Score must be a valid number.");
            return null;
        }
    }

    private boolean hasRealCourseSelected() {
        Object item = courseCmb.getSelectedItem();
        return item != null && !item.toString().startsWith("--");
    }

    private void addGrade() {
        String id = getSelectedStudentId();
        if (id == null) {
            JOptionPane.showMessageDialog(this, "Please select a student first.");
            return;
        }
        if (!hasRealCourseSelected()) {
            JOptionPane.showMessageDialog(this, "This student has no enrolled subjects to grade.");
            return;
        }

        Double scoreVal = parseScore(scoreInput.getText());
        if (scoreVal == null) return;

        String course = courseCmb.getSelectedItem().toString();
        if (gradesManager.addGrade(new Grades(id, course, scoreVal))) {
            gradesManager.calculateGWA(id);
            refreshTable();
            JOptionPane.showMessageDialog(this, "Grade saved & GWA automatically updated!");
        } else {
            JOptionPane.showMessageDialog(this,
                    "Could not save the grade. It may already exist; try Update instead.");
        }
    }

    private void updateGrade() {
        String id = getSelectedStudentId();
        if (id == null || !hasRealCourseSelected()) {
            JOptionPane.showMessageDialog(this, "Select a student and enrolled course to update.");
            return;
        }

        Double newScore = parseScore(scoreInput.getText());
        if (newScore == null) return;

        String course = courseCmb.getSelectedItem().toString();
        if (gradesManager.updateGrade(id, course, newScore)) {
            gradesManager.calculateGWA(id);
            refreshTable();
            JOptionPane.showMessageDialog(this, "Grade updated & GWA automatically recalculated!");
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update grade.");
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
            JOptionPane.showMessageDialog(this, "Student ID: " + id
                    + "\nCalculated GWA: " + String.format("%.2f", gwa)
                    + "\n(Updated in MySQL database!)");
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
            selectStudentInDropdown(allStudents.get(idx).getID());
            return;
        }

        ArrayList<Student> matches = LinearSearch.searchStudentsPartial(allStudents, query);
        if (matches.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No student found matching \"" + query + "\".");
        } else if (matches.size() == 1) {
            Student found = matches.get(0);
            searchTxt.setText(found.getID());
            selectStudentInDropdown(found.getID());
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
                    selectStudentInDropdown(chosenStudent.getID());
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
        // Match "ID - " exactly so ID "S1" does not wrongly select "S10".
        String prefix = studentId + " - ";
        for (int i = 1; i < studentCmb.getItemCount(); i++) {
            if (studentCmb.getItemAt(i).startsWith(prefix)) {
                studentCmb.setSelectedIndex(i);
                break;
            }
        }
    }

    /** Works for both a 0-100 percentage and the 1.0-3.0 grading scale. */
    private boolean isPassing(double score) {
        return score >= 75.0 || (score >= 1.0 && score <= 3.0);
    }

    private String getStandingText(double gwa) {
        if (gwa <= 0.0) return "No Grade";
        if (gwa >= 90.0 || (gwa >= 1.0 && gwa <= 1.75)) return "Dean's Lister";
        if (isPassing(gwa)) return "Passed";
        return "Warning / Failed";
    }

    public void refreshTable() {
        allStudents = StudentManager.getAllStudents();
        String studentId = getSelectedStudentId();

        if (studentId == null) {
            gradesListTitle.setText(OVERVIEW_TITLE);
            tableModel.setColumnIdentifiers(OVERVIEW_COLUMNS);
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

            tableModel.setColumnIdentifiers(DETAIL_COLUMNS);
            tableModel.setRowCount(0);

            ArrayList<String> enrolled = StudentManager.getEnrolledCourses(studentId);
            ArrayList<Grades> studentGrades = gradesManager.getGradesByStudentId(studentId);

            for (String cName : enrolled) {
                Grades g = LinearSearch.findGradeByCourse(studentGrades, cName);
                String scoreStr = (g != null) ? String.format("%.2f", g.getScore()) : "Not Graded";
                String remarks = (g != null) ? (isPassing(g.getScore()) ? "Passed" : "Failed") : "Pending";
                tableModel.addRow(new Object[]{cName, scoreStr, remarks});
            }
        }
    }
}