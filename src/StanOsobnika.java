public interface StanOsobnika {
    public void update(Osobnik o, double dt);
    boolean zakazony();
    boolean odporny();
    int szansaZakazenia();

}
