package com.mycompany.schoolmanagementproject.gui;

import com.mycompany.schoolmanagementproject.datastructures.BinarySearch;
import com.mycompany.schoolmanagementproject.datastructures.BubbleSort;
import com.mycompany.schoolmanagementproject.datastructures.LinearSearch;
import com.mycompany.schoolmanagementproject.designsupport.BackgroundPanel;
import com.mycompany.schoolmanagementproject.designsupport.HogwartsTheme;
import com.mycompany.schoolmanagementproject.manager.CourseManager;
import com.mycompany.schoolmanagementproject.model.Course;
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

public class CourseBranch extends JFrame implements ActionListener {

    private CourseManager courseManager;
    private ArrayList<Course> courseList;

    private JButton students, courses, grades, transcript, report, attendance, btnLogout;
    private JPanel panelInputs, panelTitle, panelEnr;
    private JLabel titleCM, courseID, courseName, enrllStud, noStudenr, crestLogo, bannerLogo;
    private JTextField cID_txt, cNM_txt;
    private JButton addBtn, updBtn, delBtn;

    private JPanel panelSort, pinkSort;
    private JLabel sortC, srchLbl;
    private JTextField inputCourse;
    private JButton sortBtn, srch2Btn;

    private JTable table;
    private DefaultTableModel tblM;
    private JScrollPane scroll;

