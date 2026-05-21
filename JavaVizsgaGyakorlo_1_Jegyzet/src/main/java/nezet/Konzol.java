package nezet;

import modell.SzavakKezelo;

public class Konzol {
    private SzavakKezelo modell;

    public Konzol() {
        modell = new SzavakKezelo();

        // 1. feladat
        System.out.println("1. feladat: a fájl beolvasva!");
        // 2. feladat
        System.out.println("2. feladat: szavak száma: " + modell.szavakSzama());
        // 3. feladat
        System.out.println("3. feladat: leghosszabb szó: " + modell.leghosszabbSzo());
        // 4. feladat
        String hossz = modell.leghosszabbSzo();
        if (!hossz.isEmpty()) {
            char betu = hossz.charAt(0);
            System.out.println("4. feladat: a(z) '" + betu + "' betű előfordulása a(z) \"" + hossz + "\" szóban: " + modell.betuDb(hossz, betu));
        } else {
            System.out.println("4. feladat: nincs adat!");
        }
        // 5. feladat
        System.out.println("5. feladat: kevert szöveg: " + modell.kevertTeljesSzoveg());
        // 6. feladat
        System.out.println("6. feladat: különböző betűk: " + modell.kulonbozoBetuk());
        // 7. feladat
        System.out.println("7. feladat: betűk száma: " + modell.karakterekSzama(modell.getEredetiSzoveg()));
    }
}
