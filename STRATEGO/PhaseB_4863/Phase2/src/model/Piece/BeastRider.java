package model.Piece;

import model.Team;
/**
 * This class creates a new BeastRider Piece
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
public class BeastRider extends MovablePiece implements Piece {
    /**
     * <b>constructor</b>: Constructs a new instance of BeastRider and via the
     * parent's class MovablePiece setters sets the data,
     * team=team,position=position and its rank=7.
     * @pre the assigned position must be part of the team's available positions.
     * @param team the assigned team.
     */
    public BeastRider(Team team) {
        setTeam(team);
        //setPosition(position);
        setRank(7);
    }
    @Override
    public String toString() {
        return "BeastRider" + super.toString();
    }
}