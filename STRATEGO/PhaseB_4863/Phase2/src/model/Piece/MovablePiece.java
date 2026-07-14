package model.Piece;

import model.Team;
/**
 * This class extends the class Piece
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
public abstract class MovablePiece implements Piece{
    private Team team;
    private int Rank;
    //private Position position;
    private boolean extraction;
    /**
     * Returns the result of the attack to the given piece.
     * @param defpiece the defending piece.
     * @post the result of the attack is returned.
     * @return the result of the attack.
     */
    public Result attack(Piece defpiece)
    {
        if ( this.getRank() < defpiece.getRank())       return Result.LOSS;
        else if ( this.getRank() == defpiece.getRank()) return Result.DRAW;
        else if ( this.getRank() > defpiece.getRank())  return Result.WIN;
        return null;
    };
    /*
    /**
     * Replaces the position of the piece with the new position.
     * @param newposition the new position of the piece.
     * @pre the new position must be within the limits of the 8x10 board.
     * @post the position of the piece is returned.
     */
    //public void move(Position newposition){};

    /*
    public void showAvailableMoves(){};
    @Override
    public void setPosition(Position position){
        this.position = position;
    }

    @Override
    public Position getPosition() {
        return this.position;
    }
    */
    @Override
    public Team getTeam() {
        return this.team;
    }
    @Override
    public void setTeam(Team team) {
        this.team = team;
    }

    /**
     * Changes the state of the piece's extraction.
     * @param extraction the new extraction.
     * @post the extraction of the piece is changed.
     */
    public void setExtraction(boolean extraction) { this.extraction = extraction; }
    /**
     * Checks if the piece has extracted another piece in this game.
     * @post the extraction of the piece is returned.
     * @return the extraction of the piece.
     */
    public boolean hasExtracted(){ return this.extraction; }

    @Override
    public int getRank() {
        return this.Rank;
    }
    @Override
    public void setRank(int rank) {
        this.Rank = rank;
    }

    @Override
    public String toString() {
        return " team=" + team +
                        ", Rank=" + Rank; //+ ", Position=" + position//
    }
}
