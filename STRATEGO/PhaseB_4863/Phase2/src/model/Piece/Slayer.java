package model.Piece;

import model.Team;
/**
 * This class creates a new Slayer Piece
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
public class Slayer extends SpecialMovablePiece implements Piece{
    /**
     * <b>constructor</b>: Constructs a new instance of Slayer and via the
     * parent's class MovablePiece setters sets the data,
     * team=team,position=position and its rank=1.
     * @pre the assigned position must be part of the team's available positions.
     * @param team the assigned team.
     */
    public Slayer(Team team){
        setTeam(team);
        //setPosition(position);
        setRank(1);
    }
    @Override
    public String toString() {
        return "Slayer" + super.toString();
    }

    @Override
    public Result attack(Piece defpiece) {

        if(defpiece.getRank() == 10)return Result.WIN;
        return super.attack(defpiece);

    }
}
