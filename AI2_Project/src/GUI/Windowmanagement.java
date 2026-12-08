package GUI;
import java.awt.*;
import javax.swing.*;

public class Windowmanagement extends JFrame {
    private final JPanel Tab = new JPanel();
    private final String[] TerrainTypes = {};

    public Windowmanagement() {
        setTitle("AI2 Project");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
