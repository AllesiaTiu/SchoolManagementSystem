package com.mycompany.schoolmanagementproject.gui;

import com.mycompany.schoolmanagementproject.databaseAccess.UserDAO;
import com.mycompany.schoolmanagementproject.model.AttendanceRecord;
import com.mycompany.schoolmanagementproject.model.Grades;
import com.mycompany.schoolmanagementproject.model.Student;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class UserDashboardGUI extends JFrame implements ActionListener {

    private static final Color GOLD = new Color(240, 195, 75);
    private static final Color DARK_GOLD = new Color(184, 138, 44);
    private static final Color CARD_BG = new Color(28, 22, 34);
    private static final Color NAV_IDLE = new Color(28, 24, 38);
    private static final Color NAV_ACTIVE = new Color(105, 28, 34);
    private static final Color TEXT_LIGHT = new Color(248, 242, 228);
    private static final Color TEXT_MUTED = new Color(205, 192, 165);

    private Student loggedInStudent;
    private UserDAO userDAO;

    private JPanel contentPane, panelTitle, card1, card2, card3, card4, profilePanel;
    private JButton btnDashboard, btnCourses, btnGrades, btnAttendance, btnTranscript, btnLogout, btnUploadPhoto;
    private JLabel welcomeTitle, sectionTitle, lblProfileId;
    private JLabel lblCard1Title, lblCard2Title, lblCard3Title, lblCard4Title;
    private JLabel lblTotalCoursesVal, lblGwaVal, lblAttendanceRateVal, lblStandingVal;

    private DefaultTableModel tableModel;
    private JTable table;
    private JScrollPane scrollPane;

    private Image bgImage;
    private BufferedImage profileImage;

    public UserDashboardGUI(Student student) {
        this.loggedInStudent = student;
        this.userDAO = new UserDAO();

        setTitle("School Management System - Student Dashboard");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        loadBackgroundImage();
        loadProfileImage();

        contentPane = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawBackground(g);
            }
        };
        contentPane.setLayout(null);
        setContentPane(contentPane);

       
        profilePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawProfilePicture(g);
            }
        };
        profilePanel.setOpaque(false);
        profilePanel.setBounds(35, 16, 120, 102);
        profilePanel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        profilePanel.setToolTipText("Click to change profile picture");
        profilePanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                chooseProfilePicture();
            }
        });
        add(profilePanel);

        lblProfileId = new JLabel(loggedInStudent.getID(), SwingConstants.CENTER);
        lblProfileId.setFont(new Font("Georgia", Font.BOLD, 11));
        lblProfileId.setForeground(GOLD);
        lblProfileId.setBounds(20, 118, 150, 18);
        add(lblProfileId);

        btnUploadPhoto = new JButton("Change Photo");
        btnUploadPhoto.setBounds(35, 138, 120, 24);
        btnUploadPhoto.setFont(new Font("Georgia", Font.BOLD, 11));
        btnUploadPhoto.setBackground(new Color(45, 32, 24));
        btnUploadPhoto.setForeground(GOLD);
        btnUploadPhoto.setFocusPainted(false);
        btnUploadPhoto.setBorder(new LineBorder(DARK_GOLD, 1));
        btnUploadPhoto.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnUploadPhoto.addActionListener(this);
        add(btnUploadPhoto);

      
        btnDashboard = new JButton("Dashboard");
        btnDashboard.setBounds(20, 174, 150, 42);
        styleNavButton(btnDashboard);
        add(btnDashboard);

        btnCourses = new JButton("My Courses");
        btnCourses.setBounds(20, 224, 150, 42);
        styleNavButton(btnCourses);
        add(btnCourses);

        btnGrades = new JButton("My Grades");
        btnGrades.setBounds(20, 274, 150, 42);
        styleNavButton(btnGrades);
        add(btnGrades);

        btnAttendance = new JButton("My Attendance");
        btnAttendance.setBounds(20, 324, 150, 42);
        styleNavButton(btnAttendance);
        add(btnAttendance);

        btnTranscript = new JButton("My Transcript");
        btnTranscript.setBounds(20, 374, 150, 42);
        styleNavButton(btnTranscript);
        add(btnTranscript);

        btnLogout = new JButton("Logout");
        btnLogout.setBounds(20, 595, 150, 44);
        btnLogout.setFont(new Font("Georgia", Font.BOLD, 13));
        btnLogout.setBackground(new Color(125, 28, 28));
        btnLogout.setForeground(TEXT_LIGHT);
        btnLogout.setFocusPainted(false);
        btnLogout.setOpaque(true);
        btnLogout.setBorder(new LineBorder(new Color(220, 110, 110), 1));
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogout.addActionListener(this);
        add(btnLogout);

    
        panelTitle = new JPanel();
        panelTitle.setLayout(null);
        panelTitle.setBounds(190, 22, 770, 44);
        panelTitle.setBackground(new Color(95, 26, 30));
        panelTitle.setBorder(new LineBorder(DARK_GOLD, 1));

        welcomeTitle = new JLabel("Welcome back, " + loggedInStudent.getName() + " (" + loggedInStudent.getID() + ")");
        welcomeTitle.setFont(new Font("Georgia", Font.BOLD, 16));
        welcomeTitle.setForeground(GOLD);
        welcomeTitle.setBounds(18, 9, 730, 26);
        panelTitle.add(welcomeTitle);
        add(panelTitle);

  
        card1 = new JPanel();
        card1.setLayout(null);
        card1.setBounds(190, 80, 185, 82);
        styleCard(card1);
        lblCard1Title = new JLabel("Enrolled Subjects");
        lblCard1Title.setFont(new Font("Georgia", Font.PLAIN, 12));
        lblCard1Title.setForeground(TEXT_MUTED);
        lblCard1Title.setBounds(15, 12, 160, 18);
        card1.add(lblCard1Title);
        lblTotalCoursesVal = new JLabel("0 Subjects");
        lblTotalCoursesVal.setFont(new Font("Georgia", Font.BOLD, 19));
        lblTotalCoursesVal.setForeground(TEXT_LIGHT);
        lblTotalCoursesVal.setBounds(15, 38, 155, 28);
        card1.add(lblTotalCoursesVal);
        add(card1);

        card2 = new JPanel();
        card2.setLayout(null);
        card2.setBounds(385, 80, 185, 82);
        styleCard(card2);
        lblCard2Title = new JLabel("Current GWA");
        lblCard2Title.setFont(new Font("Georgia", Font.PLAIN, 12));
        lblCard2Title.setForeground(TEXT_MUTED);
        lblCard2Title.setBounds(15, 12, 160, 18);
        card2.add(lblCard2Title);
        lblGwaVal = new JLabel("0.00");
        lblGwaVal.setFont(new Font("Georgia", Font.BOLD, 20));
        lblGwaVal.setForeground(GOLD);
        lblGwaVal.setBounds(15, 38, 155, 28);
        card2.add(lblGwaVal);
        add(card2);

        card3 = new JPanel();
        card3.setLayout(null);
        card3.setBounds(580, 80, 185, 82);
        styleCard(card3);
        lblCard3Title = new JLabel("Attendance Rate");
        lblCard3Title.setFont(new Font("Georgia", Font.PLAIN, 12));
        lblCard3Title.setForeground(TEXT_MUTED);
        lblCard3Title.setBounds(15, 12, 160, 18);
        card3.add(lblCard3Title);
        lblAttendanceRateVal = new JLabel("100%");
        lblAttendanceRateVal.setFont(new Font("Georgia", Font.BOLD, 20));
        lblAttendanceRateVal.setForeground(TEXT_LIGHT);
        lblAttendanceRateVal.setBounds(15, 38, 155, 28);
        card3.add(lblAttendanceRateVal);
        add(card3);

        card4 = new JPanel();
        card4.setLayout(null);
        card4.setBounds(775, 80, 185, 82);
        styleCard(card4);
        lblCard4Title = new JLabel("Academic Standing");
        lblCard4Title.setFont(new Font("Georgia", Font.PLAIN, 12));
        lblCard4Title.setForeground(TEXT_MUTED);
        lblCard4Title.setBounds(15, 12, 160, 18);
        card4.add(lblCard4Title);
        lblStandingVal = new JLabel("Regular");
        lblStandingVal.setFont(new Font("Georgia", Font.BOLD, 16));
        lblStandingVal.setForeground(new Color(85, 215, 130));
        lblStandingVal.setBounds(15, 38, 160, 28);
        card4.add(lblStandingVal);
        add(card4);

      
        sectionTitle = new JLabel("My Enrolled Courses & Academic Performance");
        sectionTitle.setFont(new Font("Georgia", Font.BOLD, 15));
        sectionTitle.setForeground(GOLD);
        sectionTitle.setBounds(190, 176, 520, 26);
        add(sectionTitle);

        tableModel = new DefaultTableModel(new String[]{"Course Name", "Grade / Score", "Remarks", "Units"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        table = new JTable(tableModel);
        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(190, 208, 770, 431);
        styleTable();
        add(scrollPane);

        setActiveNavButton(btnDashboard);
        loadDashboardData();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnUploadPhoto) {
            chooseProfilePicture();
        } else if (e.getSource() == btnLogout) {
            logout();
        } else if (e.getSource() == btnDashboard) {
            showDashboard();
        } else if (e.getSource() == btnCourses) {
            showCourses();
        } else if (e.getSource() == btnGrades) {
            showGrades();
        } else if (e.getSource() == btnAttendance) {
            showAttendance();
        } else if (e.getSource() == btnTranscript) {
            showTranscript();
        }
    }

   

    private void showDashboard() {
        setActiveNavButton(btnDashboard);
        sectionTitle.setText("My Enrolled Courses & Academic Performance");
        tableModel.setColumnIdentifiers(new String[]{"Course Name", "Grade / Score", "Remarks", "Units"});
        loadDashboardData();
    }

    private void showCourses() {
        setActiveNavButton(btnCourses);
        sectionTitle.setText("All Enrolled Courses");
        tableModel.setColumnIdentifiers(new String[]{"No.", "Course Name", "Status", "Units"});
        tableModel.setRowCount(0);

        ArrayList<String> enrolledCourses = userDAO.getStudentCourses(loggedInStudent.getID());
        int num = 1;
        for (String course : enrolledCourses) {
            tableModel.addRow(new Object[]{num++, course, "Enrolled / Active", "3 Units"});
        }
    }

    private void showGrades() {
        setActiveNavButton(btnGrades);
        sectionTitle.setText("My Official Course Grades");
        tableModel.setColumnIdentifiers(new String[]{"Course Name", "Score / Rating", "Evaluation"});
        tableModel.setRowCount(0);

        ArrayList<Grades> gradesList = userDAO.getStudentGrades(loggedInStudent.getID());
        for (Grades g : gradesList) {
            String remark = getGradeRemark(g.getScore());
            tableModel.addRow(new Object[]{g.getCourseId(), String.format("%.2f", g.getScore()), remark});
        }
    }

    private void showAttendance() {
        setActiveNavButton(btnAttendance);
        sectionTitle.setText("My Attendance History");
        tableModel.setColumnIdentifiers(new String[]{"Date (YYYY-MM-DD)", "Subject", "Status"});
        tableModel.setRowCount(0);

        ArrayList<AttendanceRecord> attList = userDAO.getStudentAttendance(loggedInStudent.getID());
        for (AttendanceRecord a : attList) {
            tableModel.addRow(new Object[]{a.getDate(), a.getCourseName(), a.getStatus()});
        }
    }

    private void showTranscript() {
        setActiveNavButton(btnTranscript);
        sectionTitle.setText("My Academic Transcript");
        tableModel.setColumnIdentifiers(new String[]{"No.", "Course Name", "Grade", "Remarks"});
        tableModel.setRowCount(0);

        ArrayList<Grades> gradesList = userDAO.getStudentGrades(loggedInStudent.getID());
        int num = 1;
        for (Grades g : gradesList) {
            String remark = getGradeRemark(g.getScore());
            tableModel.addRow(new Object[]{num++, g.getCourseId(), String.format("%.2f", g.getScore()), remark});
        }

        JOptionPane.showMessageDialog(this,
                "Total Earned Units: " + (gradesList.size() * 3) + "\nOverall GWA: " + lblGwaVal.getText(),
                "Transcript Summary",
                JOptionPane.INFORMATION_MESSAGE);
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

    
    public void loadDashboardData() {
        ArrayList<String> enrolledCourses = userDAO.getStudentCourses(loggedInStudent.getID());
        ArrayList<Grades> gradesList = userDAO.getStudentGrades(loggedInStudent.getID());
        ArrayList<AttendanceRecord> attendanceList = userDAO.getStudentAttendance(loggedInStudent.getID());

     
        lblTotalCoursesVal.setText(enrolledCourses.size() + " Subjects");


        double gwa = loggedInStudent.getGwa();
        if (gwa > 0.0) {
            lblGwaVal.setText(String.format("%.2f", gwa));
            if (gwa >= 90.0 || (gwa <= 1.75 && gwa >= 1.0)) {
                lblStandingVal.setText("Dean's Lister");
                lblStandingVal.setForeground(new Color(85, 215, 130));
            } else if (gwa >= 75.0 || (gwa <= 3.0 && gwa > 1.75)) {
                lblStandingVal.setText("Good Standing");
                lblStandingVal.setForeground(new Color(120, 185, 255));
            } else {
                lblStandingVal.setText("Academic Warning");
                lblStandingVal.setForeground(new Color(235, 95, 95));
            }
        } else {
            lblGwaVal.setText("N/A");
            lblStandingVal.setText("In Progress");
            lblStandingVal.setForeground(GOLD);
        }

       
        if (!attendanceList.isEmpty()) {
            int presentCount = 0;
            for (AttendanceRecord a : attendanceList) {
                if (a.getStatus().equalsIgnoreCase("Present")) {
                    presentCount++;
                }
            }
            double percentage = ((double) presentCount / attendanceList.size()) * 100;
            lblAttendanceRateVal.setText(String.format("%.0f%%", percentage));
        } else {
            lblAttendanceRateVal.setText("100%");
        }

        
        tableModel.setRowCount(0);
        for (String courseName : enrolledCourses) {
            String scoreText = "In Progress";
            String remarkText = "Ongoing";

            for (Grades g : gradesList) {
                if (g.getCourseId().equalsIgnoreCase(courseName)) {
                    scoreText = String.format("%.2f", g.getScore());
                    remarkText = getGradeRemark(g.getScore());
                    break;
                }
            }
            tableModel.addRow(new Object[]{courseName, scoreText, remarkText, "3 Units"});
        }
    }

    private String getGradeRemark(double score) {
        if (score >= 75.0 || (score <= 3.0 && score >= 1.0)) {
            return "Passed";
        }
        return "Failed";
    }


    private void styleNavButton(JButton btn) {
        btn.setFont(new Font("Georgia", Font.BOLD, 13));
        btn.setBackground(NAV_IDLE);
        btn.setForeground(TEXT_LIGHT);
        btn.setOpaque(true);
        btn.setFocusPainted(false);
        btn.setBorder(new LineBorder(DARK_GOLD, 1));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(this);
    }

    private void setActiveNavButton(JButton activeBtn) {
        JButton[] navButtons = {btnDashboard, btnCourses, btnGrades, btnAttendance, btnTranscript};
        for (JButton b : navButtons) {
            boolean isActive = (b == activeBtn);
            b.setBackground(isActive ? NAV_ACTIVE : NAV_IDLE);
            b.setForeground(isActive ? GOLD : TEXT_LIGHT);
            b.setBorder(new LineBorder(isActive ? GOLD : DARK_GOLD, isActive ? 2 : 1));
        }
    }

    private void styleCard(JPanel card) {
        card.setBackground(CARD_BG);
        Border outer = new LineBorder(DARK_GOLD, 1);
        Border topGoldAccent = BorderFactory.createMatteBorder(3, 0, 0, 0, GOLD);
        card.setBorder(BorderFactory.createCompoundBorder(outer, topGoldAccent));
    }

    private void styleTable() {
        table.setRowHeight(30);
        table.setFont(new Font("Georgia", Font.PLAIN, 13));
        table.setForeground(TEXT_LIGHT);
        table.setBackground(new Color(20, 18, 28));
        table.setGridColor(new Color(85, 68, 42));
        table.setSelectionBackground(new Color(105, 35, 38));
        table.setSelectionForeground(GOLD);
        table.setShowVerticalLines(false);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Georgia", Font.BOLD, 13));
        header.setBackground(new Color(88, 24, 30));
        header.setForeground(GOLD);
        header.setReorderingAllowed(false);

        scrollPane.getViewport().setBackground(new Color(18, 16, 24));
        scrollPane.setBorder(new LineBorder(DARK_GOLD, 1));

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(tbl, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? new Color(22, 20, 32) : new Color(28, 24, 36));
                    c.setForeground(TEXT_LIGHT);
                }

                String text = (value != null) ? value.toString() : "";
                if ("Passed".equalsIgnoreCase(text) || "Present".equalsIgnoreCase(text) || "Enrolled / Active".equalsIgnoreCase(text)) {
                    c.setForeground(new Color(85, 215, 130));
                } else if ("Failed".equalsIgnoreCase(text) || "Absent".equalsIgnoreCase(text)) {
                    c.setForeground(new Color(235, 95, 95));
                } else if ("Ongoing".equalsIgnoreCase(text) || "In Progress".equalsIgnoreCase(text) || "Late".equalsIgnoreCase(text)) {
                    c.setForeground(GOLD);
                }
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return c;
            }
        });
    }

  

    private void loadBackgroundImage() {
        try {
            URL url = getClass().getResource("/images/great_hall_bg.jpg");
            if (url == null) {
                url = getClass().getResource("/images/hogwarts_bg.jpg");
            }
            if (url != null) {
                bgImage = new ImageIcon(url).getImage();
            }
        } catch (Exception e) {
            bgImage = null;
        }
    }

    private void drawBackground(Graphics g) {
        if (bgImage != null) {
            g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
        }
        g.setColor(new Color(18, 16, 26, 205));
        g.fillRect(0, 0, getWidth(), getHeight());
    }

    private void loadProfileImage() {
        File savedFile = new File("profile_pics", loggedInStudent.getID() + ".png");
        if (savedFile.exists()) {
            try {
                profileImage = ImageIO.read(savedFile);
                return;
            } catch (IOException ignored) {
            }
        }

        try {
            URL defaultUrl = getClass().getResource("/images/default_profile.png");
            if (defaultUrl != null) {
                profileImage = ImageIO.read(defaultUrl);
            }
        } catch (IOException e) {
            profileImage = null;
        }
    }

    private void drawProfilePicture(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int size = 96;
        int x = (profilePanel.getWidth() - size) / 2;
        int y = 2;

        g2.setColor(new Color(245, 240, 230));
        g2.fillOval(x, y, size, size);

        if (profileImage != null) {
            g2.setClip(new Ellipse2D.Double(x + 2, y + 2, size - 4, size - 4));
            g2.drawImage(profileImage, x + 2, y + 2, size - 4, size - 4, null);
            g2.setClip(null);
        } else {
            g2.setColor(Color.BLACK);
            g2.fillOval(x + 30, y + 18, 36, 36);
            g2.fillArc(x + 14, y + 58, 68, 56, 0, 180);
        }

        g2.setColor(GOLD);
        g2.setStroke(new BasicStroke(2.5f));
        g2.drawOval(x, y, size, size);
        g2.dispose();
    }

    private void chooseProfilePicture() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Choose Profile Picture");
        chooser.setFileFilter(new FileNameExtensionFilter("Image Files (PNG, JPG, JPEG)", "png", "jpg", "jpeg"));

        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();
            try {
                BufferedImage original = ImageIO.read(selectedFile);
                if (original == null) {
                    JOptionPane.showMessageDialog(this, "Invalid image file selected.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int size = 200;
                BufferedImage resized = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
                Graphics2D g2 = resized.createGraphics();
                g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                g2.drawImage(original, 0, 0, size, size, null);
                g2.dispose();

                File dir = new File("profile_pics");
                if (!dir.exists()) {
                    dir.mkdirs();
                }
                File destFile = new File(dir, loggedInStudent.getID() + ".png");
                ImageIO.write(resized, "png", destFile);

                profileImage = resized;
                profilePanel.repaint();
                JOptionPane.showMessageDialog(this, "Profile picture updated!");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Failed to load image: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}