package view;

import model.Board.Board;
import model.Player.Player;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
/**
 * Contains the panel needed for
 * the menu interface of the game
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
public class GUI extends JPanel{
    private JLabel activeRules = new JLabel("Active Rules");
    private JCheckBox smallarmy  = new JCheckBox("Smaller Army");
    private JCheckBox noretreat = new JCheckBox("No Retreats");
    private JLabel activePlayer = new JLabel("PLAYER 1");
    private JLabel stats = new JLabel("data");
    private JLabel captures = new JLabel("Captures");

    GUI() throws IOException {
        super();
        this.setLayout(new GridLayout(0,1));
        this.setBackground(Color.GRAY);
        activeRules.setFont(new Font("Serif", Font.BOLD, 30));
        activePlayer.setFont(new Font("Serif", Font.BOLD, 30));
        captures.setFont(new Font("Serif", Font.BOLD, 30));
        smallarmy.setBackground(Color.GRAY);
        noretreat.setBackground(Color.GRAY);

        this.add(activeRules);
        this.add(smallarmy);
        this.add(noretreat);
        this.add(activePlayer);
        this.add(stats);
        this.add(captures);

    }
    /*
    public void setOptions(boolean army, boolean retreat){
        if (army) this.smallarmy.doClick();
        if (retreat)this.noretreat.doClick();
    }

     */


    /**
     * This method changes the data of the player with those of the current player
     * @param player
     * @param r current turn
     */
    public void setData(Player player, int r){
        this.activePlayer.setText(player.getName());
        this.stats.setText("<html>Succesful attack prerc. : " + player.getSuccessfulattacks() + " / " + player.getTotalAttacks()
                + "<br/>Rescues " + player.getTotalextractions()
                + "<br/>Turn " + r + "<html>");

    }
}
