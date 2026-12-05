package com.mycompany.schoolmanagementproject.gui;

import com.mycompany.schoolmanagementproject.databaseAccess.StudentDAO;
import com.mycompany.schoolmanagementproject.datastructures.BinarySearch;
import com.mycompany.schoolmanagementproject.datastructures.BubbleSort;
import com.mycompany.schoolmanagementproject.datastructures.LinearSearch;
import com.mycompany.schoolmanagementproject.designsupport.BackgroundPanel;
import com.mycompany.schoolmanagementproject.designsupport.HogwartsTheme;
import com.mycompany.schoolmanagementproject.manager.StudentManager;
import com.mycompany.schoolmanagementproject.model.Student;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;

public class StudentBranch extends JFrame implements ActionListener {

    private JButton students, courses, grades, transcript, report, attendance, btnLogout;
    private JButton addBtn, updBtn, deleteBtn, searchBtn, sortBtn;

    private JPanel panelInputs, panelTitle, courseBox;
    private JLabel title, studentId, studentName, studentCourse, crestLogo, bannerLogo;
    private JTextField nameInput, idInput, searchInput;

    private DefaultTableModel tableModel;
    private JTable table;
    private JScrollPane scrollPane, scrollCourse;

    private StudentDAO studentDAO;
    private ArrayList<Student> studentList;
    private ArrayList<JCheckBox> courseCheckBox;

