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
import java.awt.GradientPaint;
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
import javax.swing.border.LineBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class UserDashboardGUI extends JFrame implements ActionListener {

    private static final Color GOLD = new Color(240, 195, 75);
    private static final Color DARK_GOLD = new Color(184, 138, 44);
    private static final Color CARD_BG = new Color(22, 18, 28, 215);
    private static final Color NAV_IDLE = new Color(28, 24, 38, 225);
    private static final Color NAV_ACTIVE_TOP = new Color(120, 32, 38);
    private static final Color NAV_ACTIVE_BOT = new Color(75, 18, 24);
    private static final Color TEXT_LIGHT = new Color(248, 242, 228);
    private static final Color TEXT_MUTED = new Color(205, 192, 165);

    private Student loggedInStudent;
    private UserDAO userDAO;

    private JPanel contentPane, panelTitle, card1, card2, card3, card4, profilePanel;
    private JButton btnDashboard, btnCourses, btnGrades, btnAttendance, btnTranscript, btnLogout, btnUploadPhoto;
    private JLabel welcomeTitle, sectionTitle, lblTotalCoursesVal, lblGwaVal, lblAttendanceRateVal, lblStandingVal, lblProfileId;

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
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                if (bgImage != null) {
                    g2.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
                }
                GradientPaint overlay = new GradientPaint(
                        0, 0, new Color(12, 14, 28, 200),
                        0, getHeight(), new Color(36, 20, 14, 215)
                );
                g2.setPaint(overlay);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        contentPane.setLayout(null);
        setContentPane(contentPane);

        profilePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int d = 96;
                int x = (getWidth() - d) / 2;
                int y = 2;

                g2.setColor(new Color(245, 240, 230));
                g2.fillOval(x, y, d, d);

                if (profileImage != null) {
                    g2.setClip(new Ellipse2D.Double(x + 2, y + 2, d - 4, d - 4));
                    g2.drawImage(profileImage, x + 2, y + 2, d - 4, d - 4, null);
                    g2.setClip(null);
                } else {
                    g2.setColor(Color.BLACK);
                    g2.fillOval(x + 30, y + 18, 36, 36);
                    g2.fillArc(x + 14, y + 58, 68, 56, 0, 180);
                }

                g2.setColor(GOLD);
                g2.setStroke(new BasicStroke(2.5f));
                g2.drawOval(x, y, d, d);
                g2.dispose();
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
        styleSmallButton(btnUploadPhoto);
        btnUploadPhoto.addActionListener(this);
        add(btnUploadPhoto);

        btnDashboard = createNavButton("Dashboard", 174);
        btnCourses = createNavButton("My Courses", 224);
        btnGrades = createNavButton("My Grades", 274);
        btnAttendance = createNavButton("My Attendance", 324);
        btnTranscript = createNavButton("My Transcript", 374);

        add(btnDashboard);
        add(btnCourses);
        add(btnGrades);
        add(btnAttendance);
        add(btnTranscript);

        btnLogout = new JButton("Logout") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(150, 35, 35), 0, getHeight(), new Color(95, 20, 20));
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnLogout.setBounds(20, 595, 150, 44);
        btnLogout.setFont(new Font("Georgia", Font.BOLD, 13));
        btnLogout.setForeground(TEXT_LIGHT);
        btnLogout.setContentAreaFilled(false);
        btnLogout.setFocusPainted(false);
        btnLogout.setBorder(new LineBorder(new Color(220, 110, 110), 1));
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogout.addActionListener(this);
        add(btnLogout);

        panelTitle = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                GradientPaint gp = new GradientPaint(0, 0, new Color(110, 28, 34, 235), getWidth(), 0, new Color(48, 28, 18, 225));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        panelTitle.setBounds(190, 22, 770, 44);
        panelTitle.setLayout(null);
        panelTitle.setOpaque(false);
        panelTitle.setBorder(new LineBorder(DARK_GOLD, 1));

        welcomeTitle = new JLabel("Welcome back, " + loggedInStudent.getName() + " (" + loggedInStudent.getID() + ")");
        welcomeTitle.setFont(new Font("Georgia", Font.BOLD, 16));
        welcomeTitle.setForeground(GOLD);
        welcomeTitle.setBounds(18, 9, 730, 26);
        panelTitle.add(welcomeTitle);
        add(panelTitle);

        card1 = createCard("Enrolled Subjects", 190, 80, 185, 82);
        lblTotalCoursesVal = new JLabel("0 Subjects");
        lblTotalCoursesVal.setFont(new Font("Georgia", Font.BOLD, 19));
        lblTotalCoursesVal.setForeground(TEXT_LIGHT);
        lblTotalCoursesVal.setBounds(15, 38, 155, 28);
        card1.add(lblTotalCoursesVal);
        add(card1);

        card2 = createCard("Current GWA", 385, 80, 185, 82);
        lblGwaVal = new JLabel("0.00");
        lblGwaVal.setFont(new Font("Georgia", Font.BOLD, 20));
        lblGwaVal.setForeground(GOLD);
        lblGwaVal.setBounds(15, 38, 155, 28);
        card2.add(lblGwaVal);
        add(card2);

        card3 = createCard("Attendance Rate", 580, 80, 185, 82);
        lblAttendanceRateVal = new JLabel("100%");
        lblAttendanceRateVal.setFont(new Font("Georgia", Font.BOLD, 20));
        lblAttendanceRateVal.setForeground(TEXT_LIGHT);
        lblAttendanceRateVal.setBounds(15, 38, 155, 28);
        card3.add(lblAttendanceRateVal);
        add(card3);

        card4 = createCard("Academic Standing", 775, 80, 185, 82);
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
        styleDashboardTable();
        add(scrollPane);

        setActiveNavButton(btnDashboard);
        loadDashboardData();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnUploadPhoto) {
            chooseProfilePicture();
            return;
        }

        if (e.getSource() == btnLogout) {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to log out?", "Logout Confirmation", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                new LoginGUI().setVisible(true);
                this.dispose();
            }
            return;
        }

        if (e.getSource() == btnDashboard) {
            setActiveNavButton(btnDashboard);
            sectionTitle.setText("My Enrolled Courses & Academic Performance");
            tableModel.setColumnIdentifiers(new String[]{"Course Name", "Grade / Score", "Remarks", "Units"});
            loadDashboardData();
        } else if (e.getSource() == btnCourses) {
            setActiveNavButton(btnCourses);
            sectionTitle.setText("All Enrolled Courses");
            tableModel.setColumnIdentifiers(new String[]{"No.", "Course Name", "Status", "Units"});
            tableModel.setRowCount(0);
            ArrayList<String> enrolledCourses = userDAO.getStudentCourses(loggedInStudent.getID());
            int num = 1;
            for (String c : enrolledCourses) {
                tableModel.addRow(new Object[]{num++, c, "Enrolled / Active", "3 Units"});
            }
        } else if (e.getSource() == btnGrades) {
            setActiveNavButton(btnGrades);
            sectionTitle.setText("My Official Course Grades");
            tableModel.setColumnIdentifiers(new String[]{"Course Name", "Score / Rating", "Evaluation"});
            tableModel.setRowCount(0);
            ArrayList<Grades> gradesList = userDAO.getStudentGrades(loggedInStudent.getID());
            for (Grades g : gradesList) {
                String eval = (g.getScore() >= 75.0 || (g.getScore() <= 3.0 && g.getScore() >= 1.0)) ? "Passed" : "Failed";
                tableModel.addRow(new Object[]{g.getCourseId(), String.format("%.2f", g.getScore()), eval});
            }
        } else if (e.getSource() == btnAttendance) {
            setActiveNavButton(btnAttendance);
            sectionTitle.setText("My Attendance History");
            tableModel.setColumnIdentifiers(new String[]{"Date (YYYY-MM-DD)", "Subject", "Status"});
            tableModel.setRowCount(0);
            ArrayList<AttendanceRecord> attList = userDAO.getStudentAttendance(loggedInStudent.getID());
            for (AttendanceRecord a : attList) {
                tableModel.addRow(new Object[]{a.getDate(), a.getCourseName(), a.getStatus()});
            }
        } else if (e.getSource() == btnTranscript) {
            setActiveNavButton(btnTranscript);
            sectionTitle.setText("My Academic Transcript");
            tableModel.setColumnIdentifiers(new String[]{"No.", "Course Name", "Grade", "Remarks"});
            tableModel.setRowCount(0);
            ArrayList<Grades> gradesList = userDAO.getStudentGrades(loggedInStudent.getID());
            int no = 1;
            for (Grades g : gradesList) {
                String remarks = (g.getScore() >= 75.0 || (g.getScore() <= 3.0 && g.getScore() >= 1.0)) ? "Passed" : "Failed";
                tableModel.addRow(new Object[]{no++, g.getCourseId(), String.format("%.2f", g.getScore()), remarks});
            }
            JOptionPane.showMessageDialog(this,
                    "Total Earned Units: " + (gradesList.size() * 3) + "\nOverall GWA: " + lblGwaVal.getText(),
                    "Transcript Summary",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private JButton createNavButton(String text, int y) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                boolean active = Boolean.TRUE.equals(getClientProperty("active"));
                GradientPaint gp = active
                        ? new GradientPaint(0, 0, NAV_ACTIVE_TOP, 0, getHeight(), NAV_ACTIVE_BOT)
                        : new GradientPaint(0, 0, NAV_IDLE, 0, getHeight(), new Color(18, 16, 26, 230));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setBounds(20, y, 150, 42);
        btn.setFont(new Font("Georgia", Font.BOLD, 13));
        btn.setForeground(TEXT_LIGHT);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setBorder(new LineBorder(DARK_GOLD, 1));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(this);
        return btn;
    }

    private void setActiveNavButton(JButton activeBtn) {
        JButton[] navButtons = {btnDashboard, btnCourses, btnGrades, btnAttendance, btnTranscript};
        for (JButton b : navButtons) {
            boolean isActive = (b == activeBtn);
            b.putClientProperty("active", isActive);
            b.setBorder(new LineBorder(isActive ? GOLD : DARK_GOLD, isActive ? 2 : 1));
            b.setForeground(isActive ? GOLD : TEXT_LIGHT);
            b.repaint();
        }
    }

    private void styleSmallButton(JButton btn) {
        btn.setFont(new Font("Georgia", Font.BOLD, 11));
        btn.setBackground(new Color(45, 32, 24));
        btn.setForeground(GOLD);
        btn.setFocusPainted(false);
        btn.setBorder(new LineBorder(DARK_GOLD, 1));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private JPanel createCard(String title, int x, int y, int w, int h) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                GradientPaint gp = new GradientPaint(0, 0, CARD_BG, 0, getHeight(), new Color(34, 24, 22, 225));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(GOLD);
                g2.fillRect(0, 0, getWidth(), 3);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBounds(x, y, w, h);
        card.setLayout(null);
        card.setBorder(new LineBorder(DARK_GOLD, 1));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Georgia", Font.PLAIN, 12));
        lblTitle.setForeground(TEXT_MUTED);
        lblTitle.setBounds(15, 12, 160, 18);
        card.add(lblTitle);
        return card;
    }

    private void styleDashboardTable() {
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

    public void loadDashboardData() {
        ArrayList<String> enrolledCourses = userDAO.getStudentCourses(loggedInStudent.getID());
        lblTotalCoursesVal.setText(enrolledCourses.size() + " Subjects");

        ArrayList<Grades> gradesList = userDAO.getStudentGrades(loggedInStudent.getID());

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

        ArrayList<AttendanceRecord> attendanceList = userDAO.getStudentAttendance(loggedInStudent.getID());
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
        for (String cName : enrolledCourses) {
            String scoreStr = "In Progress";
            String remarks = "Ongoing";

            for (Grades g : gradesList) {
                if (g.getCourseId().equalsIgnoreCase(cName)) {
                    scoreStr = String.format("%.2f", g.getScore());
                    remarks = (g.getScore() >= 75.0 || (g.getScore() <= 3.0 && g.getScore() >= 1.0)) ? "Passed" : "Failed";
                    break;
                }
            }
            tableModel.addRow(new Object[]{cName, scoreStr, remarks, "3 Units"});
        }
    }
}