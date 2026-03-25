package edu.hitsz.start;

import edu.hitsz.application.Main;
import edu.hitsz.application.game.EasyGame;
import edu.hitsz.application.game.HardGame;
import edu.hitsz.application.game.NormalGame;
import edu.hitsz.music.MusicManager;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StartMenu {
    private JPanel MainPanel;
    private JPanel ModePanel;
    private JPanel MusicPanel;
    private JButton easyButton;
    private JButton normalButton;
    private JButton hardButton;
    private JComboBox musicBox;
    private JLabel MODE;
    private JLabel titleLabel;

    public JPanel getMainPanel(){
        return MainPanel;
    }

    public StartMenu(){
        easyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                EasyGame easyGame = new EasyGame();
                Main.cardPanel.add(easyGame, "easyGame");
                Main.cardLayout.show(Main.cardPanel, "easyGame");
                easyGame.action();
            }
        });
        normalButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                NormalGame normalGame = new NormalGame();
                Main.cardPanel.add(normalGame, "normalGame");
                Main.cardLayout.show(Main.cardPanel, "normalGame");
                normalGame.action();
            }
        });
        hardButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                HardGame hardGame = new HardGame();
                Main.cardPanel.add(hardGame, "hardGame");
                Main.cardLayout.show(Main.cardPanel, "hardGame");
                hardGame.action();
            }
        });
        musicBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boolean enabled = musicBox.getSelectedIndex() == 0;
                MusicManager.setEnabled(enabled);
            }
        });
    }
}
