package model.Board;

import model.Piece.Piece;

import javax.swing.*;

/**
 * This class creates the Tiles for the Pieces
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
public class Tile {
    private Piece currentPiece;
    private State state;

    /**
     * <b>constructor</b>: Constructs a new instance of Tile that
     * is not occupied by any Piece(sets state to UNOCCUPIED).
     */
    public Tile() {
        this.state = State.UNOCCUPIED;
    }

    /**
     * Assigns a Piece to the Tile and changes the State to OCCUPIED
     *
     * @param currentPiece the current Piece.
     * @pre the Tile must not have State= LAKE.
     * @post Tile's currentPiece and State has changed.
     */
    public void setCurrentPiece(Piece currentPiece) {
        this.currentPiece = currentPiece;
        this.state = State.OCCUPIED;
    }

    /**
     * Assigns a Tile as a LAKE Tile and changes the State to Lake.
     *
     * @pre the Tile must not have State= OCCUPIED.
     * @post Tile's State has changed.
     */
    public void setLake() {
        this.state = State.LAKE;
    }

    /**
     * Returns the State of the Tile.
     *
     * @return Returns the State of the Tile.
     */
    public State getState() {
        return this.state;
    }

    /**
     * Changes the State to newstate.
     *
     * @pre The tile must not have state LAKE.
     * @post Tile's State has changed to newstate.
     */
    public void setState(State newstate) {
        this.state = newstate;
    }

    /**
     * Returns the piece of the Tile.
     * @return Returns the piece of the Tile.
     */
    public Piece getCurrentPiece() {
        try {
            RuntimeException EmptyTile = new RuntimeException("The tile does not have a piece");
            if (this.state == State.UNOCCUPIED || this.state == State.LAKE) {
                throw EmptyTile;
            }
            return this.currentPiece;

        } catch (RuntimeException ignored) {
        }
        ;
        return null;
    }
}