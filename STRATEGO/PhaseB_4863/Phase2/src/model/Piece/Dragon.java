package model.Piece;

import model.Team;
/**
 * This class creates a new Dragon Piece
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
public class Dragon extends MovablePiece implements Piece {
    /**
     * <b>constructor</b>: Constructs a new instance of Dragon and via the
     * parent's class MovablePiece setters sets the data,
     * team=team,position=position and its rank=10.
     * @pre the assigned position must be part of the team's available positions.
     * @param team the assigned team.
     */
    public Dragon(Team team) {
        setTeam(team);
        //setPosition(position);
        setRank(10);
    }
    @Override
    public String toString() {
        return "Dragon" + super.toString();
    }
}