package modell;

public class Szavak {
    private String eredetiSzoveg;

    public Szavak(String eredetiSzoveg) {
        this.eredetiSzoveg = eredetiSzoveg;
    }

    public String getEredetiSzoveg() {
        return eredetiSzoveg;
    }

    public void setEredetiSzoveg(String eredetiSzoveg) {
        this.eredetiSzoveg = eredetiSzoveg;
    }

    @Override
    public String toString() {
        return eredetiSzoveg;
    }
}
