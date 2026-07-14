package model.Player;

import model.Piece.*;
import model.Team;

import java.util.ArrayList;
import java.util.Random;

/**
 * This class creates the Army (collection of Pieces)
 * for the players
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
public  class Army
{
    private ArrayList<Piece> Icepieces = new ArrayList<>();
    private ArrayList<Piece> Firepieces = new ArrayList<>();
    private ArrayList<Piece> DeadIcePieces = new ArrayList<>();
    private ArrayList<Piece> DeadFirePieces = new ArrayList<>();
    /**
     * <b>constructor</b>: Constructs a new instance of Army
     * which contains all the pieces of each side.
     */
    public Army(){
        initIceArmy();
        initFireArmy();
    }
    /**
     * Overrides the toString method to return the string representation of the army.
     * @post the String representation of the army is returned.
     * @return a String.
     */
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();

        if (Icepieces.size() == 0 ) s.append("Ice Pieces is empty\n");

        for (int i = 0; i< Icepieces.size(); i++){
            s.append(Icepieces.get(i)).append("\n");
        }

        if (Firepieces.size() == 0 ) s.append("Fire Pieces is empty\n");

        for (int i = 0; i< Firepieces.size(); i++){
            s.append(Firepieces.get(i)).append("\n");
        }


        return s.toString();
    }
    /*
    /**
     * Returns a Position for a Piece to be out of the available.
     * ones from either the teams.
     * @param availablePositions  an ArrayList that contain the available positions for the team.
     * @post A position for a Piece.
     */

    /*
    public Position getavailablePosition(ArrayList<Position> availablePositions){

        Random rand = new Random();
        int int_random_index = rand.nextInt(availablePositions.size());
        Position result = availablePositions.get(int_random_index);
        availablePositions.remove(int_random_index);
        return result;
    }

     */
    /**
     * Fills the arrayList with the Ice pieces on the appropriate positions.
     * @post The Ice Army is ready.
     */
    public void initIceArmy(){
        /*
        ArrayList<Position> availablePositions = new ArrayList<>();
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 10; j++){
                Position x = new Position(i,j);
                availablePositions.add(x);
            }
        }

         */

        Dragon ICEdragon = new Dragon(Team.ICE);
        Mage ICEmage = new Mage(Team.ICE);;
        Knight ICEknight1 = new Knight(Team.ICE);;
        Knight ICEknight2 = new Knight(Team.ICE);
        BeastRider ICEbeastRider1 = new BeastRider(Team.ICE);
        BeastRider ICEbeastRider2 = new BeastRider(Team.ICE);
        BeastRider ICEbeastRider3 = new BeastRider(Team.ICE);
        Sorceress ICEsorceress1 = new Sorceress(Team.ICE);
        Sorceress ICEsorceress2 = new Sorceress(Team.ICE);
        Yeti Yeti1 = new Yeti();
        Yeti Yeti2 = new Yeti();
        Elf ICEelf1 = new Elf(Team.ICE);
        Elf ICEelf2 = new Elf(Team.ICE);
        Dwarf ICEdwarf1 = new Dwarf(Team.ICE);
        Dwarf ICEdwarf2 = new Dwarf(Team.ICE);
        Dwarf ICEdwarf3 = new Dwarf(Team.ICE);
        Dwarf ICEdwarf4 = new Dwarf(Team.ICE);
        Dwarf ICEdwarf5 = new Dwarf(Team.ICE);
        Scout ICEscout1 = new Scout(Team.ICE);
        Scout ICEscout2 = new Scout(Team.ICE);
        Scout ICEscout3 = new Scout(Team.ICE);
        Scout ICEscout4 = new Scout(Team.ICE);
        Slayer ICEslayer = new Slayer(Team.ICE);
        Bomb ICEbomb1 = new Bomb(Team.ICE);
        Bomb ICEbomb2 = new Bomb(Team.ICE);
        Bomb ICEbomb3 = new Bomb(Team.ICE);
        Bomb ICEbomb4 = new Bomb(Team.ICE);
        Bomb ICEbomb5 = new Bomb(Team.ICE);
        Bomb ICEbomb6 = new Bomb(Team.ICE);
        Flag ICEflag = new Flag(Team.ICE);

        Icepieces.add(ICEdragon);
        Icepieces.add(ICEmage);
        Icepieces.add(ICEknight1);
        Icepieces.add(ICEknight2);
        Icepieces.add(ICEbeastRider1);
        Icepieces.add(ICEbeastRider2);
        Icepieces.add(ICEbeastRider3);
        Icepieces.add(ICEsorceress1);
        Icepieces.add(ICEsorceress2);
        Icepieces.add(Yeti1);
        Icepieces.add(Yeti2);
        Icepieces.add(ICEelf1);
        Icepieces.add(ICEelf2);
        Icepieces.add(ICEdwarf1);
        Icepieces.add(ICEdwarf2);
        Icepieces.add(ICEdwarf3);
        Icepieces.add(ICEdwarf4);
        Icepieces.add(ICEdwarf5);
        Icepieces.add(ICEscout1);
        Icepieces.add(ICEscout2);
        Icepieces.add(ICEscout3);
        Icepieces.add(ICEscout4);
        Icepieces.add(ICEslayer);
        Icepieces.add(ICEbomb1);
        Icepieces.add(ICEbomb2);
        Icepieces.add(ICEbomb3);
        Icepieces.add(ICEbomb4);
        Icepieces.add(ICEbomb5);
        Icepieces.add(ICEbomb6);
        Icepieces.add(ICEflag);
    }
    /**
     * Fills the arrayList with the Fire pieces on the appropriate positions
     * @post The Fire Army is ready.
     */
    public void  initFireArmy(){
        /*
        ArrayList<Position> availablePositions = new ArrayList<>();
        for (int i = 5; i < 8; i++){
            for (int j = 0; j < 10; j++){
                Position x = new Position(i,j);
                availablePositions.add(x);
            }
        }
         */

        Dragon FIREdragon = new Dragon(Team.FIRE);
        Mage FIREmage = new Mage(Team.FIRE);;
        Knight FIREknight1 = new Knight(Team.FIRE);;
        Knight FIREknight2 = new Knight(Team.FIRE);
        BeastRider FIREbeastRider1 = new BeastRider(Team.FIRE);
        BeastRider FIREbeastRider2 = new BeastRider(Team.FIRE);
        BeastRider FIREbeastRider3 = new BeastRider(Team.FIRE);
        Sorceress FIREsorceress1 = new Sorceress(Team.FIRE);
        Sorceress FIREsorceress2 = new Sorceress(Team.FIRE);
        LavaBeast lavaBeast1 = new LavaBeast();
        LavaBeast lavaBeast2 = new LavaBeast();
        Elf FIREelf1 = new Elf(Team.FIRE);
        Elf FIREelf2 = new Elf(Team.FIRE);
        Dwarf FIREdwarf1 = new Dwarf(Team.FIRE);
        Dwarf FIREdwarf2 = new Dwarf(Team.FIRE);
        Dwarf FIREdwarf3 = new Dwarf(Team.FIRE);
        Dwarf FIREdwarf4 = new Dwarf(Team.FIRE);
        Dwarf FIREdwarf5 = new Dwarf(Team.FIRE);
        Scout FIREscout1 = new Scout(Team.FIRE);
        Scout FIREscout2 = new Scout(Team.FIRE);
        Scout FIREscout3 = new Scout(Team.FIRE);
        Scout FIREscout4 = new Scout(Team.FIRE);
        Slayer FIREslayer = new Slayer(Team.FIRE);
        Bomb FIREbomb1 = new Bomb(Team.FIRE);
        Bomb FIREbomb2 = new Bomb(Team.FIRE);
        Bomb FIREbomb3 = new Bomb(Team.FIRE);
        Bomb FIREbomb4 = new Bomb(Team.FIRE);
        Bomb FIREbomb5 = new Bomb(Team.FIRE);
        Bomb FIREbomb6 = new Bomb(Team.FIRE);
        Flag FIREflag = new Flag(Team.FIRE);

        Firepieces.add(FIREdragon);
        Firepieces.add(FIREmage);
        Firepieces.add(FIREknight1);
        Firepieces.add(FIREknight2);
        Firepieces.add(FIREbeastRider1);
        Firepieces.add(FIREbeastRider2);
        Firepieces.add(FIREbeastRider3);
        Firepieces.add(FIREsorceress1);
        Firepieces.add(FIREsorceress2);
        Firepieces.add(lavaBeast1);
        Firepieces.add(lavaBeast2);
        Firepieces.add(FIREelf1);
        Firepieces.add(FIREelf2);
        Firepieces.add(FIREdwarf1);
        Firepieces.add(FIREdwarf2);
        Firepieces.add(FIREdwarf3);
        Firepieces.add(FIREdwarf4);
        Firepieces.add(FIREdwarf5);
        Firepieces.add(FIREscout1);
        Firepieces.add(FIREscout2);
        Firepieces.add(FIREscout3);
        Firepieces.add(FIREscout4);
        Firepieces.add(FIREslayer);
        Firepieces.add(FIREbomb1);
        Firepieces.add(FIREbomb2);
        Firepieces.add(FIREbomb3);
        Firepieces.add(FIREbomb4);
        Firepieces.add(FIREbomb5);
        Firepieces.add(FIREbomb6);
        Firepieces.add(FIREflag);

    }

    /**
     * Checks if the arrayList Fire pieces is empty
     * @post The state of the Fire pieces is returned.
     * @return True if Fire pieces is empty, False otherwise.
     */
    public boolean FIreisEmpty()
    {
        return Firepieces.size() == 0;
    }

    /**
     * Checks if the arrayList Ice pieces is empty
     * @post The state of the Ice pieces is returned.
     * @return True if Ice pieces is empty, False otherwise.
     */
    public boolean IceisEmpty()
    {
        return Icepieces.size() == 0;
    }
    /**
     * Removes a Piece from arrayList pieces
     * @param x a Piece of the arraylist pieces
     * @post a piece is removed from the board and placed on the deadpieces arraylist.
     */
    public void removePiece(Piece x)
    {

    }
    /**
     * Returns the arrayList Firepieces
     * @post the arraylist Firepieces is returned.
     * @return arraylist Firepieces
     */
    public ArrayList<Piece> getFirePieces()
    {
        return this.Firepieces;
    }

    /**
     * Returns the arrayList Icepieces
     * @post the arraylist Icepieces is returned.
     * @return arraylist Icepieces
     */
    public ArrayList<Piece> getIcePieces()
    {
        return this.Icepieces;
    }
    /**
     * Puts a dead Piece back on the arrayList pieces
     */
    public void restoreFirePiece(Piece x)
    {
        Firepieces.add(x);// FIND A POSITION
    }

    /**
     * Puts a dead Piece back on the arrayList pieces
     */
    public void restoreIcePiece(Piece x)
    {
        Icepieces.add(x);// FIND A POSITION
    }

    /**
     * Returns a Piece from the arrayList pieces
     */
    public Piece getFirePiece(int index)
    {
        return Firepieces.get(index);
    }

    /**
     * Returns a Piece from the arrayList pieces
     */
    public Piece getIcePiece(int index)
    {
        return Icepieces.get(index);
    }
}
