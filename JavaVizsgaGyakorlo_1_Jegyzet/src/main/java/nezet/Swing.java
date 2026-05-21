package nezet;

import modell.SzavakKezelo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Swing extends JFrame {
    private SzavakKezelo modell;

    private JTextArea txtArea;
    private JButton btnEredeti;
    private JButton btnHosszuSzo;
    private JButton btnGenerator;
    private JSpinner spinner;

    public Swing() {
        modell = new SzavakKezelo();

        setTitle("Betű keverő");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        init();
        elhelyez();
        esemenyek();
    }

    private void init() {
        txtArea = new JTextArea();
        txtArea.setEditable(false);
        txtArea.setLineWrap(true);
        txtArea.setWrapStyleWord(true);

        btnEredeti = new JButton("eredeti");
        btnHosszuSzo = new JButton("hosszú szó");
        btnGenerator = new JButton("generátor");

        SpinnerNumberModel model = new SpinnerNumberModel(2, 2, 100, 1);
        spinner = new JSpinner(model);
    }

    private void elhelyez() {
        setLayout(new BorderLayout(10, 10));

        JPanel balPanel = new JPanel();
        balPanel.setLayout(new BoxLayout(balPanel, BoxLayout.Y_AXIS));

        btnEredeti.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnHosszuSzo.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnGenerator.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lbl = new JLabel("sorok száma:");
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);

        spinner.setMaximumSize(new Dimension(100, 30));

        balPanel.add(Box.createVerticalStrut(10));
        balPanel.add(btnEredeti);

        balPanel.add(Box.createVerticalStrut(10));
        balPanel.add(btnHosszuSzo);

        balPanel.add(Box.createVerticalStrut(10));
        balPanel.add(btnGenerator);

        balPanel.add(Box.createVerticalStrut(10));
        balPanel.add(lbl);

        balPanel.add(Box.createVerticalStrut(5));
        balPanel.add(spinner);

        balPanel.add(Box.createVerticalGlue());

        JScrollPane scroll = new JScrollPane(txtArea);

        add(balPanel, BorderLayout.WEST);
        add(scroll, BorderLayout.CENTER);
    }

    private void esemenyek() {
        btnEredeti.addActionListener(e ->
                txtArea.setText(modell.getEredetiSzoveg()));

        btnHosszuSzo.addActionListener(e ->
                txtArea.setText(modell.leghosszabbSzo()));

        btnGenerator.addActionListener(e -> {
            int sorokSzama = (Integer) spinner.getValue();
            StringBuilder sb = new StringBuilder();

            sb.append(modell.getEredetiSzoveg());
            for (int i = 2; i <= sorokSzama; i++) {
                sb.append("\n").append(modell.kevertTeljesSzoveg());
            }

            txtArea.setText(sb.toString());
        });

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int valasz = JOptionPane.showConfirmDialog(
                        Swing.this,
                        "Biztos ki akarsz lépni?",
                        "Kilépés", JOptionPane.YES_NO_OPTION);
                if (valasz == JOptionPane.YES_OPTION) {
                    dispose();
                }
            }
        });
    }
}