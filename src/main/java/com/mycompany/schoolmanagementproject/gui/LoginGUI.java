package com.mycompany.schoolmanagementproject.gui;

import com.mycompany.schoolmanagementproject.designsupport.HogwartsTheme;
import com.mycompany.schoolmanagementproject.designsupport.BackgroundPanel;
import com.mycompany.schoolmanagementproject.databaseAccess.AdminDAO;
import com.mycompany.schoolmanagementproject.databaseAccess.UserDAO;
import com.mycompany.schoolmanagementproject.model.Student;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class LoginGUI extends JFrame implements ActionListener {

    private JLabel titleLbl, roleLbl, userLbl, passLbl, crestLbl;
    private JComboBox<String> roleCombo;
    private JTextField userTxt;
    private JPasswordField passTxt;
    private JButton loginBtn, clearBtn;
    private JPanel headerPanel, mainPanel;

    private AdminDAO adminDAO;
    private UserDAO userDAO;

    public LoginGUI() {
        setTitle("Hogwarts School Management System - Portal Login");
        setSize(480, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);
        setResizable(false);

        // 1. Set Hogwarts Castle Background
        setContentPane(new BackgroundPanel("/images/hogwarts_bg.jpg"));

        adminDAO = new AdminDAO();
        userDAO = new UserDAO();

        // 2. Gradient Header Banner (Crimson -> Royal Plum)
        headerPanel = HogwartsTheme.createBannerPanel();
        headerPanel.setBounds(0, 0, 480, 55);

        titleLbl = new JLabel("Hogwarts Portal Login", SwingConstants.CENTER);
        titleLbl.setBounds(0, 12, 480, 30);
        HogwartsTheme.styleBannerTitle(titleLbl);
        titleLbl.setFont(new Font("Georgia", Font.BOLD, 20));
        headerPanel.add(titleLbl);
        add(headerPanel);

        // 3. Hogwarts Crest Emblem
        crestLbl = new JLabel(HogwartsTheme.loadScaledIcon("/images/hogwarts_crest.png", 95, 95));
        crestLbl.setBounds(185, 65, 95, 95);
        add(crestLbl);

        // 4. Gradient Main Form Card
        mainPanel = HogwartsTheme.createCardPanel();
        mainPanel.setBounds(55, 170, 360, 275);

        roleLbl = new JLabel("Login As:");
        roleLbl.setBounds(30, 25, 85, 25);
        mainPanel.add(roleLbl);

        roleCombo = new JComboBox<>(new String[]{"Admin", "User (Student)"});
        roleCombo.setBounds(120, 25, 200, 28);
        roleCombo.addActionListener(this);
        mainPanel.add(roleCombo);

        userLbl = new JLabel("Username:");
        userLbl.setBounds(30, 78, 85, 25);
        mainPanel.add(userLbl);

        userTxt = new JTextField();
        userTxt.setBounds(120, 78, 200, 28);
        mainPanel.add(userTxt);

        passLbl = new JLabel("Password:");
        passLbl.setBounds(30, 130, 85, 25);
        mainPanel.add(passLbl);

        passTxt = new JPasswordField();
        passTxt.setBounds(120, 130, 200, 28);
        mainPanel.add(passTxt);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(50, 195, 110, 38);
        loginBtn.addActionListener(this);
        HogwartsTheme.styleActionButton(loginBtn);
        mainPanel.add(loginBtn);

        clearBtn = new JButton("Clear");
        clearBtn.setBounds(195, 195, 110, 38);
        clearBtn.addActionListener(this);
        HogwartsTheme.styleSidebarButton(clearBtn, false);
        mainPanel.add(clearBtn);

        HogwartsTheme.applyComponentTheme(mainPanel);
        add(mainPanel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == roleCombo) {
            String selectedRole = roleCombo.getSelectedItem().toString();
            if (selectedRole.equals("User (Student)")) {
                userLbl.setText("Student ID:");
                userTxt.setToolTipText("Enter Student ID (e.g., 2026-XXXX-BN-0)");
            } else {
                userLbl.setText("Username:");
                userTxt.setToolTipText("Enter admin username");
            }
            userTxt.setText("");
            passTxt.setText("");
            return;
        }

        if (e.getSource() == clearBtn) {
            userTxt.setText("");
            passTxt.setText("");
            userTxt.requestFocus();
            return;
        }

        if (e.getSource() == loginBtn) {
            String selectedRole = roleCombo.getSelectedItem().toString();
            String username = userTxt.getText().trim();
            String password = new String(passTxt.getPassword()).trim();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both credentials.",
                        "Input Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (selectedRole.equals("Admin")) {
                if (adminDAO.validateAdmin(username, password)) {
                    JOptionPane.showMessageDialog(this, "Login Successful! Welcome, Headmaster/Admin.");
                    new StudentBranch().setVisible(true);
                    this.dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Admin Username or Password.",
                            "Login Failed", JOptionPane.ERROR_MESSAGE);
                }
            } else if (selectedRole.equals("User (Student)")) {
                Student authenticatedStudent = userDAO.authenticateStudent(username, password);
                if (authenticatedStudent != null) {
                    JOptionPane.showMessageDialog(this, "Login Successful! Welcome, " + authenticatedStudent.getName() + ".");
                    new UserDashboardGUI(authenticatedStudent).setVisible(true);
                    this.dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Student ID or Password.\n(Default: '12345')",
                            "Login Failed", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
}