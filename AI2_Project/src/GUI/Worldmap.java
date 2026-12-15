package GUI;
import Map.*;
import java.awt.*;
import javax.swing.*;

public class Worldmap extends JPanel {
    private KarteErstellen karte;
    public Worldmap(KarteErstellen karte){
        this.karte = karte;
        setBackground(Color.LIGHT_GRAY);
        setLayout(new GridLayout(karte.getHoehe(),  karte.getBreite()));
        for (int y = 0; y < karte.getHoehe(); y++) {
            for (int x = 0; x < karte.getBreite(); x++) {
                JPanel Feld = new JPanel();
                //Feld.setPreferredSize(new Dimension(20,20));

                Feld.setBackground(Color.GREEN);
                Feld.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
                add(Feld);
            }
        }
    }
    @Override
    public Dimension getPreferredSize() {
        int feldgröße = 65;
        return new Dimension(karte.getBreite()*feldgröße,karte.getHoehe()*feldgröße);
    }
}
