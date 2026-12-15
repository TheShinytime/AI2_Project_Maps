package GUI;
import Map.KarteErstellen;

import java.awt.*;
import javax.swing.*;

/**
 * Class for Window Management and Generation
 */
public class Windowmanagement extends JFrame {
    private final KarteErstellen Karte = new KarteErstellen(10,10);
    private final JPanel Tab = new JPanel();
    private final String[] TerrainTypes = {};

    /**
     * instance to generate the window with all its components and a given size
     */
    public Windowmanagement() {
        setTitle("AI2 Project");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 800);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.DARK_GRAY);
        MenuBar();

        JPanel map = new JPanel(new GridBagLayout());
        Worldmap worldmap = new Worldmap(Karte);
        map.add(worldmap);
        add(map,BorderLayout.CENTER);

        setVisible(true);

    }

    /**
     * implements the Menubar for all functions to be set in
     */
    private void MenuBar() {
        JPanel Menu = new JPanel(new BorderLayout());
        JMenuBar menubar = new JMenuBar();
        menubar.setOpaque(true);
        menubar.setAlignmentX(0);
        JMenu Edit = new JMenu("Edit");
        JMenu Load = new JMenu("Load");
        menubar.add(Edit);
        menubar.add(Load);
        menubar.add(SaveMenu());
        menubar.add(HelpMenu());
        Menu.add(menubar, BorderLayout.NORTH);
        add(Menu, BorderLayout.NORTH);
    }

    /**
     * implements all functions Save related
     *
     * @return JMenu of all Save related functions
     */
    private JMenu SaveMenu() {
        JMenu Save = new JMenu("Save");
        JMenuItem save = new JMenuItem("Save");
        save.addActionListener(e -> {
            System.out.println("Save");
            JFileChooser chooser = new JFileChooser();
            chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            JOptionPane.showMessageDialog(Windowmanagement.this, "Selected Directory:\n" + chooser.getCurrentDirectory());
        });
        JMenuItem saveastxt = new JMenuItem("Save as Text document");
        saveastxt.addActionListener(e -> {
            System.out.println("Save as Text document");
        });
        Save.add(save);
        Save.add(saveastxt);
        return Save;
    }

    /**
     * Implements all functions Help or Info related
     *
     * @return JMenu of all Help related functions
     */
    private JMenu HelpMenu() {
        JMenu Help = new JMenu("Help");
        JMenuItem About = new JMenuItem("About");
        About.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "AI2 Projekt - Maps V0.1 from xxx and yyy");
        });
        Help.add(About);
        return Help;
    }

    private  void Worldmap() {

    }
}


