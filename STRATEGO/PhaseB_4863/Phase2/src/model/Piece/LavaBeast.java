package model.Piece;

import model.Team;
/**
 * This class creates a new LavaBeast Piece
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
public class LavaBeast extends MovablePiece implements Piece {
    /**
     * <b>constructor</b>: Constructs a new instance of LavaBeast and via the
     * parent's class MovablePiece setters sets the data,
     * team=FIRE,position=position and its rank=5.
     * @pre the assigned position must be part of the team's available positions.
     */
    public LavaBeast() {
        setTeam(Team.FIRE);
        //setPosition(position);
        setRank(5);
    }
    @Override
    public String toString() {
        return "LavaBeast" + super.toString();
    }
}