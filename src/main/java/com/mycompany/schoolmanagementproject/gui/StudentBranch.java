package com.mycompany.schoolmanagementproject.gui;

import com.mycompany.schoolmanagementproject.manager.StudentManager;
import com.mycompany.schoolmanagementproject.model.Student;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class StudentBranch extends JFrame implements ActionListener {

    private final Color BTN_BLUE = new Color(30, 105, 185);
    private final Color NAVY_ACTIVE = new Color(27, 46, 75);
    private final Color BORDER_COLOR = new Color(200, 220, 240);

    JButton students, courses, grades, transcript, report, attendance;
    JButton addBtn, updBtn, deleteBtn, searchBtn, sortBtn;
    
    JPanel panelInputs, courseBox;
    GradientPanel panelTitle;
    JLabel title, studentId, studentName, studentCourse;
    JTextField nameInput, idInput, searchInput;
    
    DefaultTableModel tableModel;
    JTable table;
    JScrollPane scrollPane, scrollCourse;
    
    ArrayList<Student> studentList;
    ArrayList<JCheckBox> courseCheckBox;

    public StudentBranch() {
        setTitle("School Management System");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- FULL WINDOW SKY GRADIENT ---
        GradientPanel windowSky = new GradientPanel(new Color(180, 215, 248), new Color(238, 246, 255), false);
        setContentPane(windowSky);
        setLayout(null);
        
        // Sidebar Navigation
        students = createSidebarBtn("Students", 30, true);
        courses = createSidebarBtn("Courses", 90, false);
        grades = createSidebarBtn("Grades", 150, false);
        transcript = createSidebarBtn("Transcript", 210, false);
        report = createSidebarBtn("Report", 270, false);
        attendance = createSidebarBtn("Attendance", 330, false);
        
        // Input Card Panel
        panelInputs = new JPanel();
        panelInputs.setBackground(Color.WHITE);
        panelInputs.setBounds(180, 30, 600, 270);
        panelInputs.setBorder(BorderFactory.createLineBorder(BORDER_COLOR, 1));
        panelInputs.setLayout(null);

        panelTitle = new GradientPanel(new Color(45, 115, 205), new Color(155, 205, 250), true);
        panelTitle.setBounds(0, 0, 600, 32);
        
        title = new JLabel("Student Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 14));
        title.setForeground(Color.WHITE);
        title.setBounds(20, 4, 200, 25);
        panelTitle.add(title);
        panelInputs.add(panelTitle);

        studentId = new JLabel("Student ID: ");
        studentId.setFont(new Font("Segoe UI", Font.BOLD, 12));
        studentId.setBounds(30, 45, 100, 25);
        panelInputs.add(studentId);

        idInput = new JTextField();
        idInput.setBounds(140, 45, 250, 22);
        idInput.setEditable(false);
        panelInputs.add(idInput);

        studentName = new JLabel("Name:");
        studentName.setFont(new Font("Segoe UI", Font.BOLD, 12));
        studentName.setBounds(30, 75, 100, 25);
        panelInputs.add(studentName);

        nameInput = new JTextField();
        nameInput.setBounds(140, 75, 250, 22);
        panelInputs.add(nameInput);

        studentCourse = new JLabel("Courses: ");
        studentCourse.setFont(new Font("Segoe UI", Font.BOLD, 12));
        studentCourse.setBounds(30, 105, 100, 25);
        panelInputs.add(studentCourse);

        courseCheckBox = new ArrayList<>();
        courseBox = new JPanel();
        courseBox.setBackground(Color.WHITE);
        courseBox.setLayout(null);

        ArrayList<String> availableCourses = StudentManager.getAvailableCourses();
        int yPos = 8;
        for (String cName : availableCourses) {
            JCheckBox cb = new JCheckBox(cName);
            cb.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            cb.setBounds(10, yPos, 200, 20);
            cb.setBackground(Color.WHITE);
            courseCheckBox.add(cb);
            courseBox.add(cb);
            yPos += 22;
        }
        courseBox.setPreferredSize(new java.awt.Dimension(230, Math.max(100, yPos + 10)));

        scrollCourse = new JScrollPane(courseBox);
        scrollCourse.setBounds(140, 105, 250, 95);
        scrollCourse.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        panelInputs.add(scrollCourse);

        // Uniform Blue Action Buttons
        addBtn = createBlueBtn("Add", 50, 215, 100, 36);
        addBtn.addActionListener(this);
        panelInputs.add(addBtn);

        updBtn = createBlueBtn("Update", 160, 215, 100, 36);
        updBtn.addActionListener(this);
        panelInputs.add(updBtn);

        deleteBtn = createBlueBtn("Delete", 270, 215, 100, 36);
        deleteBtn.addActionListener(this);
        panelInputs.add(deleteBtn);

        add(panelInputs);

        // Search Bar
        searchInput = new JTextField();
        searchInput.setBounds(180, 320, 250, 26);
        add(searchInput);

        searchBtn = createBlueBtn("Search", 440, 320, 100, 26);
        searchBtn.addActionListener(this);
        add(searchBtn);

        sortBtn = createBlueBtn("Sort A-Z", 550, 320, 100, 26);
        sortBtn.addActionListener(this);
        add(sortBtn);

        // Table
        studentList = new ArrayList<>();
        tableModel = new DefaultTableModel();
        tableModel.addColumn("ID");
        tableModel.addColumn("Name");
        tableModel.addColumn("Enrolled Courses");
        tableModel.addColumn("GWA");

        table = new JTable(tableModel);
        table.setRowHeight(26);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setSelectionBackground(new Color(218, 236, 253));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));

        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(180, 355, 700, 270);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        add(scrollPane);

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row != -1) {
                    String selectedId = tableModel.getValueAt(row, 0).toString();
                    idInput.setText(selectedId);
                    nameInput.setText(tableModel.getValueAt(row, 1).toString());

                    for (Student s : studentList) {
                        if (s.getID().equals(selectedId)) {
                            for (JCheckBox cb : courseCheckBox) {
                                cb.setSelected(s.getEnrolledCourses().contains(cb.getText()));
                            }
                            break;
                        }
                    }
                }
            }
        });

        studentList = StudentManager.getAllStudents();
        refreshTable();
    }

    private JButton createSidebarBtn(String text, int y, boolean isActive) {
        JButton btn = new JButton(text);
        btn.setBounds(20, y, 150, 50);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        if (isActive) {
            btn.setBackground(NAVY_ACTIVE);
            btn.setForeground(Color.WHITE);
        } else {
            btn.setBackground(Color.WHITE);
            btn.setForeground(NAVY_ACTIVE);
            btn.setBorder(BorderFactory.createLineBorder(BORDER_COLOR, 1));
        }
        btn.addActionListener(this);
        add(btn);
        return btn;
    }

    private JButton createBlueBtn(String text, int x, int y, int w, int h) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, w, h);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBackground(BTN_BLUE);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        return btn;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String nameText = (nameInput != null) ? nameInput.getText().trim() : "";
        String idText = (idInput != null) ? idInput.getText().trim() : "";
        
        if (e.getSource() == addBtn) {
            if (nameText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter student name.");
                return;
            }

            Student student = new Student(nameText);
            for (JCheckBox cb : courseCheckBox) {
                if (cb.isSelected()) student.enrollCourse(cb.getText());
            }

            if (StudentManager.addStudent(student)) {
                studentList.add(student);
                refreshTable();
                nameInput.setText("");
                idInput.setText("");
                for (JCheckBox cb : courseCheckBox) cb.setSelected(false);
                JOptionPane.showMessageDialog(this, "Student Added Successfully!");
            }
        }

        if (e.getSource() == updBtn) {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Select a student from the table first.");
                return;
            }
            if (nameText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a name to update.");
                return;
            }

            String currentId = tableModel.getValueAt(selectedRow, 0).toString();
            if (StudentManager.updateStudent(currentId, nameText)) {
                for (Student s : studentList) {
                    if (s.getID().equals(currentId)) {
                        s.setName(nameText);
                        break;
                    }
                }
                refreshTable();
                nameInput.setText("");
                idInput.setText("");
                for (JCheckBox cb : courseCheckBox) cb.setSelected(false);
                JOptionPane.showMessageDialog(this, "Student Updated Successfully!");
            }
        }

        if (e.getSource() == deleteBtn) {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Select a student from the table first.");
                return;
            }

            String currentId = tableModel.getValueAt(selectedRow, 0).toString();
            if (JOptionPane.showConfirmDialog(this, "Delete student " + currentId + "?", "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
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
            if (foundIndex == -1) foundIndex = binarySearchById(studentList, query);

            if (foundIndex != -1) {
                Student s = studentList.get(foundIndex);
                tableModel.setRowCount(0);
                String gwaDisplay = (s.getGwa() > 0.0) ? String.format("%.2f", s.getGwa()) : "N/A";
                tableModel.addRow(new Object[]{s.getID(), s.getName(), s.getEnrolledCourses().size(), gwaDisplay});
                JOptionPane.showMessageDialog(this, "Student found via Binary Search at sorted position [" + foundIndex + "]!");
            } else {
                JOptionPane.showMessageDialog(this, "No student found matching query.");
                refreshTable();
            }
        }

        if (e.getSource() == courses) {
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

    public int binarySearchByName(ArrayList<Student> list, String target) {
        int low = 0, high = list.size() - 1;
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
        int low = 0, high = list.size() - 1;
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
            tableModel.addRow(new Object[] {
                list.getID(), 
                list.getName(), 
                list.getEnrolledCourses() != null ? list.getEnrolledCourses().size() : 0, 
                gwaDisplay
            });
        }
    }
}