    public CourseBranch() {
        setTitle("School Management System - Courses");
        setSize(1000, 700);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        setContentPane(new BackgroundPanel("/images/hogwarts_bg.jpg"));

        courseManager = new CourseManager();
        courseList = new ArrayList<>();

        crestLogo = new JLabel(HogwartsTheme.loadScaledIcon("/images/hogwarts_crest.png", 120, 120));
        crestLogo.setBounds(485, 0, 120, 120);
        add(crestLogo);

        students = new JButton("Students");
        students.setBounds(20, 145, 150, 46);
        students.addActionListener(this);
        HogwartsTheme.styleSidebarButton(students, false);
        add(students);

        courses = new JButton("Courses");
        courses.setBounds(20, 200, 150, 46);
        courses.addActionListener(this);
        HogwartsTheme.styleSidebarButton(courses, true);
        add(courses);

        grades = new JButton("Grades");
        grades.setBounds(20, 255, 150, 46);
        grades.addActionListener(this);
        HogwartsTheme.styleSidebarButton(grades, false);
        add(grades);

        transcript = new JButton("Transcript");
        transcript.setBounds(20, 310, 150, 46);
        transcript.addActionListener(this);
        HogwartsTheme.styleSidebarButton(transcript, false);
        add(transcript);

        report = new JButton("Report");
        report.setBounds(20, 365, 150, 46);
        report.addActionListener(this);
        HogwartsTheme.styleSidebarButton(report, false);
        add(report);

        attendance = new JButton("Attendance");
        attendance.setBounds(20, 420, 150, 46);
        attendance.addActionListener(this);
        HogwartsTheme.styleSidebarButton(attendance, false);
        add(attendance);

        panelInputs = HogwartsTheme.createCardPanel();
        panelInputs.setBounds(180, 135, 580, 230);

        titleCM = new JLabel("Course Management");
        titleCM.setBounds(20, 0, 250, 30);
        HogwartsTheme.styleBannerTitle(titleCM);

        panelTitle = HogwartsTheme.createBannerPanel();
        panelTitle.setBounds(0, 0, 580, 30);
        panelTitle.add(titleCM);
        panelInputs.add(panelTitle);

        courseID = new JLabel("Course ID: ");
        courseID.setBounds(25, 42, 110, 25);
        panelInputs.add(courseID);

        cID_txt = new JTextField();
        cID_txt.setBounds(145, 42, 215, 24);
        panelInputs.add(cID_txt);

        courseName = new JLabel("Course Name: ");
        courseName.setBounds(25, 77, 110, 25);
        panelInputs.add(courseName);

        cNM_txt = new JTextField();
        cNM_txt.setBounds(145, 77, 215, 24);
        panelInputs.add(cNM_txt);

        enrllStud = new JLabel("Enrolled Students: ");
        enrllStud.setBounds(25, 112, 120, 25);
        panelInputs.add(enrllStud);

        noStudenr = new JLabel("0 Students");
        noStudenr.setBounds(8, 2, 200, 20);

        panelEnr = new JPanel();
        panelEnr.setBounds(145, 112, 215, 24);
        panelEnr.setBackground(HogwartsTheme.INPUT_BG);
        panelEnr.setBorder(BorderFactory.createLineBorder(HogwartsTheme.ANTIQUE_GOLD, 1));
        panelEnr.setLayout(null);
        panelEnr.add(noStudenr);
        panelInputs.add(panelEnr);

        addBtn = new JButton("Add");
        addBtn.setBounds(30, 175, 100, 38);
        addBtn.addActionListener(this);
        HogwartsTheme.styleActionButton(addBtn);
        panelInputs.add(addBtn);

        updBtn = new JButton("Update");
        updBtn.setBounds(140, 175, 100, 38);
        updBtn.addActionListener(this);
        HogwartsTheme.styleActionButton(updBtn);
        panelInputs.add(updBtn);

        delBtn = new JButton("Delete");
        delBtn.setBounds(250, 175, 100, 38);
        delBtn.addActionListener(this);
        HogwartsTheme.styleActionButton(delBtn);
        panelInputs.add(delBtn);

        bannerLogo = new JLabel(HogwartsTheme.loadScaledIcon("/images/hogwarts_banner.png", 185, 150));
        bannerLogo.setBounds(380, 45, 185, 150);
        panelInputs.add(bannerLogo);

        add(panelInputs);

        panelSort = HogwartsTheme.createCardPanel();
        panelSort.setBounds(770, 135, 190, 230);

        sortC = new JLabel("Sort Courses");
        sortC.setBounds(20, 0, 150, 30);
        HogwartsTheme.styleBannerTitle(sortC);

        pinkSort = HogwartsTheme.createBannerPanel();
        pinkSort.setBounds(0, 0, 190, 30);
        pinkSort.add(sortC);
        panelSort.add(pinkSort);

        srchLbl = new JLabel("Search Course");
        srchLbl.setBounds(20, 40, 150, 22);
        panelSort.add(srchLbl);

        inputCourse = new JTextField();
        inputCourse.setBounds(20, 68, 150, 25);
        inputCourse.addActionListener(e -> performCourseSearch());
        panelSort.add(inputCourse);

        srch2Btn = new JButton("Search");
        srch2Btn.setBounds(20, 105, 150, 36);
        srch2Btn.addActionListener(this);
        HogwartsTheme.styleActionButton(srch2Btn);
        panelSort.add(srch2Btn);

        sortBtn = new JButton("Sort by Name(A-Z)");
        sortBtn.setBounds(20, 153, 150, 38);
        sortBtn.addActionListener(this);
        HogwartsTheme.styleActionButton(sortBtn);
        panelSort.add(sortBtn);

        add(panelSort);

        tblM = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblM.addColumn("Course ID");
        tblM.addColumn("Course Name");
        tblM.addColumn("Enrolled Students");

        table = new JTable(tblM);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow != -1) {
                    cID_txt.setText(tblM.getValueAt(selectedRow, 0).toString());
                    cNM_txt.setText(tblM.getValueAt(selectedRow, 1).toString());
                    noStudenr.setText(tblM.getValueAt(selectedRow, 2).toString());
                }
            }
        });

        scroll = new JScrollPane(table);
        scroll.setBounds(180, 378, 780, 265);
        HogwartsTheme.styleTable(table, scroll);
        add(scroll);

        HogwartsTheme.applyComponentTheme(getContentPane());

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

        courseList = courseManager.getAllCourses();
        refreshTable(courseList);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addBtn) {
            addCourse();
        } else if (e.getSource() == updBtn) {
            updateCourse();
        } else if (e.getSource() == delBtn) {
            deleteCourse();
        } else if (e.getSource() == srch2Btn) {
            performCourseSearch();
        } else if (e.getSource() == sortBtn) {
            courseList = courseManager.getAllCourses();
            BubbleSort.sortCoursesByName(courseList);
            refreshTable(courseList);
            JOptionPane.showMessageDialog(this, "Courses sorted alphabetically!");
        } else if (e.getSource() == btnLogout) {
            logout();
        } else if (e.getSource() == grades) {
            new GradesBranch().setVisible(true);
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

    private void addCourse() {
        String id = cID_txt.getText().trim();
        String name = cNM_txt.getText().trim();

        if (id.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in both Course ID and Course Name.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!courseManager.addCourse(new Course(id, name))) {
            JOptionPane.showMessageDialog(this, "A course with this ID already exists.", "Duplicate ID", JOptionPane.WARNING_MESSAGE);
            return;
        }

        courseList = courseManager.getAllCourses();
        refreshTable(courseList);
        cID_txt.setText("");
        cNM_txt.setText("");
        noStudenr.setText("0 Students");
        JOptionPane.showMessageDialog(this, "Course added successfully to database!");
    }

    private void updateCourse() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a course from the table to update.");
            return;
        }

        String oldId = tblM.getValueAt(selectedRow, 0).toString();
        String newId = cID_txt.getText().trim();
        String newName = cNM_txt.getText().trim();

        if (newId.isEmpty() || newName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in both Course ID and Course Name.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (courseManager.updateCourse(oldId, newId, newName)) {
            courseList = courseManager.getAllCourses();
            refreshTable(courseList);
            cID_txt.setText("");
            cNM_txt.setText("");
            noStudenr.setText("0 Students");
            JOptionPane.showMessageDialog(this, "Course updated successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update course. Course ID may already exist.", "Update Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void deleteCourse() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a course from the table to delete.");
            return;
        }

        String id = tblM.getValueAt(selectedRow, 0).toString();
        if (JOptionPane.showConfirmDialog(this, "Delete this course?", "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            courseManager.deleteCourse(id);
            courseList = courseManager.getAllCourses();
            refreshTable(courseList);
            cID_txt.setText("");
            cNM_txt.setText("");
            noStudenr.setText("0 Students");
        }
    }

    private void performCourseSearch() {
        String query = inputCourse.getText().trim();
        courseList = courseManager.getAllCourses();
        if (query.isEmpty()) {
            refreshTable(courseList);
            return;
        }

        int foundIdx = BinarySearch.searchCourseByName(courseList, query);
        if (foundIdx == -1) {
            foundIdx = BinarySearch.searchCourseById(courseList, query);
        }

        if (foundIdx != -1) {
            ArrayList<Course> singleMatch = new ArrayList<>();
            singleMatch.add(courseList.get(foundIdx));
            refreshTable(singleMatch);
            return;
        }

        ArrayList<Course> matches = LinearSearch.searchCoursesPartial(courseList, query);
        if (matches.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No course found matching \"" + query + "\".");
            refreshTable(courseList);
        } else {
            refreshTable(matches);
        }
    }

    private void refreshTable(ArrayList<Course> listToDisplay) {
        tblM.setRowCount(0);
        for (Course c : listToDisplay) {
            int enrolled = courseManager.getEnrolledCount(c.getcName());
            tblM.addRow(new Object[]{c.getcID(), c.getcName(), enrolled + " Students"});
        }
    }
}