package view;

import model.Piece.*;
import model.Team;

import java.awt.*;
import java.awt.event.MouseListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.*;

/**
 * Contains the View needed for
 * the graphical interface of the game
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
public class VisualBoard extends JFrame {

    private boolean IcePlayer = true;
    private PieceButton[][]  buttonBoard = new PieceButton[8][10];
    private ArrayList<PieceButton>  displayedButtons = new ArrayList<PieceButton>();
    private JPanel panel = new JPanel();
    private GUI gui = new GUI();

    /**
     * <b>constructor</b>: Constructs a new JFrame for the game.
     * @throws IOException
     */
    public VisualBoard() throws IOException {
        this.setResizable(false);
        this.setTitle("MovePiece Demo");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        Container content = this.getContentPane();
        content.setLayout(new BorderLayout());
        this.panel.setLayout(new GridLayout(8, 10));

        //this.add(panel);
        //this.setSize(300, 300);
        //this.pack();
        //filling the board with pieces based of the newboard
        /*
        for (int i = 0; i < 8; i++){
            for (int j = 0; j < 10; j++){
                PieceButton b = new PieceButton(i,j);
                if (newboard.getTiles()[i][j].getState() == State.OCCUPIED) {
                    b.setIcon(getImageCard(newboard.getTile(i,j).getCurrentPiece(), newboard.getTile(i,j).getCurrentPiece().getTeam()));
                    b.setName(piecename);
                    b.setBorder(BorderFactory.createLineBorder(Color.black));
                    b.addMouseListener(cl);
                    b.setMypiece(newboard.getTiles()[i][j].getCurrentPiece());
                    b.setMystate(newboard.getTiles()[i][j].getState());

                }
                else if (newboard.getTiles()[i][j].getState() == State.UNOCCUPIED) {
                    b.setBorder(BorderFactory.createLineBorder(Color.black));
                    b.addMouseListener(cl);
                    b.setName(null);
                    b.setMystate(State.UNOCCUPIED);
                    newboard.getTile(i,j).setCurrentButton(b);
                }
                else if (newboard.getTile(i,j).getState() == State.LAKE) {
                    b.setBackground(Color.YELLOW);
                    b.setMystate(State.LAKE);
                }
                panel.add(b);
            }
        }
        add(panel);
        iconSelected = false;
*/

    }
    public void changeActivePlayer(){
        this.IcePlayer = !this.IcePlayer;
        for (PieceButton b : displayedButtons){
            b.switchVisibility();
        }
    }
    public void HighlightButton(int row, int col){
        for (PieceButton b : displayedButtons){
            if (b.getRow()==row && b.getCol()==col) {
                b.setBorder(BorderFactory.createLineBorder(Color.GREEN, 3));
                b.setAvailability(true);
            }
        }
    }

    public void removeHighlighters(){
        for (PieceButton b : displayedButtons){
            b.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            b.setAvailability(false);
        }
    }
    public void setPieceButton(Piece piece, int row, int col, MouseListener cl){
        //CardListener cl = new CardListener();
        PieceButton b = new PieceButton(row,col);
        if (piece.getTeam() == Team.ICE) {
            b.setIcon(getImageCard(piece));
            b.setimageBack(getIceImageBack());
        }
        else {
            b.setIcon(getFireImageBack());
            b.setimageBack(getImageCard(piece));
        }
        //border + name +listener
        b.setName(piecename);
        b.setBorder(BorderFactory.createLineBorder(Color.black));
        b.addMouseListener(cl);
        this.panel.add(b);
        this.displayedButtons.add(b);
    }
    public void setEmptyPieceButton(int row, int col, MouseListener cl){
        //Controller.CardListener cl = new Controller.CardListener();
        PieceButton b = new PieceButton(row,col);
        //b.setIcon(null);
        //border + name +listener
        b.setName(null);
        b.setBorder(BorderFactory.createLineBorder(Color.black));
        b.addMouseListener(cl);
        this.panel.add(b);
        this.displayedButtons.add(b);
    }
    public void setLakeButton(int row, int col){
        PieceButton b = new PieceButton(row,col);
        b.setBackground(Color.YELLOW);
        b.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        //lakeButton listener
        this.panel.add(b);
        this.displayedButtons.add(b);
    }

    public void addPanelOnFrame(){
        //this.setSize(300, 300);

        this.add("Center", this.panel);
        this.add("East", this.gui);
        this.pack();

    }

    public boolean isIcePlayer() {
        return IcePlayer;
    }

    public void setButtonBoard(PieceButton[][] buttonBoard) {
        this.buttonBoard = buttonBoard;
    }

    public PieceButton[][] getButtonBoard() {
        return this.buttonBoard;
    }

    public GUI getGui() {
        return this.gui;
    }

    public static String piecename = "A piece";

    private ImageIcon getFireImageBack() { // image for background
        try {
            return new ImageIcon(ImageIO.read(getClass().getResource("./images/RedPieces/redHidden.png"))
                    .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    private ImageIcon getIceImageBack() { // image for background
        try {
            return new ImageIcon(ImageIO.read(getClass().getResource("./images/bluePieces/blueHidden.png"))
                    .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }


    private ImageIcon getImageCard(Piece piece) { // image for card
        try {
            Team team = piece.getTeam();
            if (team == Team.FIRE) {
                // System.out.println(getClass().getResource("./images/bluePieces/beastRiderB.png"));
                if (piece instanceof BeastRider) return new ImageIcon(ImageIO.read(getClass().getResource("./images/RedPieces/beastRiderR.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
                if (piece instanceof Bomb) return new ImageIcon(ImageIO.read(getClass().getResource("./images/RedPieces/trapR.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
                if (piece instanceof Dragon) return new ImageIcon(ImageIO.read(getClass().getResource("./images/RedPieces/dragonR.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
                if (piece instanceof Dwarf) return new ImageIcon(ImageIO.read(getClass().getResource("./images/RedPieces/dwarfR.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
                if (piece instanceof Elf) return new ImageIcon(ImageIO.read(getClass().getResource("./images/RedPieces/elfR.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
                if (piece instanceof Flag) return new ImageIcon(ImageIO.read(getClass().getResource("./images/RedPieces/flagR.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
                if (piece instanceof Knight) return new ImageIcon(ImageIO.read(getClass().getResource("./images/RedPieces/knightR.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
                if (piece instanceof LavaBeast) return new ImageIcon(ImageIO.read(getClass().getResource("./images/RedPieces/lavaBeast.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
                if (piece instanceof Mage) return new ImageIcon(ImageIO.read(getClass().getResource("./images/RedPieces/mageR.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
                if (piece instanceof Scout) return new ImageIcon(ImageIO.read(getClass().getResource("./images/RedPieces/scoutR.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
                if (piece instanceof Slayer) return new ImageIcon(ImageIO.read(getClass().getResource("./images/RedPieces/slayerR.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
                if (piece instanceof Sorceress) return new ImageIcon(ImageIO.read(getClass().getResource("./images/RedPieces/sorceressR.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
            }
            if (team == Team.ICE){
                if (piece instanceof BeastRider) return new ImageIcon(ImageIO.read(getClass().getResource("./images/bluePieces/beastRiderB.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
                if (piece instanceof Bomb) return new ImageIcon(ImageIO.read(getClass().getResource("./images/bluePieces/trapB.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
                if (piece instanceof Dragon) return new ImageIcon(ImageIO.read(getClass().getResource("./images/bluePieces/dragonB.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
                if (piece instanceof Dwarf) return new ImageIcon(ImageIO.read(getClass().getResource("./images/bluePieces/dwarfB.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
                if (piece instanceof Elf) return new ImageIcon(ImageIO.read(getClass().getResource("./images/bluePieces/elfB.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
                if (piece instanceof Flag) return new ImageIcon(ImageIO.read(getClass().getResource("./images/bluePieces/flagB.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
                if (piece instanceof Knight) return new ImageIcon(ImageIO.read(getClass().getResource("./images/bluePieces/knightB.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
                if (piece instanceof Mage) return new ImageIcon(ImageIO.read(getClass().getResource("./images/bluePieces/mageB.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
                if (piece instanceof Scout) return new ImageIcon(ImageIO.read(getClass().getResource("./images/bluePieces/scoutB.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
                if (piece instanceof Slayer) return new ImageIcon(ImageIO.read(getClass().getResource("./images/bluePieces/slayerB.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
                if (piece instanceof Sorceress) return new ImageIcon(ImageIO.read(getClass().getResource("./images/bluePieces/sorceressB.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
                if (piece instanceof Yeti) return new ImageIcon(ImageIO.read(getClass().getResource("./images/bluePieces/yeti.png"))
                        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image;
            }
            return null;
            //return new ImageIcon(ImageIO.read(getClass().getResource("./images/bluePieces/blueHidden.png"))
            //        .getScaledInstance(100, 80, Image.SCALE_SMOOTH)); // image
        } catch (IOException ex) {
            Logger.getLogger(VisualBoard.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    public class PieceButton extends JButton{
        private int row;
        private int col;
        private Icon imageBack;
        private boolean visibility;
        private boolean availability = false;

        PieceButton(int row, int col){
            super();
            this.row = row;
            this.col = col;
        }
        public int getCol() {
            return col;
        }

        public int getRow() {
            return row;
        }

        public void setCol(int col) {
            this.col = col;
        }

        public void setRow(int row) {
            this.row = row;
        }
        public void switchVisibility(){
            //swaps the icon back and front
            Icon temp = this.getIcon();
            this.setIcon(imageBack);
            imageBack = temp;
        }

        public void setimageBack(Icon imageBack) {
            this.imageBack = imageBack;
        }
        public Icon getimageBack(){
            return this.imageBack;
        }

        public void setAvailability(boolean availability) {
            this.availability = availability;
        }

        public boolean isAvailable() {
            return this.availability;
        }
    }
}