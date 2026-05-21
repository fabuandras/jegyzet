package app;

import nezet.Konzol;
import nezet.Swing;

import javax.swing.*;

public class Program {
    public static void main(String[] args) {
        new Konzol();
        SwingUtilities.invokeLater(() -> new Swing().setVisible(true));
    }
}
