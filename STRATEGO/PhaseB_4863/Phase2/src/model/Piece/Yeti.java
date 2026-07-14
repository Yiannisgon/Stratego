package model.Piece;

import model.Team;
/**
 * This class creates a new Yeti Piece
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
public class Yeti extends MovablePiece implements Piece {
    /**
     * <b>constructor</b>: Constructs a new instance of Yeti and via the
     * parent's class MovablePiece setters sets the data,
     * team=ICE,position=position and its rank=5.
     * @pre the assigned position must be part of the team's available positions.
     */
    public Yeti() {
        setTeam(Team.ICE);
        //setPosition(position);
        setRank(5);
    }
    @Override
    public String toString() {
        return "Yeti" + super.toString();
    }
}