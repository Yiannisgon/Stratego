package model.Piece;

import model.Team;
/**
 * This class creates a new Bomb Piece
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
// Bomb pieces will have the rank of -1
public class Bomb extends ImmovablePiece implements Piece
{
    /**
     * <b>constructor</b>: Constructs a new instance of Bomb and via the
     * parent's class ImmovablePiece setters sets the data,
     * team=team,position=position and its rank=11(custom value that helps with method attack).
     * @pre the assigned position must be part of the team's available positions.
     * @param team the assigned team.
     */
    public Bomb(Team team)
    {
        setTeam(team);
        setRank(11);
        //setPosition(position);
    }

    @Override
    public String toString() {
        return "Bomb" + super.toString();
    }
}
