package model.Piece;

import model.Team;
/**
 * This class creates a new Mage Piece
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
public class Mage extends MovablePiece implements Piece {
    /**
     * <b>constructor</b>: Constructs a new instance of Mage and via the
     * parent's class MovablePiece setters sets the data,
     * team=team,position=position and its rank=9.
     * @pre the assigned position must be part of the team's available positions.
     * @param team the assigned team.
     */
    public Mage(Team team) {
        setTeam(team);
        //setPosition(position);
        setRank(9);
    }
    @Override
    public String toString() {
        return "Mage" + super.toString();
    }
}