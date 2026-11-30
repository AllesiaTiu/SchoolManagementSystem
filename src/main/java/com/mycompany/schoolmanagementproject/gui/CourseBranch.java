package com.mycompany.schoolmanagementproject.gui;

import com.mycompany.schoolmanagementproject.designsupport.HogwartsTheme;
import com.mycompany.schoolmanagementproject.designsupport.BackgroundPanel;
import com.mycompany.schoolmanagementproject.manager.CourseManager;
import com.mycompany.schoolmanagementproject.model.Course;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CourseBranch extends JFrame implements ActionListener {

    private CourseManager courseManager;
    private ArrayList<Course> courseList;

    private JButton students, courses, grades, transcript, report, attendance;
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
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        setContentPane(new BackgroundPanel("/images/hogwarts_bg.jpg"));

        courseManager = new CourseManager();
        courseList = new ArrayList<>();

        students = new JButton("Students");
        students.setBounds(20, 30, 150, 50);
        students.addActionListener(this);
        HogwartsTheme.styleSidebarButton(students, false);
        add(students);

        courses = new JButton("Courses");
        courses.setBounds(20, 90, 150, 50);
        courses.addActionListener(this);
        HogwartsTheme.styleSidebarButton(courses, true);
        add(courses);

        grades = new JButton("Grades");
        grades.setBounds(20, 150, 150, 50);
        grades.addActionListener(this);
        HogwartsTheme.styleSidebarButton(grades, false);
        add(grades);

        transcript = new JButton("Transcript");
        transcript.setBounds(20, 210, 150, 50);
        transcript.addActionListener(this);
        HogwartsTheme.styleSidebarButton(transcript, false);
        add(transcript);

        report = new JButton("Report");
        report.setBounds(20, 270, 150, 50);
        report.addActionListener(this);
        HogwartsTheme.styleSidebarButton(report, false);
        add(report);

        attendance = new JButton("Attendance");
        attendance.setBounds(20, 330, 150, 50);
        attendance.addActionListener(this);
        HogwartsTheme.styleSidebarButton(attendance, false);
        add(attendance);

        crestLogo = new JLabel(HogwartsTheme.loadScaledIcon("/images/hogwarts_crest.png", 120, 120));
        crestLogo.setBounds(35, 430, 120, 120);
        add(crestLogo);

        panelInputs = HogwartsTheme.createCardPanel();
        panelInputs.setBounds(180, 30, 580, 250);

        titleCM = new JLabel("Course Management");
        titleCM.setBounds(20, 0, 250, 30);
        HogwartsTheme.styleBannerTitle(titleCM);

        panelTitle = HogwartsTheme.createBannerPanel();
        panelTitle.setBounds(0, 0, 580, 30);
        panelTitle.add(titleCM);
        panelInputs.add(panelTitle);

        courseID = new JLabel("Course ID: ");
        courseID.setBounds(25, 45, 110, 25);
        panelInputs.add(courseID);

        cID_txt = new JTextField();
        cID_txt.setBounds(145, 45, 215, 24);
        panelInputs.add(cID_txt);

        courseName = new JLabel("Course Name: ");
        courseName.setBounds(25, 80, 110, 25);
        panelInputs.add(courseName);

        cNM_txt = new JTextField();
        cNM_txt.setBounds(145, 80, 215, 24);
        panelInputs.add(cNM_txt);

        enrllStud = new JLabel("Enrolled Students: ");
        enrllStud.setBounds(25, 115, 120, 25);
        panelInputs.add(enrllStud);

        noStudenr = new JLabel("0 Students");
        noStudenr.setBounds(8, 2, 200, 20);

        panelEnr = new JPanel();
        panelEnr.setBounds(145, 115, 215, 24);
        panelEnr.setBackground(HogwartsTheme.INPUT_BG);
        panelEnr.setBorder(BorderFactory.createLineBorder(HogwartsTheme.ANTIQUE_GOLD, 1));
        panelEnr.setLayout(null);
        panelEnr.add(noStudenr);
        panelInputs.add(panelEnr);

        addBtn = new JButton("Add");
        addBtn.setBounds(30, 190, 100, 40);
        addBtn.addActionListener(this);
        HogwartsTheme.styleActionButton(addBtn);
        panelInputs.add(addBtn);

        updBtn = new JButton("Update");
        updBtn.setBounds(140, 190, 100, 40);
        updBtn.addActionListener(this);
        HogwartsTheme.styleActionButton(updBtn);
        panelInputs.add(updBtn);

        delBtn = new JButton("Delete");
        delBtn.setBounds(250, 190, 100, 40);
        delBtn.addActionListener(this);
        HogwartsTheme.styleActionButton(delBtn);
        panelInputs.add(delBtn);

        // Hogwarts Banners on the right side of panelInputs
        bannerLogo = new JLabel(HogwartsTheme.loadScaledIcon("/images/hogwarts_banner.png", 185, 150));
        bannerLogo.setBounds(380, 50, 185, 150);
        panelInputs.add(bannerLogo);

        add(panelInputs);

        panelSort = HogwartsTheme.createCardPanel();
        panelSort.setBounds(770, 30, 190, 250);

        sortC = new JLabel("Sort Courses");
        sortC.setBounds(20, 0, 150, 30);
        HogwartsTheme.styleBannerTitle(sortC);

        pinkSort = HogwartsTheme.createBannerPanel();
        pinkSort.setBounds(0, 0, 190, 30);
        pinkSort.add(sortC);
        panelSort.add(pinkSort);

        srchLbl = new JLabel("Search Course");
        srchLbl.setBounds(20, 50, 150, 25);
        panelSort.add(srchLbl);

        inputCourse = new JTextField();
        inputCourse.setBounds(20, 80, 150, 25);
        panelSort.add(inputCourse);

        srch2Btn = new JButton("Search");
        srch2Btn.setBounds(20, 118, 150, 38);
        srch2Btn.addActionListener(this);
        HogwartsTheme.styleActionButton(srch2Btn);
        panelSort.add(srch2Btn);

        sortBtn = new JButton("Sort by Name(A-Z)");
        sortBtn.setBounds(20, 175, 150, 40);
        sortBtn.addActionListener(this);
        HogwartsTheme.styleActionButton(sortBtn);
        panelSort.add(sortBtn);

        add(panelSort);

        tblM = new DefaultTableModel();
        tblM.addColumn("Course ID");
        tblM.addColumn("Course Name");
        tblM.addColumn("Enrolled Students");

        table = new JTable(tblM);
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
        scroll.setBounds(180, 295, 780, 340);
        HogwartsTheme.styleTable(table, scroll);
        add(scroll);

        HogwartsTheme.applyComponentTheme(getContentPane());

        courseList = courseManager.getAllCourses();
        refreshTable(courseList);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addBtn) {
            String id = cID_txt.getText().trim();
            String name = cNM_txt.getText().trim();

            if (id.isEmpty() || name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in both Course ID and Course Name.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean added = courseManager.addCourse(new Course(id, name));
            if (!added) {
                JOptionPane.showMessageDialog(this, "A course with this ID already exists.", "Duplicate ID", JOptionPane.WARNING_MESSAGE);
                return;
            }

            courseList = courseManager.getAllCourses();
            refreshTable(courseList);
            cID_txt.setText("");
            cNM_txt.setText("");
            JOptionPane.showMessageDialog(this, "Course added successfully to database!");
        } else if (e.getSource() == updBtn) {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a course from the table to update.");
                return;
            }

            String oldId = tblM.getValueAt(selectedRow, 0).toString();
            String newId = cID_txt.getText().trim();
            String newName = cNM_txt.getText().trim();

            if (courseManager.updateCourse(oldId, newId, newName)) {
                courseList = courseManager.getAllCourses();
                refreshTable(courseList);
                cID_txt.setText("");
                cNM_txt.setText("");
                JOptionPane.showMessageDialog(this, "Course updated successfully!");
            }
        } else if (e.getSource() == delBtn) {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                String id = tblM.getValueAt(selectedRow, 0).toString();
                if (JOptionPane.showConfirmDialog(this, "Delete this course?", "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                    courseManager.deleteCourse(id);
                    courseList = courseManager.getAllCourses();
                    refreshTable(courseList);
                    cID_txt.setText("");
                    cNM_txt.setText("");
                }
            }
        } else if (e.getSource() == srch2Btn) {
            String query = inputCourse.getText().trim();
            if (query.isEmpty()) {
                refreshTable(courseManager.getAllCourses());
                return;
            }

            courseList = courseManager.getAllCourses();
            courseManager.sortCoursesByName(courseList);

            int foundIdx = binarySearchCourse(courseList, query);

            if (foundIdx != -1) {
                ArrayList<Course> singleMatch = new ArrayList<>();
                singleMatch.add(courseList.get(foundIdx));
                refreshTable(singleMatch);
                JOptionPane.showMessageDialog(this, "Course found using Binary Search at sorted position [" + foundIdx + "]!");
            } else {
                JOptionPane.showMessageDialog(this, "Course not found (Binary Search requires exact course name).");
                refreshTable(courseManager.getAllCourses());
            }
        } else if (e.getSource() == sortBtn) {
            courseList = courseManager.getAllCourses();
            courseManager.sortCoursesByName(courseList);
            refreshTable(courseList);
            JOptionPane.showMessageDialog(this, "Courses sorted alphabetically!");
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

    private void refreshTable(ArrayList<Course> listToDisplay) {
        tblM.setRowCount(0);
        for (Course c : listToDisplay) {
            int enrolled = courseManager.getEnrolledCount(c.getcName());
            tblM.addRow(new Object[]{c.getcID(), c.getcName(), enrolled + " Students"});
        }
    }

    public int binarySearchCourse(ArrayList<Course> list, String target) {
        int low = 0;
        int high = list.size() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = list.get(mid).getcName().compareToIgnoreCase(target);
            if (cmp == 0) return mid;
            if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }
}