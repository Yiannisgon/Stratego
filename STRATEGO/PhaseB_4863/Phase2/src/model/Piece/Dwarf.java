package model.Piece;

import model.Team;
/**
 * This class creates a new Dwarf Piece
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
public class Dwarf extends SpecialMovablePiece implements Piece{
    /**
     * <b>constructor</b>: Constructs a new instance of Dwarf and via the
     * parent's class MovablePiece setters sets the data,
     * team=team,position=position and its rank=3.
     * @pre the assigned position must be part of the team's available positions.
     * @param team the assigned team.
     */
    public Dwarf(Team team){
        setTeam(team);
        //setPosition(position);
        setRank(3);
    }
    @Override
    public String toString() {
        return "Dwarf" + super.toString();
    }

    @Override
    public Result attack(Piece defpiece) {

        if(defpiece.getRank() == 11)return Result.WIN;
        return super.attack(defpiece);

    }
}
