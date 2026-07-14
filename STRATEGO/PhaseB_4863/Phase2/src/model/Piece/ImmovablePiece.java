package model.Piece;

import model.Team;
/**
 * This class extends the class Piece
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
public abstract class ImmovablePiece implements Piece
{
    private Team team;
    private int Rank;
   // private Position position;

    /*
    public void setPosition(Position position){
        this.position = position;
    }

    public Position getPosition() {
        return this.position;
    }
    */

    public Team getTeam() {
        return this.team;
    }
    public void setTeam(Team team) {
        this.team = team;
    }

    public int getRank() {
        return this.Rank;
    }
    public void setRank(int rank) {
        this.Rank = rank;
    }

    @Override
    public Result attack(Piece defpiece) {
        System.out.println("im not supposed to move");
        return null;
    }

    @Override
    public String toString() {
        return " team=" + team +
                ", Rank=" + Rank;// + ", Position=" + position
    }
}
