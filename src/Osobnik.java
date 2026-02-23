import java.util.*;

public class Osobnik {
    int unikat;
    Random rand = new Random();
    StanOsobnika stan;
    Vector2D polozenie;
    double czasZarazenia;
    double czasLeczenia; //czas w sekundach nie krokach
    Map<Osobnik, Double> bliskiKontakt = new HashMap<Osobnik, Double>();
    void krok(double dt) {
        stan.update(this, dt);
    }

    public Osobnik(double x, double y, int unikat) {
        this.unikat = unikat;
        this.polozenie = new Vector2D(x, y);
        this.stan = new Zdrowy();
        this.czasLeczenia = rand.nextDouble(10,20);
    }

    public Osobnik deepCopy() {
        Osobnik o = new Osobnik(this.polozenie.getX(), this.polozenie.getY(), this.unikat);
        o.stan = this.stan;
        o.czasZarazenia = this.czasZarazenia;
        o.czasLeczenia = this.czasLeczenia;
        o.bliskiKontakt = new HashMap<>(this.bliskiKontakt);
        return o;
    }

}
