package edu.iudigital.ea4;

import edu.iudigital.ea4.ui.VentanaCafeteria;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("Se usara la apariencia por defecto de Swing.");
        }
        SwingUtilities.invokeLater(() -> new VentanaCafeteria().setVisible(true));
    }
}