package model.Piece;

import model.Team;
/**
 * This class creates a new Knight Piece
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
public class Knight extends MovablePiece implements Piece {
    /**
     * <b>constructor</b>: Constructs a new instance of Knight and via the
     * parent's class MovablePiece setters sets the data,
     * team=team,position=position and its rank=8.
     * @pre the assigned position must be part of the team's available positions.
     * @param team the assigned team.
     */
    public Knight(Team team) {
        setTeam(team);
        //setPosition(position);
        setRank(8);
    }
    @Override
    public String toString() {
        return "Knight" + super.toString();
    }
}