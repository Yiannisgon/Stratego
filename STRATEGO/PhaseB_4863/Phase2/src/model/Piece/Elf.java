package model.Piece;

import model.Team;
/**
 * This class creates a new Elf Piece
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
public class Elf extends MovablePiece implements Piece {
    /**
     * <b>constructor</b>: Constructs a new instance of Elf and via the
     * parent's class MovablePiece setters sets the data,
     * team=team,position=position and its rank=5.
     * @pre the assigned position must be part of the team's available positions.
     * @param team the assigned team.
     */
    public Elf(Team team) {
        setTeam(team);
        //setPosition(position);
        setRank(4);
    }
    @Override
    public String toString() {
        return "Elf" + super.toString();
    }
}