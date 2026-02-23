import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Symulacja {
    private List<Osobnik> Populacja = new ArrayList<>();
    double n;
    double m;
    Random r = new Random();

    public Symulacja(double n, double m, int number, boolean odpornosc) {
        this.n = n;
        this.m = m;

        for (int i = 0; i < number; i++) {
            double x = r.nextDouble(0,n);
            double y = r.nextDouble(0,m);
            int unikat = r.nextInt(0,45000);
            Osobnik o = new Osobnik(x, y, unikat);
            if (odpornosc) {
                if(r.nextInt(7)==0){ //1/7 populacji odporna
                    o.stan = new Odporny();
                }
            }
            Populacja.add(o);
        }
    }

    void losuj_typ_zakazenia(Osobnik o) {
        if (r.nextBoolean())
            o.stan = new Bezobjawowy();
        else
            o.stan = new Objawowy();
        o.czasZarazenia = 0;

    }

    Memento memento() {
        List<Osobnik> kopia = new ArrayList<>();

        for(Osobnik o : Populacja){
            kopia.add(o.deepCopy());
        }
        return new Memento(kopia);
    }

    void restore(Memento m) {
        List<Osobnik> kopia = new ArrayList<>();

        for(Osobnik o : m.stan){
            kopia.add(o.deepCopy());
        }

        this.Populacja = new ArrayList<>(kopia);
    }

    List<Osobnik> getPopulacja() {
        return Populacja;
    }

    void krok(){
        double dt = 1.0 / 25.0;
        for (Osobnik o : Populacja) {
            o.krok(dt);
        }
        int j = 0;
        int dodac = 0;
        while (j < Populacja.size()) {
            Osobnik o = Populacja.get(j);
            double x_old = o.polozenie.getX();
            double y_old = o.polozenie.getY();
            double x;
            double y;
            Vector2D v;
            do{ //krok z uwzglednieniem prędkości (max 2.5m/s)
                x = r.nextDouble(-0.1,0.1);
                y = r.nextDouble(-0.1,0.1);
                v = new Vector2D(x+o.polozenie.getX(), y+o.polozenie.getY());
            }while(o.polozenie.distance(v)>0.1);
            o.polozenie = v; // każdy osobnik zrobił krok, korygujemy tych co wypadli z planszy
            if(o.polozenie.getX()>n || o.polozenie.getX()<0 || o.polozenie.getY()>m || o.polozenie.getY()<0){
                if(r.nextBoolean()){
                    o.polozenie.setX(x_old);
                    o.polozenie.setY(y_old);
                }
                else{
                    //System.out.println(o.unikat + " odszedł z populacji!!!!!!!!!!");
                    Populacja.remove(o);
                    j--;
                    dodac++;
                }
            }//kazdy kto wyszedl za linie zawrócił lub odszedł
            j++; //korekta indeksu listy populacji
        }
        for(int i = 0; i<dodac; i++){
            Osobnik o = new Osobnik(0,0, r.nextInt(0,45000));
            switch(r.nextInt(0,4)){
                case 0:
                {
                    o.polozenie.setX(r.nextDouble(0,n));
                    break;
                }
                case 1:{
                    o.polozenie.setY(r.nextDouble(0,m));
                    break;
                }
                case 2:{
                    o.polozenie.setX(n);
                    o.polozenie.setY(r.nextDouble(0,m));
                    break;
                }
                case 3:{
                    o.polozenie.setY(m);
                    o.polozenie.setX(r.nextDouble(0,n));
                    break;
                }
            }
            int zakazony = r.nextInt(0,10);
            if(zakazony==1){losuj_typ_zakazenia(o);}
            Populacja.add(o);
//            if(!o.stan.zakazony()){
//                System.out.println("Przyszedl zdrowy osobnik!");
//            }
//            else{
//                System.out.println("Przyszedł chory osobnik!");
//            }
        }



        for (Osobnik z : Populacja) {
            if (!z.stan.zakazony()) continue;
            for (Osobnik h : Populacja) {
                if (h.stan.odporny() || h.stan.zakazony()) continue;

                double dist = z.polozenie.distance(h.polozenie);

                if (dist <= 2.0) {
                    h.bliskiKontakt.put(z, h.bliskiKontakt.getOrDefault(z, 0.0) + dt);

                    if (h.bliskiKontakt.get(z) >= 3.0) {
                        // zakażenie
                        int p = z.stan.szansaZakazenia();
                        if (p == 100) {
                            //System.out.println("O nie! Zarażono mnie! Mój czas leczenia to "+ Math.round(h.czasLeczenia*25) + " kroków. Jestem "+h.unikat);
                            losuj_typ_zakazenia(h);
                        }
                        else if (r.nextBoolean()){
                            //System.out.println("O nie! Zarażono mnie! Mój czas leczenia to "+ Math.round(h.czasLeczenia*25) + " kroków. Jestem "+h.unikat);
                            losuj_typ_zakazenia(h);
                        }
                    }
                }
                else {
                    h.bliskiKontakt.remove(z);
                }
            }
        }
    }
}
