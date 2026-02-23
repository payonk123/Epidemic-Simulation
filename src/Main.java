import javax.swing.*;
import java.awt.*;
import java.util.concurrent.Flow;

public class Main {
    public static void main(String[] args) {
        int n = 30;
        int m = 20;

        Symulacja sym = new Symulacja(n,m,500, true);

        JFrame frame = new JFrame("Symulacja");
        JPanel root = new JPanel();
        root.setLayout(new FlowLayout(FlowLayout.LEADING));
        OknoSymulacji panel = new OknoSymulacji(sym);
        OknoZapisu panelZapisu= new OknoZapisu(sym);

        frame.setContentPane(root);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        root.add(panel);
        root.add(panelZapisu);
        frame.pack();
        frame.setVisible(true);
        frame.setResizable(false);


        while (true) {
            sym.krok();
            panel.repaint();

            try {
                Thread.sleep(40);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}




