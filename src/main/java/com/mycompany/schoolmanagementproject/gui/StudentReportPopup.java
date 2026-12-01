
package com.mycompany.schoolmanagementproject.gui;

import com.mycompany.schoolmanagementproject.designsupport.BackgroundPanel;
import com.mycompany.schoolmanagementproject.designsupport.HogwartsTheme;
import com.mycompany.schoolmanagementproject.manager.GradesManager;
import com.mycompany.schoolmanagementproject.manager.ReportManager;
import com.mycompany.schoolmanagementproject.manager.StudentManager;
import com.mycompany.schoolmanagementproject.model.Grades;
import com.mycompany.schoolmanagementproject.model.StudentReport;
import com.mycompany.schoolmanagementproject.datastructures.LinearSearch;

import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class StudentReportPopup extends JDialog {

    private GradesManager gradesManager;
    private ReportManager reportManager;

    private JPanel infoCard, header;

    private JLabel headerLabel, popupCrest;
    private JLabel studentIdLabel, studentNameLabel;
    private JLabel programLabel, statusLabel;

    private JTable popupTable;
    private DefaultTableModel popupModel;
    private JScrollPane popupScrollPane;

    private JButton closeButton;

    public StudentReportPopup(JFrame parent, StudentReport studentReport) {

        super(parent, "Student Performance Information", true);

        setSize(540, 455);
        setLayout(null);
        setLocationRelativeTo(parent);
        setResizable(false);

        setContentPane(new BackgroundPanel("/images/hogwarts_bg.jpg"));

        gradesManager = new GradesManager();
        reportManager = new ReportManager();

        // HEADER
        header = HogwartsTheme.createBannerPanel();
        header.setBounds(0, 0, 540, 38);

        headerLabel = new JLabel("Student Academic Report", SwingConstants.CENTER);
        headerLabel.setBounds(0, 4, 540, 30);
        HogwartsTheme.styleBannerTitle(headerLabel);
        header.add(headerLabel);
        add(header);

        
        infoCard = HogwartsTheme.createCardPanel();
        infoCard.setBounds(20, 50, 485, 115);

        popupCrest = new JLabel(
                HogwartsTheme.loadScaledIcon("/images/hogwarts_crest.png", 76, 76)
        );
        popupCrest.setBounds(15, 19, 76, 76);
        infoCard.add(popupCrest);

        studentIdLabel = new JLabel("Student ID:  " + studentReport.getStudentId());
        studentIdLabel.setBounds(105, 12, 360, 22);
        infoCard.add(studentIdLabel);

        studentNameLabel = new JLabel("Name:  " + studentReport.getName());
        studentNameLabel.setBounds(105, 36, 360, 22);
        infoCard.add(studentNameLabel);

        programLabel = new JLabel("Program:  " + studentReport.getProgram());
        programLabel.setBounds(105, 60, 360, 22);
        infoCard.add(programLabel);

        String gwaString = (studentReport.getGwa() > 0.0)
                ? String.format("%.2f", studentReport.getGwa())
                : "N/A";

        String standing = reportManager.getStandingText(studentReport.getGwa());

        statusLabel = new JLabel(
                "GWA:  " + gwaString + "   |   Status:  " + standing
        );
        statusLabel.setBounds(105, 84, 370, 22);
        infoCard.add(statusLabel);

        add(infoCard);

        
        popupModel = new DefaultTableModel(
                new String[]{"Enrolled Course", "Score", "Remarks"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        ArrayList<String> enrolledCourses =
                StudentManager.getEnrolledCourses(studentReport.getStudentId());

        ArrayList<Grades> studentGrades =
                gradesManager.getGradesByStudentId(studentReport.getStudentId());

        for (String courseName : enrolledCourses) {

            Grades grade = LinearSearch.findGradeByCourse(studentGrades, courseName);

            String scoreValue = (grade != null)
                    ? String.format("%.2f", grade.getScore())
                    : "Not Graded";

            String remarkValue = (grade != null)
                    ? ((grade.getScore() >= 75.0
                    || (grade.getScore() <= 3.0 && grade.getScore() >= 1.0))
                    ? "Passed" : "Failed")
                    : "Pending";

            popupModel.addRow(new Object[]{
                courseName,
                scoreValue,
                remarkValue
            });
        }

        popupTable = new JTable(popupModel);
        popupScrollPane = new JScrollPane(popupTable);
        popupScrollPane.setBounds(20, 177, 485, 180);
        HogwartsTheme.styleTable(popupTable, popupScrollPane);
        add(popupScrollPane);

       
        closeButton = new JButton("Close");
        closeButton.setBounds(205, 370, 120, 34);
        HogwartsTheme.styleActionButton(closeButton);
        closeButton.addActionListener(e -> dispose());
        add(closeButton);

        
        HogwartsTheme.applyComponentTheme(getContentPane());
        statusLabel.setForeground(HogwartsTheme.SOFT_GOLD);
    }
}
