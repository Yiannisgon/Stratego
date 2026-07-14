package model.Piece;

import model.Team;
/**
 * This class creates a new Scout Piece
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
public class Scout extends SpecialMovablePiece implements Piece{
    /**
     * <b>constructor</b>: Constructs a new instance of Scout and via the
     * parent's class MovablePiece setters sets the data,
     * team=team,position=position and its rank=2.
     * additionally sets the extraction= true because a Scout cannot extract.
     * @pre the assigned position must be part of the team's available positions.
     * @param team the assigned team.
     */
    public Scout(Team team){
        setTeam(team);
        //setPosition(position);
        setRank(2);
        setExtraction(true);
    }
    @Override
    public String toString() {
        return "Scout" + super.toString();
    }
    @Override
    public boolean hasExtracted(){ return true; }
/*
    @Override
    public void move(Position newposition) {

    }
*/
}
