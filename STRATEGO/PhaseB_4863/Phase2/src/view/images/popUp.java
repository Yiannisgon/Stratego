package view.images;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class popUp extends JFrame {
    private boolean armybool=false;
    private boolean retreatbool=false;
    private boolean applied = false;
    public popUp() throws HeadlessException {
        super();
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setName("Options Menu");
        Checkbox armyCheckBox = new Checkbox("Small army");
        Checkbox retreatsCheckBox = new Checkbox("No retreats");

        this.setLayout(new GridLayout(2,0));
        this.add(armyCheckBox);
        this.add(retreatsCheckBox);
        armyCheckBox.addItemListener(e -> armybool = (e.getStateChange() == 1));
        retreatsCheckBox.addItemListener(e -> retreatbool = (e.getStateChange() == 1));

        this.setSize(200,200);
        this.setLocationRelativeTo(null);
    }

    public boolean isArmybool() {
        return armybool;
    }

    public boolean isRetreatbool() {
        return retreatbool;
    }

    public boolean isApplied() {
        return applied;
    }
}

