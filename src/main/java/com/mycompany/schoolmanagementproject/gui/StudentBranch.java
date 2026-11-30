package com.mycompany.schoolmanagementproject.gui;

import com.mycompany.schoolmanagementproject.designsupport.HogwartsTheme;
import com.mycompany.schoolmanagementproject.designsupport.BackgroundPanel;
import com.mycompany.schoolmanagementproject.manager.StudentManager;
import com.mycompany.schoolmanagementproject.model.Student;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class StudentBranch extends JFrame implements ActionListener {

    JButton students, courses, grades, transcript, report, attendance;
    JButton addBtn, updBtn, deleteBtn, searchBtn, sortBtn;

    JPanel panelInputs, panelTitle, courseBox;
    JLabel title, studentId, studentName, studentCourse, crestLogo, bannerLogo;
    JTextField nameInput, idInput, searchInput;

    DefaultTableModel tableModel;
    JTable table;
    JScrollPane scrollPane, scrollCourse;

    ArrayList<Student> studentList;
    ArrayList<JCheckBox> courseCheckBox;

    public StudentBranch() {
        setTitle("School Management System - Students");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        setContentPane(new BackgroundPanel("/images/hogwarts_bg.jpg"));

        students = new JButton("Students");
        students.setBounds(20, 30, 150, 50);
        HogwartsTheme.styleSidebarButton(students, true);
        add(students);

        courses = new JButton("Courses");
        courses.setBounds(20, 90, 150, 50);
        HogwartsTheme.styleSidebarButton(courses, false);
        add(courses);

        grades = new JButton("Grades");
        grades.setBounds(20, 150, 150, 50);
        HogwartsTheme.styleSidebarButton(grades, false);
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

        studentId = new JLabel("Student ID: ");
        studentId.setBounds(30, 42, 100, 25);

        idInput = new JTextField();
        idInput.setBounds(140, 42, 250, 22);
        idInput.setEditable(false);

        studentName = new JLabel("Name:");
        studentName.setBounds(30, 72, 100, 25);

        nameInput = new JTextField();
        nameInput.setBounds(140, 72, 250, 22);

        studentCourse = new JLabel("Courses: ");
        studentCourse.setBounds(30, 105, 100, 30);

        title = new JLabel("Student Management");
        title.setBounds(20, 0, 250, 30);
        HogwartsTheme.styleBannerTitle(title);

        panelTitle = HogwartsTheme.createBannerPanel();
        panelTitle.setBounds(0, 0, 780, 30);
        panelTitle.add(title);

        courseCheckBox = new ArrayList<>();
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
        scrollCourse.setBounds(140, 105, 250, 100);
        scrollCourse.setBorder(BorderFactory.createLineBorder(HogwartsTheme.ANTIQUE_GOLD, 1));

        addBtn = new JButton("Add");
        addBtn.setBounds(50, 225, 100, 38);
        HogwartsTheme.styleActionButton(addBtn);

        updBtn = new JButton("Update");
        updBtn.setBounds(160, 225, 100, 38);
        HogwartsTheme.styleActionButton(updBtn);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(270, 225, 100, 38);
        HogwartsTheme.styleActionButton(deleteBtn);

        // Hogwarts Banners placed cleanly in the empty right side!
        bannerLogo = new JLabel(HogwartsTheme.loadScaledIcon("/images/hogwarts_banner.png", 285, 230));
        bannerLogo.setBounds(445, 42, 285, 230);

        panelInputs = HogwartsTheme.createCardPanel();
        panelInputs.setBounds(180, 30, 780, 285);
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
        searchInput.setBounds(180, 330, 250, 25);
        add(searchInput);

        searchBtn = new JButton("Search");
        searchBtn.setBounds(440, 330, 100, 25);
        HogwartsTheme.styleActionButton(searchBtn);
        add(searchBtn);

        sortBtn = new JButton("Sort A-Z");
        sortBtn.setBounds(550, 330, 100, 25);
        HogwartsTheme.styleActionButton(sortBtn);
        add(sortBtn);

        studentList = new ArrayList<>();

        tableModel = new DefaultTableModel();
        tableModel.addColumn("ID");
        tableModel.addColumn("Name");
        tableModel.addColumn("Enrolled Courses");
        tableModel.addColumn("GWA");

        table = new JTable(tableModel);
        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(180, 365, 780, 270);
        HogwartsTheme.styleTable(table, scrollPane);
        add(scrollPane);

        HogwartsTheme.applyComponentTheme(getContentPane());

        
        table.getSelectionModel().addListSelectionListener(event -> {

    if (!event.getValueIsAdjusting()) {

        int row = table.getSelectedRow();

        if (row != -1) {

            int modelRow = table.convertRowIndexToModel(row);

            String selectedId = tableModel.getValueAt(modelRow, 0).toString();

            idInput.setText(selectedId);
            nameInput.setText(tableModel.getValueAt(modelRow, 1).toString());

            for (Student s : studentList) {

                if (s.getID().equals(selectedId)) {

                    for (JCheckBox cb : courseCheckBox) {
                        cb.setSelected(
                            s.getEnrolledCourses().contains(cb.getText())
                        );
                    }

                    break;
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
        refreshTable();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String nameText = (nameInput != null) ? nameInput.getText().trim() : "";

        if (e.getSource() == addBtn) {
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
                refreshTable();
                nameInput.setText("");
                idInput.setText("");
                for (JCheckBox cb : courseCheckBox) cb.setSelected(false);
                JOptionPane.showMessageDialog(this, "Student Added Successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Database Error: Could not save student.");
            }
        }


if (e.getSource() == updBtn) {
    int selectedRow = table.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this,
                "Select a student from the table first.");
        return;
    }

    if (nameText.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Please enter a name to update.");
        return;
    }

    String currentId = tableModel.getValueAt(
            table.convertRowIndexToModel(selectedRow), 0
    ).toString();

    // Find the student
    Student selectedStudent = null;

    for (Student s : studentList) {
        if (s.getID().equals(currentId)) {
            selectedStudent = s;
            break;
        }
    }

    if (selectedStudent == null) {
        JOptionPane.showMessageDialog(this, "Student not found.");
        return;
    }

    // Update student name in database
    if (StudentManager.updateStudent(currentId, nameText)) {

        // Update student name in ArrayList
        selectedStudent.setName(nameText);

        // Remove previous enrolled courses
        selectedStudent.getEnrolledCourses().clear();

        // Add newly selected courses
        for (JCheckBox cb : courseCheckBox) {
            if (cb.isSelected()) {
                selectedStudent.enrollCourse(cb.getText());
            }
        }

        // Refresh table and course count
        refreshTable();

        JOptionPane.showMessageDialog(this,
                "Student Updated Successfully!\n"
                + "Total Enrolled Courses: "
                + selectedStudent.getEnrolledCourses().size());

        nameInput.setText("");
        idInput.setText("");

        for (JCheckBox cb : courseCheckBox) {
            cb.setSelected(false);
        }

    } else {
        JOptionPane.showMessageDialog(this,
                "Database Error: Could not update student.");
    }
}

        if (e.getSource() == deleteBtn) {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Select a student from the table first.");
                return;
            }

            String currentId = tableModel.getValueAt(selectedRow, 0).toString();
            int confirm = JOptionPane.showConfirmDialog(this, "Delete student " + currentId + "?", "Confirm", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                if (StudentManager.deleteStudent(currentId)) {
                    studentList.removeIf(s -> s.getID().equals(currentId));
                    refreshTable();
                    nameInput.setText("");
                    idInput.setText("");
                    for (JCheckBox cb : courseCheckBox) cb.setSelected(false);
                    JOptionPane.showMessageDialog(this, "Student Deleted Successfully!");
                }
            }
        }

        if (e.getSource() == sortBtn) {
            bubbleSort(studentList);
            refreshTable();
        }

        if (e.getSource() == searchBtn) {
            String query = searchInput.getText().trim();
            if (query.isEmpty()) {
                refreshTable();
                return;
            }

            bubbleSort(studentList);

            int foundIndex = binarySearchByName(studentList, query);
            if (foundIndex == -1) {
                foundIndex = binarySearchById(studentList, query);
            }

            if (foundIndex != -1) {
                Student s = studentList.get(foundIndex);
                tableModel.setRowCount(0);
                String gwaDisplay = (s.getGwa() > 0.0) ? String.format("%.2f", s.getGwa()) : "N/A";
                tableModel.addRow(new Object[]{s.getID(), s.getName(), s.getEnrolledCourses().size(), gwaDisplay});
                JOptionPane.showMessageDialog(this, "Student found using Binary Search at sorted position [" + foundIndex + "]!");
            } else {
                JOptionPane.showMessageDialog(this, "No student found matching query (Binary Search).");
                refreshTable();
            }
        }

        if (e.getSource() == courses) {
            new CourseBranch().setVisible(true);
            this.dispose();
        }
        if (e.getSource() == grades) {
            new GradesBranch().setVisible(true);
            this.dispose();
        }
        if (e.getSource() == attendance) {
            new AttendanceBranch().setVisible(true);
            this.dispose();
        }
        if (e.getSource() == report) {
            new ReportBranch().setVisible(true);
            this.dispose();
        }
        if (e.getSource() == transcript) {
            new TranscriptBranch().setVisible(true);
            this.dispose();
        }
    }

    public int binarySearchByName(ArrayList<Student> list, String target) {
        int low = 0;
        int high = list.size() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = list.get(mid).getName().compareToIgnoreCase(target);
            if (cmp == 0) return mid;
            if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public int binarySearchById(ArrayList<Student> list, String target) {
        int low = 0;
        int high = list.size() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = list.get(mid).getID().compareToIgnoreCase(target);
            if (cmp == 0) return mid;
            if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public void bubbleSort(ArrayList<Student> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            for (int j = 0; j < list.size() - i - 1; j++) {
                if (list.get(j).getName().compareToIgnoreCase(list.get(j + 1).getName()) > 0) {
                    Student temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        for (Student list : studentList) {
            String gwaDisplay = (list.getGwa() > 0.0) ? String.format("%.2f", list.getGwa()) : "N/A";
            tableModel.addRow(new Object[]{
                list.getID(),
                list.getName(),
                list.getEnrolledCourses() != null ? list.getEnrolledCourses().size() : 0,
                gwaDisplay
            });
        }
    }
}