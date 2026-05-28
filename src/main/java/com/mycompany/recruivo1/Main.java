package com.mycompany.recruivo1;

import com.mycompany.recruivo1.gui.MainFrame;
import javax.swing.SwingUtilities;

/**
 * Entry point for the Recruivo application.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame();
            mainFrame.setVisible(true);
        });
    }
}
