package modell;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class SzavakKezelo {
    private Szavak szavak;
    private Random random;

    public SzavakKezelo() {
       random = new Random();
       szavak = new Szavak(beolvas());
    }

    // 1. feladat
    private String beolvas() {
        try {
            return Files.readString(Path.of("adatok.txt"), StandardCharsets.UTF_8).trim();
        }
        catch (IOException e) {
            System.out.println("Hibás fájlbeolvasás!");
            return "";
        }
    }

    public String getEredetiSzoveg() {
        return szavak.getEredetiSzoveg();
    }

    public String[] szoTomb() {
        if (getEredetiSzoveg().isEmpty()) {
            return new String[0];
        }
        return getEredetiSzoveg().split("\\s+");
    }

    public String[] sorokTomb() {
        if (getEredetiSzoveg().isEmpty()) {
            return new String[0];
        }
        return getEredetiSzoveg().split("\\R");
    }

    // 2. feladat
    public int sorokSzama() {
        return sorokTomb().length;
    }

    // 3. feladat
    public String legrovidebbSzo() {
        String[] tomb = szoTomb();
        if (tomb.length == 0) {
            return "";
        }

        String min = tomb[0];
        for (int i = 0; i < tomb.length; i++) {
            if (tomb[i].length() < min.length()) {
                min = tomb[i];
            }
        }
        return min;
    }

    // 4. feladat
    public int betuDb(String szoveg, char betu) {
        int db = 0;
        for (int i = 0; i < szoveg.length(); i++) {
            if (szoveg.charAt(i) == betu) {
                db++;
            }
        }
        return db;
    }

    // 5. feladat
    public String atalakito(String szo) {
        if (szo == null || szo.length() <= 2) {
            return szo;
        }

        char elso = szo.charAt(0);
        char utolso = szo.charAt(szo.length() - 1);

        // köztes karakterek listába
        List<Character> kozepe = new ArrayList<>();
        for (int i = 1; i < szo.length() - 1; i++) {
            kozepe.add(szo.charAt(i));
        }

        // ABC sorrend
        Collections.sort(kozepe);

        // összerakás (nincs for-each!)
        StringBuilder sb = new StringBuilder();
        sb.append(elso);

        for (int i = 0; i < kozepe.size(); i++) {
            sb.append(kozepe.get(i));
        }

        sb.append(utolso);

        return sb.toString();
    }

    // 6. feladat
    public String kulonbozoKarakterek() {
        String szoveg = getEredetiSzoveg();
        String kulonbozok = "";

        for (int i = 0; i < szoveg.length(); i++) {
            char c = szoveg.charAt(i);

            // ha még nincs benne, hozzáadjuk
            if (kulonbozok.indexOf(c) == -1) {
                if (!kulonbozok.isEmpty()) {
                    kulonbozok += ", ";
                }
                kulonbozok += c;
            }
        }

        return kulonbozok;
    }

    // 7. feladat:
    public String karakterekSzama(String szoveg) {
        String kulonbozok = "";
        int[] db = new int[65536]; // minden karakterre

        // karakterek számolása
        for (int i = 0; i < szoveg.length(); i++) {
            char c = szoveg.charAt(i);
            db[c]++;
            if (kulonbozok.indexOf(c) == -1) {
                kulonbozok += c;
            }
        }

        // eredmény összeállítása
        String eredmeny = "";
        for (int i = 0; i < kulonbozok.length(); i++) {
            char c = kulonbozok.charAt(i);
            eredmeny += c + ":" + db[c];
            if (i < kulonbozok.length() - 1) {
                eredmeny += ", ";
            }
        }

        return eredmeny;
    }
}
