public class Bezobjawowy implements StanOsobnika{
    public void update(Osobnik o, double dt) {
        o.czasZarazenia += dt;
        if (o.czasZarazenia >= o.czasLeczenia) {
            //System.out.println("Jestem już odporny B-)  " + o.unikat);
            o.stan = new Odporny();
        }
    }
    public boolean odporny() { return false; }
    public int szansaZakazenia() { return 50;}
    public boolean zakazony() { return true; }
}
