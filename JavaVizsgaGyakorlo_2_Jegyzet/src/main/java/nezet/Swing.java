package nezet;

import modell.SzavakKezelo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Swing extends JFrame {
    private SzavakKezelo modell;
    private JTextArea textArea;
    private JSpinner spinner;
    private JButton btnEredeti;
    private JButton btnRovidSzo;
    private JButton btnAtalakito;

    public Swing() {
        // Modell példányosítása
        modell = new SzavakKezelo();

        // Ablak alapvető beállításai
        setTitle("Vizsgafelkészítő – Java Swing GUI");
        setSize(600, 400);
        setLocationRelativeTo(null); // Képernyő közepére helyezés

        // Kilépés kezelése: Ne záródjon be automatikusan, mi kezeljük!
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                probalKilepni();
            }
        });

        // Komponensek inicializálása
        initKomponensek();

        // Eseménykezelők hozzáadása
        initEsemnyek();
    }

    private void initKomponensek() {
        // Fő elrendezés: BorderLayout
        setLayout(new BorderLayout(10, 10));

        // JOBB OLDAL: JTextArea egy görgetősávban (JScrollPane)
        textArea = new JTextArea();
        textArea.setEditable(false); // Ne lehessen beleírni kézzel
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER); // A CENTER kitölti a jobb/középső részt

        // BAL OLDAL: Gombok és a Spinner egymás alatt
        JPanel balPanel = new JPanel();
        // 4 sor, 1 oszlop, 5-5 pixel térközökkel
        balPanel.setLayout(new GridLayout(4, 1, 5, 5));

        btnEredeti = new JButton("Eredeti");
        btnRovidSzo = new JButton("Rövid szó");
        btnAtalakito = new JButton("Átalakító");

        // JSpinner inicializálása a megadott kód alapján
        SpinnerNumberModel spinnerModel = new SpinnerNumberModel(2, 2, 100, 1);
        spinner = new JSpinner(spinnerModel);

        // Komponensek hozzáadása a bal oldali panelhez a megadott sorrendben
        balPanel.add(btnEredeti);
        balPanel.add(btnRovidSzo);
        balPanel.add(btnAtalakito);
        balPanel.add(spinner);

        // A bal oldali panelt egy külön konténerbe tesszük, hogy ne nyújtsa szét teljesen a BorderLayout
        JPanel nyugatKontener = new JPanel(new BorderLayout());
        nyugatKontener.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 0));
        nyugatKontener.add(balPanel, BorderLayout.NORTH);

        add(nyugatKontener, BorderLayout.WEST);
    }

    private void initEsemnyek() {
        // 🟩 Eredeti gomb működése
        btnEredeti.addActionListener(e -> {
            textArea.setText(""); // A JTextArea tartalmát előtte törölni kell
            textArea.setText(modell.getEredetiSzoveg()); // Megjeleníti az eredeti szöveget
        });

        // 🟦 Rövid szó gomb működése
        btnRovidSzo.addActionListener(e -> {
            textArea.setText(""); // Máshol nem jelenik meg más adat (törlés)
            textArea.setText(modell.legrovidebbSzo()); // Megjeleníti a legrövidebb szót
        });

        // 🟨 Átalakító gomb működése
        btnAtalakito.addActionListener(e -> {
            textArea.setText(""); // Törlés a biztonság kedvéért, hogy csak a generált tartalom legyen itt

            int darabszam = (int) spinner.getValue();
            String[] sorok = modell.sorokTomb();

            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < darabszam; i++) {
                // Ha a kért darabszám több, mint ahány sor van a fájlban, a meglévő sorokat ismételjük (szükség szerint)
                String aktualisSor = sorok[i % sorok.length];

                // Szétbontjuk szavakra a sort a szóközök mentén
                String[] szavak = aktualisSor.split("\\s+");

                // Az egyes szavakat az 5. feladat metódusával átalakítva fűzzük össze
                for (int j = 0; j < szavak.length; j++) {
                    sb.append(modell.atalakito(szavak[j]));
                    if (j < szavak.length - 1) {
                        sb.append(" "); // Szavak közötti szóköz visszaállítása
                    }
                }

                // Új sor karakter, kivéve az utolsó sor után (opcionális)
                if (i < darabszam - 1) {
                    sb.append("\n");
                }
            }

            textArea.setText(sb.toString());
        });
    }

    // Kilépés megerősítése
    private void probalKilepni() {
        int valasz = JOptionPane.showConfirmDialog(
                this,
                "Biztos ki szeretnél lépni?",
                "Megerősítés",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        // Csak yes válasz esetén záródjon be az alkalmazás, egyébként marad nyitva
        if (valasz == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}