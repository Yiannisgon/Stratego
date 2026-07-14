package model.Piece;

import model.Team;
/**
 * This class creates a new Flag Piece
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
public class Flag extends ImmovablePiece implements Piece
{
    /**
     * <b>constructor</b>: Constructs a new instance of Bomb and via the
     * parent's class ImmovablePiece setters sets the data,
     * team=team,position=position and its rank=0(custom value that helps with method attack).
     * @pre the assigned position must be part of the team's available positions.
     * @param team the assigned team.
     */
    public Flag(Team team)
    {
        //setPosition(position);
        setTeam(team);
        setRank(0);
    }

    @Override
    public String toString() {
        return "Flag" + super.toString();
    }
}
