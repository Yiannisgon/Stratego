package model.Piece;

import model.Team;
/**
 * Contains the methods signatures needed for
 * creating a Piece for the Board
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
public abstract interface Piece
{
    /**
     * Returns the rank of the piece.
     * @post  piece's rank has been returned.
     * @return Returns the rank of the piece.
     */
    abstract int getRank();
    /**
     * Replaces the rank of the piece with the given rank.
     * @pre the rank is int from 0 to 11
     * @post  piece's rank has changed.
     * @param rank the rank of the Piece.
     */
    void setRank(int rank);
    /**
     * Returns the team that the piece belongs.
     * @post  piece's value has been returned.
     * @return Returns the team that the piece belongs.
     */
    Team getTeam();
    /**
     * Replaces the team of the piece with the given team.
     * @param team the new team.
     * @pre the team is FIRE or ICE
     * @post  piece's team has changed.
     */
    void setTeam(Team team);
    /*
    /**
     * Replaces the position  of the piece with the given position.
     * @param pos the new position.
     * @pre the position is of type Position and must  be within the limits of the 8x10 board.
     * @post  piece's position has changed.
     */
    /*
    void setPosition(Position pos);
    /**
     * Returns the position of the piece.
     * @post  piece's position has been returned.
     * @return Returns the position of the piece.
     */
    /*
    Position getPosition();
    /**
     * Returns the String representation of the piece.
     * @post  piece's String representation has been returned.
     * @return Returns the String representation of the piece.
     */

    public Result attack(Piece defpiece);
    @Override
    String toString();

}