import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class OknoSymulacji extends JPanel {

    private Symulacja symulacja;
    int skala = 25;
    public OknoSymulacji(Symulacja symulacja) {
        this.symulacja = symulacja;
        setPreferredSize(new Dimension(
                (int)(symulacja.n * skala+8),
                (int)(symulacja.m * skala+8)
        ));
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        //List<Osobnik> osoby = symulacja.getPopulacja();

        List<Osobnik> osoby = new ArrayList<>(symulacja.getPopulacja());

        for (Osobnik o : osoby) {
            Color kolor = Color.WHITE; // zdrowy

            if (o.stan instanceof Odporny) kolor = Color.GREEN;
            else if (o.stan instanceof Bezobjawowy) kolor = Color.YELLOW;
            else if (o.stan instanceof Objawowy) kolor = Color.RED;

            g.setColor(kolor);

            int x = (int) (o.polozenie.getX() * skala);
            int y = (int) (o.polozenie.getY() * skala);
            g.fillOval(x, y, 8, 8);
        }
    }
}
