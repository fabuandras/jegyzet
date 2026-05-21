package nezet;

import modell.SzavakKezelo;

import java.util.Random;

public class Konzol {
    private SzavakKezelo modell;

    public Konzol() {
        modell = new SzavakKezelo();

        //1.
        System.out.println("1. feladat: fájl sikeresen beolvasva!");
        //2.
        System.out.println("2. feladat: sorok száma: " + modell.sorokSzama());
        //3.
        System.out.println("3. feladat: legrövidebb szó: " + modell.legrovidebbSzo());
        //4.
        String szoveg = modell.getEredetiSzoveg();
        char betu = 'a';
        System.out.println("4. feladat: '" + betu + "' karakter előfordulása: " + modell.betuDb(szoveg, betu));
        //5.
        String[] tomb = modell.szoTomb();
        Random random = new Random();
        String randomSzo = tomb[random.nextInt(tomb.length)];
        System.out.println("5. feladat: átalakított szó: " + modell.atalakito(randomSzo));
        //6.
        System.out.println("6. feladat: különböző karakterek: " + modell.kulonbozoKarakterek());
        //7.
        System.out.println("7. feladat: karakterek száma: " + modell.karakterekSzama(modell.getEredetiSzoveg()));
    }
}
