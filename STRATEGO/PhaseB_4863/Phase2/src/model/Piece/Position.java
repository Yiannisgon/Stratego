package model.Piece;

/**
 * This class creates the position for the Pieces.
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
public class Position {
    int x, y;
    /**
     * <b>constructor</b>: Constructs a new instance of Position.
     * @pre the assigned coordinates (x,y) must be within the limits of the 8x10 board.
     * @param x the x coordinate.
     * @param y the y coordinate.
     */
    public Position(int x, int y){
        this.x = x;
        this.y = y;
    }
    /**
     * Returns the x coordinate of the position.
     * @post  x coordinate has been returned.
     * @return Returns x coordinate of the position.
     */
    public int getX() {
        return this.x;
    }
    /**
     * Returns the y coordinate of the position.
     * @post  y coordinate has been returned.
     * @return Returns y coordinate of the position.
     */
    public int getY() {
        return this.y;
    }
    /**
     * Replaces the x coordinate of the position with the given x.
     * @pre the x must be from 1 to 10
     * @post  position's x coodrdinate has changed.
     * @param x the x coordinate.
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Replaces the y coordinate of the position with the given y.
     * @pre the x must be from 1 to 8
     * @post  position's y coodrdinate has changed.
     * @param y the y coordinate.
     */
    public void setY(int y) {
        this.y = y;
    }

    @Override
    public String toString() {
        return "(" + x + "," +  y + ")";
    }

    public boolean equals(Position a) {
        return (this.getX() == a.getX() && this.getY() == a.getY());
    }
}