    public StudentBranch() {
        setTitle("School Management System - Students");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        setContentPane(new BackgroundPanel("/images/hogwarts_bg.jpg"));

        studentDAO = new StudentDAO();
        studentList = new ArrayList<>();
        courseCheckBox = new ArrayList<>();

        crestLogo = new JLabel(HogwartsTheme.loadScaledIcon("/images/hogwarts_crest.png", 120, 120));
        crestLogo.setBounds(485, 0, 120, 120);
        add(crestLogo);

        students = new JButton("Students");
        students.setBounds(20, 145, 150, 46);
        HogwartsTheme.styleSidebarButton(students, true);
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
        HogwartsTheme.styleSidebarButton(attendance, false);
        add(attendance);

        studentId = new JLabel("Student ID: ");
        studentId.setBounds(30, 40, 100, 24);

        idInput = new JTextField();
        idInput.setBounds(140, 40, 250, 22);
        idInput.setEditable(false);

        studentName = new JLabel("Name:");
        studentName.setBounds(30, 70, 100, 24);

        nameInput = new JTextField();
        nameInput.setBounds(140, 70, 250, 22);

        studentCourse = new JLabel("Courses: ");
        studentCourse.setBounds(30, 102, 100, 25);

        title = new JLabel("Student Management");
        title.setBounds(20, 0, 250, 30);
        HogwartsTheme.styleBannerTitle(title);

        panelTitle = HogwartsTheme.createBannerPanel();
        panelTitle.setBounds(0, 0, 780, 30);
        panelTitle.add(title);

        courseBox = new JPanel();
        courseBox.setBackground(HogwartsTheme.INPUT_BG);
        courseBox.setLayout(null);

        ArrayList<String> availableCourses = StudentManager.getAvailableCourses();
        int yPos = 10;
        for (String cName : availableCourses) {
            JCheckBox cb = new JCheckBox(cName);
            cb.setBounds(10, yPos, 210, 20);
            courseCheckBox.add(cb);
            courseBox.add(cb);
            yPos += 25;
        }
        courseBox.setPreferredSize(new java.awt.Dimension(230, Math.max(200, yPos + 10)));

        scrollCourse = new JScrollPane(courseBox);
        scrollCourse.setBounds(140, 102, 250, 92);
        scrollCourse.setBorder(BorderFactory.createLineBorder(HogwartsTheme.ANTIQUE_GOLD, 1));

        addBtn = new JButton("Add");
        addBtn.setBounds(50, 203, 100, 36);
        HogwartsTheme.styleActionButton(addBtn);

        updBtn = new JButton("Update");
        updBtn.setBounds(160, 203, 100, 36);
        HogwartsTheme.styleActionButton(updBtn);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(270, 203, 100, 36);
        HogwartsTheme.styleActionButton(deleteBtn);

        bannerLogo = new JLabel(HogwartsTheme.loadScaledIcon("/images/hogwarts_banner.png", 285, 200));
        bannerLogo.setBounds(445, 38, 285, 200);

        panelInputs = HogwartsTheme.createCardPanel();
        panelInputs.setBounds(180, 135, 780, 250);
        panelInputs.add(panelTitle);
        panelInputs.add(studentId);
        panelInputs.add(idInput);
        panelInputs.add(studentName);
        panelInputs.add(nameInput);
        panelInputs.add(studentCourse);
        panelInputs.add(addBtn);
        panelInputs.add(updBtn);
        panelInputs.add(deleteBtn);
        panelInputs.add(scrollCourse);
        panelInputs.add(bannerLogo);
        add(panelInputs);

        searchInput = new JTextField();
        searchInput.setBounds(180, 395, 250, 26);
        searchInput.setToolTipText("Type full/partial Student ID or Name and press Enter");
        searchInput.addActionListener(e -> performSmartSearch());
        add(searchInput);

        searchBtn = new JButton("Binary Search");
        searchBtn.setBounds(440, 395, 130, 26);
        HogwartsTheme.styleActionButton(searchBtn);
        add(searchBtn);

        sortBtn = new JButton("Sort A-Z");
        sortBtn.setBounds(580, 395, 100, 26);
        HogwartsTheme.styleActionButton(sortBtn);
        add(sortBtn);

        tableModel = new DefaultTableModel();
        tableModel.addColumn("ID");
        tableModel.addColumn("Name");
        tableModel.addColumn("Enrolled Courses");
        tableModel.addColumn("GWA");

        table = new JTable(tableModel);
        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(180, 430, 780, 215);
        HogwartsTheme.styleTable(table, scrollPane);
        add(scrollPane);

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

        table.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) {
                int row = table.getSelectedRow();
                if (row != -1) {
                    int modelRow = table.convertRowIndexToModel(row);
                    String selectedId = tableModel.getValueAt(modelRow, 0).toString();
                    idInput.setText(selectedId);
                    nameInput.setText(tableModel.getValueAt(modelRow, 1).toString());

                    Student s = LinearSearch.findStudentById(studentList, selectedId);
                    if (s != null) {
                        for (JCheckBox cb : courseCheckBox) {
                            cb.setSelected(s.getEnrolledCourses().contains(cb.getText()));
                        }
                    }
                }
            }
        });

        students.addActionListener(this);
        courses.addActionListener(this);
        grades.addActionListener(this);
        transcript.addActionListener(this);
        report.addActionListener(this);
        attendance.addActionListener(this);
        addBtn.addActionListener(this);
        updBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        searchBtn.addActionListener(this);
        sortBtn.addActionListener(this);

        studentList = StudentManager.getAllStudents();
        refreshTable(studentList);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addBtn) {
            addStudent();
        } else if (e.getSource() == updBtn) {
            updateStudent();
        } else if (e.getSource() == deleteBtn) {
            deleteStudent();
        } else if (e.getSource() == sortBtn) {
            BubbleSort.sortStudentsByName(studentList);
            refreshTable(studentList);
        } else if (e.getSource() == searchBtn) {
            performSmartSearch();
        } else if (e.getSource() == btnLogout) {
            logout();
        } else if (e.getSource() == courses) {
            new CourseBranch().setVisible(true);
            this.dispose();
        } else if (e.getSource() == grades) {
            new GradesBranch().setVisible(true);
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

    private void addStudent() {
        String nameText = nameInput.getText().trim();
        if (nameText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter student name.");
            return;
        }

        Student student = new Student(nameText);
        for (JCheckBox cb : courseCheckBox) {
            if (cb.isSelected()) {
                student.enrollCourse(cb.getText());
            }
        }

        if (StudentManager.addStudent(student)) {
            studentList.add(student);
            refreshTable(studentList);
            clearInputs();
            JOptionPane.showMessageDialog(this, "Student Added Successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Database Error: Could not save student.");
        }
    }

    private void updateStudent() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a student from the table first.");
            return;
        }

        String nameText = nameInput.getText().trim();
        if (nameText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a name to update.");
            return;
        }

        String currentId = tableModel.getValueAt(table.convertRowIndexToModel(selectedRow), 0).toString();
        Student selectedStudent = LinearSearch.findStudentById(studentList, currentId);
        if (selectedStudent == null) {
            JOptionPane.showMessageDialog(this, "Student not found.");
            return;
        }

        ArrayList<String> updatedCourses = new ArrayList<>();
        for (JCheckBox cb : courseCheckBox) {
            if (cb.isSelected()) {
                updatedCourses.add(cb.getText());
            }
        }

        if (StudentManager.updateStudent(currentId, nameText) && studentDAO.updateStudentEnrollments(currentId, updatedCourses)) {
            selectedStudent.setName(nameText);
            selectedStudent.getEnrolledCourses().clear();
            for (String cName : updatedCourses) {
                selectedStudent.enrollCourse(cName);
            }
            refreshTable(studentList);
            clearInputs();
            JOptionPane.showMessageDialog(this,
                    "Student Updated Successfully!\nTotal Enrolled Courses: "
                    + selectedStudent.getEnrolledCourses().size());
        } else {
            JOptionPane.showMessageDialog(this, "Database Error: Could not update student.");
        }
    }

    private void deleteStudent() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a student from the table first.");
            return;
        }

        String currentId = tableModel.getValueAt(table.convertRowIndexToModel(selectedRow), 0).toString();
        int confirm = JOptionPane.showConfirmDialog(this, "Delete student " + currentId + "?", "Confirm", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION && StudentManager.deleteStudent(currentId)) {
            studentList.removeIf(s -> s.getID().equals(currentId));
            refreshTable(studentList);
            clearInputs();
            JOptionPane.showMessageDialog(this, "Student Deleted Successfully!");
        }
    }

    private void performSmartSearch() {
        String query = searchInput.getText().trim();
        if (query.isEmpty()) {
            refreshTable(studentList);
            return;
        }

        int foundIndex = BinarySearch.searchStudentByName(studentList, query);
        if (foundIndex == -1) {
            foundIndex = BinarySearch.searchStudentById(studentList, query);
             searchInput.setText(" ");
        }

        if (foundIndex != -1) {
            displaySingleStudent(studentList.get(foundIndex));
            searchInput.setText(" ");
            return;
        }

        ArrayList<Student> matches = LinearSearch.searchStudentsPartial(studentList, query);
        if (matches.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No student found matching \"" + query + "\".");
            refreshTable(studentList);
        } else if (matches.size() == 1) {
            displaySingleStudent(matches.get(0));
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
                    displaySingleStudent(chosenStudent);
                }
            } else {
                refreshTable(matches);
            }
        }
    }

    private void displaySingleStudent(Student s) {
        ArrayList<Student> single = new ArrayList<>();
        single.add(s);
        refreshTable(single);
        table.setRowSelectionInterval(0, 0);
        idInput.setText(s.getID());
        nameInput.setText(s.getName());
        for (JCheckBox cb : courseCheckBox) {
            cb.setSelected(s.getEnrolledCourses().contains(cb.getText()));
        }
    }

    private void clearInputs() {
        nameInput.setText("");
        idInput.setText("");
        for (JCheckBox cb : courseCheckBox) {
            cb.setSelected(false);
        }
    }

    public void refreshTable(ArrayList<Student> listToDisplay) {
        tableModel.setRowCount(0);
        for (Student s : listToDisplay) {
            String gwaDisplay = (s.getGwa() > 0.0) ? String.format("%.2f", s.getGwa()) : "N/A";
            tableModel.addRow(new Object[]{
                s.getID(),
                s.getName(),
                s.getEnrolledCourses() != null ? s.getEnrolledCourses().size() : 0,
                gwaDisplay
            });
        }
    }
}