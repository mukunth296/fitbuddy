package com.fitsmart.ui;

import javax.swing.*;
import java.awt.*;
import com.fitsmart.main.FitSmartApp;

public class HomePanel extends JPanel {
    public HomePanel(FitSmartApp app) {
        setLayout(new BorderLayout());
        setBackground(new Color(20, 20, 20));

        JLabel welcome = new JLabel("Welcome to FitSmart 🏋️‍♂️", SwingConstants.CENTER);
        welcome.setFont(new Font("Poppins", Font.BOLD, 24));
        welcome.setForeground(Color.WHITE);
        add(welcome, BorderLayout.CENTER);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setBackground(Color.RED);
        logoutBtn.setForeground(Color.WHITE);
        add(logoutBtn, BorderLayout.SOUTH);

        logoutBtn.addActionListener(e -> {
            app.cardLayout.show(app.mainPanel, "Login");
        });
    }
}
