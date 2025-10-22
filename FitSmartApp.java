package com.fitsmart.main;

import javax.swing.*;
import java.awt.*;
import com.fitsmart.ui.LoginPanel;
import com.fitsmart.ui.SignupPanel;
import com.fitsmart.ui.HomePanel;

public class FitSmartApp extends JFrame {
    public CardLayout cardLayout;
    public JPanel mainPanel;

    public FitSmartApp() {
        setTitle("FitSmart Gym App 🏋️‍♂️");
        setSize(480, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Card layout to switch between screens
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Panels
        LoginPanel loginPanel = new LoginPanel(this);
        SignupPanel signupPanel = new SignupPanel(this);
        HomePanel homePanel = new HomePanel();

        // Add panels to main
        mainPanel.add(loginPanel, "Login");
        mainPanel.add(signupPanel, "Signup");
        mainPanel.add(homePanel, "Home");

        add(mainPanel);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FitSmartApp());
    }
}
