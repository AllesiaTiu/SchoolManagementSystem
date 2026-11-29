package com.mycompany.schoolmanagementproject.gui;

import com.mycompany.schoolmanagementproject.databaseAccess.AdminDAO;
import com.mycompany.schoolmanagementproject.databaseAccess.UserDAO;
import com.mycompany.schoolmanagementproject.model.Student;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class LoginGUI extends JFrame implements ActionListener {

    private JLabel titleLbl, subtitleLbl, roleLbl, userLbl, passLbl;
    private JComboBox<String> roleCombo;
    private JTextField userTxt;
    private JPasswordField passTxt;
    private JCheckBox showPassBox;
    private JButton loginBtn, clearBtn;
    private GradientPanel headerPanel;
    private JPanel mainPanel;

    private AdminDAO adminDAO;
    private UserDAO userDAO;

    public LoginGUI() {
        setTitle("School Management System - Portal Login");
        setSize(460, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);
        getContentPane().setBackground(new Color(243, 248, 254)); // Soft sky tint
        
        adminDAO = new AdminDAO();
        userDAO = new UserDAO();

        // --- BLUE SKY GRADIENT HEADER ---
        headerPanel = new GradientPanel(
            new Color(45, 110, 195),  // Rich Sky Blue
            new Color(145, 200, 248), // Light Sky
            false                     // Top-to-bottom gradient
        );
        headerPanel.setBounds(0, 0, 460, 75);

        titleLbl = new JLabel("School Portal Authentication");
        titleLbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLbl.setForeground(Color.WHITE);
        titleLbl.setHorizontalAlignment(SwingConstants.CENTER);
        titleLbl.setBounds(0, 15, 460, 25);
        headerPanel.add(titleLbl);

        subtitleLbl = new JLabel("Academic Gateway & Student Access");
        subtitleLbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitleLbl.setForeground(new Color(230, 242, 255));
        subtitleLbl.setHorizontalAlignment(SwingConstants.CENTER);
        subtitleLbl.setBounds(0, 40, 460, 20);
        headerPanel.add(subtitleLbl);
        add(headerPanel);

        // --- CRISP CARD PANEL ---
        mainPanel = new JPanel();
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBounds(40, 95, 365, 320);
        mainPanel.setBorder(BorderFactory.createLineBorder(new Color(215, 230, 245), 1));
        mainPanel.setLayout(null);

        roleLbl = new JLabel("Login As:");
        roleLbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        roleLbl.setForeground(new Color(36, 56, 88));
        roleLbl.setBounds(30, 20, 80, 25);
        mainPanel.add(roleLbl);

        roleCombo = new JComboBox<>(new String[]{"Admin", "User (Student)"});
        roleCombo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        roleCombo.setBounds(120, 20, 205, 26);
        roleCombo.addActionListener(this);
        mainPanel.add(roleCombo);

        userLbl = new JLabel("Username:");
        userLbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        userLbl.setForeground(new Color(36, 56, 88));
        userLbl.setBounds(30, 70, 80, 25);
        mainPanel.add(userLbl);

        userTxt = new JTextField();
        userTxt.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        userTxt.setBounds(120, 70, 205, 26);
        mainPanel.add(userTxt);

        passLbl = new JLabel("Password:");
        passLbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        passLbl.setForeground(new Color(36, 56, 88));
        passLbl.setBounds(30, 120, 80, 25);
        mainPanel.add(passLbl);

        passTxt = new JPasswordField();
        passTxt.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        passTxt.setBounds(120, 120, 205, 26);
        mainPanel.add(passTxt);

        showPassBox = new JCheckBox("Show Password");
        showPassBox.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        showPassBox.setBackground(Color.WHITE);
        showPassBox.setForeground(new Color(100, 116, 139));
        showPassBox.setFocusPainted(false);
        showPassBox.setBounds(120, 150, 150, 20);
        showPassBox.addActionListener(e -> {
            if (showPassBox.isSelected()) passTxt.setEchoChar((char) 0);
            else passTxt.setEchoChar('•');
        });
        mainPanel.add(showPassBox);

        // JAAC Deep Collegiate Navy Button
        loginBtn = new JButton("Sign In");
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        loginBtn.setBackground(new Color(36, 56, 88)); 
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setBounds(45, 220, 125, 36);
        loginBtn.addActionListener(this);
        mainPanel.add(loginBtn);

        clearBtn = new JButton("Clear");
        clearBtn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        clearBtn.setBackground(new Color(241, 245, 249));
        clearBtn.setForeground(new Color(51, 65, 85));
        clearBtn.setFocusPainted(false);
        clearBtn.setBounds(195, 220, 125, 36);
        clearBtn.addActionListener(this);
        mainPanel.add(clearBtn);

        add(mainPanel);

        this.getRootPane().setDefaultButton(loginBtn);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == roleCombo) {
            String role = roleCombo.getSelectedItem().toString();
            if (role.equals("User (Student)")) {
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
            String role = roleCombo.getSelectedItem().toString();
            String username = userTxt.getText().trim();
            String password = new String(passTxt.getPassword()).trim();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both credentials.", "Input Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (role.equals("Admin")) {
                if (adminDAO.validateAdmin(username, password)) {
                    JOptionPane.showMessageDialog(this, "Login Successful! Welcome, Admin.");
                    new StudentBranch().setVisible(true);
                    this.dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Admin Credentials.", "Login Failed", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                Student s = userDAO.authenticateStudent(username, password);
                if (s != null) {
                    JOptionPane.showMessageDialog(this, "Login Successful! Welcome, " + s.getName() + ".");
                    new UserDashboardGUI(s).setVisible(true);
                    this.dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Student ID or Password.\n(Default password is '12345')", "Login Failed", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
}