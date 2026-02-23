import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;


public class OknoZapisu extends JPanel {
    CareTaker careTaker;
    JButton saveButton = new JButton("Zapisz stan");
    JButton loadButton = new JButton("Wczytaj stan");
    JComboBox<String> savedStates = new JComboBox<>();

    public OknoZapisu(Symulacja sim) {
        careTaker = new CareTaker(sim);

        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(200, 75));
        setLayout(new GridLayout(3,1));

        add(saveButton);
        add(savedStates);
        add(loadButton);

        saveButton.addActionListener(event -> {
            careTaker.create();
            savedStates.addItem(LocalDateTime.now().toString());
        });

        loadButton.addActionListener(event -> {
            int idx = savedStates.getSelectedIndex();
            System.out.println("Wybrano stan: " + idx);
            careTaker.restore(idx);
        });
    }
}