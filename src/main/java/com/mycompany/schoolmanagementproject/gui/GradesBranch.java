package com.mycompany.schoolmanagementproject.gui;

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

    private GradesManager gradesManager = new GradesManager();
    private ArrayList<Student> allStudents;

    JButton students, courses, grades, transcript, report, attendance;
    JButton addBtn, updBtn, deleteBtn, computeAve;

    JTextField searchTxt;
    JButton searchBtn;

    JLabel title, studentLbl, courseLbl, scoreLbl, gradesListTitle, crestLogo, bannerLogo;

    JComboBox<String> studentCmb;
    JComboBox<String> courseCmb;
    JTextField scoreInput;

    JPanel panelInputs, panelTitle, listToolbar;
    DefaultTableModel tableModel;
    JTable table;
    JScrollPane scrollPane;

    public GradesBranch() {
        setTitle("School Management System - Grades Branch");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        setContentPane(new BackgroundPanel("/images/hogwarts_bg.jpg"));

        allStudents = new ArrayList<>();

        // --- Sidebar Navigation ---
        students = new JButton("Students");
        students.setBounds(20, 30, 150, 50);
        HogwartsTheme.styleSidebarButton(students, false);
        add(students);

        courses = new JButton("Courses");
        courses.setBounds(20, 90, 150, 50);
        HogwartsTheme.styleSidebarButton(courses, false);
        add(courses);

        grades = new JButton("Grades");
        grades.setBounds(20, 150, 150, 50);
        HogwartsTheme.styleSidebarButton(grades, true);
        add(grades);

        transcript = new JButton("Transcript");
        transcript.setBounds(20, 210, 150, 50);
        HogwartsTheme.styleSidebarButton(transcript, false);
        add(transcript);

        report = new JButton("Report");
        report.setBounds(20, 270, 150, 50);
        HogwartsTheme.styleSidebarButton(report, false);
        add(report);

        attendance = new JButton("Attendance");
        attendance.setBounds(20, 330, 150, 50);
        HogwartsTheme.styleSidebarButton(attendance, false);
        add(attendance);

        crestLogo = new JLabel(HogwartsTheme.loadScaledIcon("/images/hogwarts_crest.png", 120, 120));
        crestLogo.setBounds(35, 430, 120, 120);
        add(crestLogo);

        // --- Top Management Card ---
        panelTitle = HogwartsTheme.createBannerPanel();
        panelTitle.setBounds(0, 0, 780, 30);

        title = new JLabel("Grades Management");
        title.setBounds(20, 0, 250, 30);
        HogwartsTheme.styleBannerTitle(title);
        panelTitle.add(title);

        studentLbl = new JLabel("Select Student:");
        studentLbl.setBounds(25, 44, 115, 26);

        studentCmb = new JComboBox<>();
        studentCmb.setBounds(145, 44, 310, 26);
        studentCmb.setBorder(BorderFactory.createLineBorder(HogwartsTheme.ANTIQUE_GOLD, 1));
        studentCmb.addActionListener(this);

        courseLbl = new JLabel("Enrolled Course:");
        courseLbl.setBounds(25, 80, 115, 26);

        courseCmb = new JComboBox<>();
        courseCmb.setBounds(145, 80, 310, 26);
        courseCmb.setBorder(BorderFactory.createLineBorder(HogwartsTheme.ANTIQUE_GOLD, 1));
        courseCmb.addActionListener(this);

        scoreLbl = new JLabel("Score:");
        scoreLbl.setBounds(25, 116, 115, 26);

        scoreInput = new JTextField();
        scoreInput.setBounds(145, 116, 310, 26);

        addBtn = new JButton("Add");
        addBtn.setBounds(25, 155, 100, 36);
        HogwartsTheme.styleActionButton(addBtn);

        updBtn = new JButton("Update");
        updBtn.setBounds(135, 155, 100, 36);
        HogwartsTheme.styleActionButton(updBtn);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(245, 155, 100, 36);
        HogwartsTheme.styleActionButton(deleteBtn);

        computeAve = new JButton("Average");
        computeAve.setBounds(355, 155, 100, 36);
        HogwartsTheme.styleActionButton(computeAve);

        bannerLogo = new JLabel(HogwartsTheme.loadScaledIcon("/images/hogwarts_banner.png", 230, 152));
        bannerLogo.setBounds(505, 40, 230, 152);

        panelInputs = HogwartsTheme.createCardPanel();
        panelInputs.setBounds(180, 30, 780, 205);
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

        // --- Table Header + Search Toolbar Card ---
        listToolbar = HogwartsTheme.createCardPanel();
        listToolbar.setBounds(180, 245, 780, 42);

        gradesListTitle = new JLabel("Students Overall GWA Summary");
        gradesListTitle.setBounds(15, 6, 440, 30);
        gradesListTitle.setFont(new Font("Georgia", Font.BOLD, 14));
        listToolbar.add(gradesListTitle);

        JLabel searchLbl = new JLabel("Search:");
        searchLbl.setBounds(465, 9, 55, 24);
        listToolbar.add(searchLbl);

        searchTxt = new JTextField();
        searchTxt.setBounds(520, 8, 145, 26);
        searchTxt.setToolTipText("Enter Student ID or Name");
        listToolbar.add(searchTxt);

        searchBtn = new JButton("Search");
        searchBtn.setBounds(673, 8, 95, 26);
        searchBtn.addActionListener(this);
        HogwartsTheme.styleActionButton(searchBtn);
        listToolbar.add(searchBtn);

        add(listToolbar);

        // --- Main Grades Table ---
        tableModel = new DefaultTableModel(new String[]{"Student ID", "Student Name", "Overall GWA", "Standing"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        table = new JTable(tableModel);
        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(180, 297, 780, 340);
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
                    // Clicking a student in the Overall GWA Summary opens that student's course table!
                    String selectedId = tableModel.getValueAt(row, 0).toString();
                    selectStudentInDropdown(selectedId);
                } else {
                    // Personal student mode: [Enrolled Course, Score, Remarks]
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
            return;
        }

        if (e.getSource() == courseCmb) {
            checkAndPreloadGrade();
            return;
        }

        if (e.getSource() == courses) {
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

        
        if (e.getSource() == searchBtn) {
            String query = searchTxt.getText().trim();
            if (query.isEmpty()) {
                studentCmb.setSelectedIndex(0);
                refreshTable();
                return;
            }

            allStudents = StudentManager.getAllStudents();
            int idx = binarySearchStudentById(allStudents, query);
            if (idx == -1) {
                idx = binarySearchStudentByName(allStudents, query);
            }

            if (idx != -1) {
                Student found = allStudents.get(idx);
                showStudentDetailsPopup(found);
            } else {
                JOptionPane.showMessageDialog(this,
                        "No student found matching '" + query + "'.\n(Try exact Student ID or Full Name)");
            }
        }

      
        if (e.getSource() == addBtn) {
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

            double scoreVal;
            try {
                scoreVal = Double.parseDouble(scoreStr);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Score must be a valid number.");
                return;
            }

            Grades newGrade = new Grades(id, course, scoreVal);
            if (gradesManager.addGrade(newGrade)) {
                gradesManager.calculateGWA(id);
                refreshTable();
                JOptionPane.showMessageDialog(this, "Grade saved & GWA automatically updated!");
            }
        }

       
        if (e.getSource() == updBtn) {
            String id = getSelectedStudentId();
            if (id == null || courseCmb.getSelectedItem() == null
                    || courseCmb.getSelectedItem().toString().startsWith("--")) {
                JOptionPane.showMessageDialog(this, "Select a student and enrolled course to update.");
                return;
            }

            String course = courseCmb.getSelectedItem().toString();
            double newScore;
            try {
                newScore = Double.parseDouble(scoreInput.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Score must be a valid number.");
                return;
            }

            if (gradesManager.updateGrade(id, course, newScore)) {
                gradesManager.calculateGWA(id);
                refreshTable();
                JOptionPane.showMessageDialog(this, "Grade updated & GWA automatically recalculated!");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update grade.");
            }
        }

       
        if (e.getSource() == deleteBtn) {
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

     
        if (e.getSource() == computeAve) {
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
        String item = studentCmb.getSelectedItem().toString();
        return item.split(" - ")[0].trim();
    }

    private Student findStudentObj(String studentId) {
        for (Student s : allStudents) {
            if (s.getID().equalsIgnoreCase(studentId)) {
                return s;
            }
        }
        return null;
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
        String selectedCourse = courseCmb.getSelectedItem().toString();

        for (Grades g : gradesManager.getGradesByStudentId(studentId)) {
            if (g.getCourseId().equalsIgnoreCase(selectedCourse)) {
                scoreInput.setText(String.format("%.2f", g.getScore()));
                return;
            }
        }
        scoreInput.setText("");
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
           
            Student s = findStudentObj(studentId);
            String name = (s != null) ? s.getName() : studentId;
            String gwaText = (s != null && s.getGwa() > 0.0) ? String.format("%.2f", s.getGwa()) : "N/A";
            gradesListTitle.setText(name + " — Enrolled Courses  |  GWA: " + gwaText);

            tableModel.setColumnIdentifiers(new String[]{"Enrolled Course", "Score", "Remarks"});
            tableModel.setRowCount(0);

            ArrayList<String> enrolled = StudentManager.getEnrolledCourses(studentId);
            ArrayList<Grades> studentGrades = gradesManager.getGradesByStudentId(studentId);

            for (String cName : enrolled) {
                String scoreStr = "Not Graded";
                String remarks = "Pending";

                for (Grades g : studentGrades) {
                    if (g.getCourseId().equalsIgnoreCase(cName)) {
                        scoreStr = String.format("%.2f", g.getScore());
                        remarks = (g.getScore() >= 75.0 || (g.getScore() <= 3.0 && g.getScore() >= 1.0)) ? "Passed" : "Failed";
                        break;
                    }
                }
                tableModel.addRow(new Object[]{cName, scoreStr, remarks});
            }
        }
    }

    private int binarySearchStudentById(ArrayList<Student> list, String targetId) {
        list.sort((a, b) -> a.getID().compareToIgnoreCase(b.getID()));
        int low = 0, high = list.size() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = list.get(mid).getID().compareToIgnoreCase(targetId);
            if (cmp == 0) return mid;
            if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    private int binarySearchStudentByName(ArrayList<Student> list, String targetName) {
        list.sort((a, b) -> a.getName().compareToIgnoreCase(b.getName()));
        int low = 0, high = list.size() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = list.get(mid).getName().compareToIgnoreCase(targetName);
            if (cmp == 0) return mid;
            if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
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
            String scoreVal = "Not Graded";
            String remarkVal = "Pending";
            for (Grades g : sGrades) {
                if (g.getCourseId().equalsIgnoreCase(cName)) {
                    scoreVal = String.format("%.2f", g.getScore());
                    remarkVal = (g.getScore() >= 75.0 || (g.getScore() <= 3.0 && g.getScore() >= 1.0)) ? "Passed" : "Failed";
                    break;
                }
            }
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