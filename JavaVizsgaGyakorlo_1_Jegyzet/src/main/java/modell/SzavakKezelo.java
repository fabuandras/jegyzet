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

    // 2. feladat
    public int szavakSzama() {
        return szoTomb().length;
    }

    // 3. feladat
    public String leghosszabbSzo() {
        String[] tomb = szoTomb();
        if (tomb.length == 0) {
            return "";
        }

        String max = tomb[0];
        for (int i = 0; i < tomb.length; i++) {
            if (tomb[i].length() > max.length()) {
                max = tomb[i];
            }
        }
        return max;
    }

    // 4. feladat
    public int betuDb(String szo, char betu) {
        int db = 0;
        for (int i = 0; i < szo.length(); i++) {
            if (szo.charAt(i) == betu) {
                db++;
            }
        }
        return db;
    }

    // 5. feladat
    public String kevertSzo(String szo) {
        if (szo == null || szo.length() <= 2) {
            return szo;
        }

        char elso = szo.charAt(0);
        char utolso = szo.charAt(szo.length() - 1);

        List<Character> kozepe = new ArrayList<>();

        for (int i = 1; i < szo.length() - 1; i++) {
            kozepe.add(szo.charAt(i));
        }
        Collections.shuffle(kozepe, random);

        StringBuilder sb = new StringBuilder();
        sb.append(elso);
        for (int i = 0; i < kozepe.size(); i++) {
            sb.append(kozepe.get(i));
        }
        sb.append(utolso);
        return sb.toString();
    }

    public String kevertTeljesSzoveg() {
        String[] tomb = szoTomb();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < tomb.length; i++) {
            sb.append(kevertSzo(tomb[i]));
            if (i < tomb.length - 1) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }

    // 6. feladat
//    public String kulonbozoBetuk() {
//        String szoveg = getEredetiSzoveg();
//        StringBuilder sb = new StringBuilder();
//
//        for (int i = 0; i < szoveg.length(); i++) {
//            char c = szoveg.charAt(i);
//
//            // Csak a tényleges betűket vizsgáljuk (szóközöket, írásjeleket és újsorokat kihagyjuk)
//            if (Character.isLetter(c)) {
//                // Ha a StringBuilder-ben még nem szerepel ez a karakter
//                if (sb.indexOf(String.valueOf(c)) == -1) {
//                    if (sb.length() > 0) {
//                        sb.append(", ");
//                    }
//                    sb.append(c);
//                }
//            }
//        }
//        return sb.toString();
//    }

    // 6. feladat: Különböző betűk visszaadása StringBuilder nélkül
    public String kulonbozoBetuk() {
        String szoveg = getEredetiSzoveg();
        String kulonbozok = "";

        for (int i = 0; i < szoveg.length(); i++) {
            char c = szoveg.charAt(i);

            // Csak a tényleges betűket vizsgáljuk
            if (Character.isLetter(c)) {
                // Ha a karakter még nem szerepel a stringben
                if (kulonbozok.indexOf(c) == -1) {
                    if (!kulonbozok.isEmpty()) {
                        kulonbozok += ", ";
                    }
                    kulonbozok += c;
                }
            }
        }
        return kulonbozok;
    }

    // 7. feladat
//    public String karakterekSzama(String szoveg) {
//        StringBuilder kulonbozok = new StringBuilder();
//        // Indexeléshez egy int tömb az összes lehetséges karakternek
//        int[] db = new int[65536];
//
//        // Betűk megszámlálása és egyedi listába gyűjtése
//        for (int i = 0; i < szoveg.length(); i++) {
//            char c = szoveg.charAt(i);
//
//            if (Character.isLetter(c)) {
//                db[c]++;
//                if (kulonbozok.indexOf(String.valueOf(c)) == -1) {
//                    kulonbozok.append(c);
//                }
//            }
//        }
//
//        // String kimenet felépítése (pl. A:2, z:1, a:4, B:2)
//        StringBuilder eredmeny = new StringBuilder();
//        for (int i = 0; i < kulonbozok.length(); i++) {
//            char c = kulonbozok.charAt(i);
//            eredmeny.append(c).append(":").append(db[c]);
//            if (i < kulonbozok.length() - 1) {
//                eredmeny.append(", ");
//            }
//        }
//
//        return eredmeny.toString();
//    }

    // 7. feladat: Karakterstatisztika StringBuilder használata nélkül
    public String karakterekSzama(String szoveg) {
        String kulonbozok = "";
        // Indexeléshez egy int tömb az összes lehetséges karakternek
        int[] db = new int[65536];

        // Betűk megszámlálása és egyedi listába gyűjtése (sima Stringgel)
        for (int i = 0; i < szoveg.length(); i++) {
            char c = szoveg.charAt(i);

            // Csak a betűket számoljuk
            if (Character.isLetter(c)) {
                db[c]++;
                if (kulonbozok.indexOf(c) == -1) {
                    kulonbozok += c;
                }
            }
        }

        // Eredmény string felépítése (pl. A:2, z:1, a:4, B:2)
        String eredmeny = "";
        for (int i = 0; i < kulonbozok.length(); i++) {
            char c = kulonbozok.charAt(i);
            eredmeny += c + ":" + db[c];

            // Ha nem az utolsó elemnél járunk, teszünk utána vesszőt és szóközt
            if (i < kulonbozok.length() - 1) {
                eredmeny += ", ";
            }
        }

        return eredmeny;
    }
}
