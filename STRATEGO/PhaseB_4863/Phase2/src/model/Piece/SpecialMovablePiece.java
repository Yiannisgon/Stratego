package model.Piece;
/**
 * This class extends the class MovablePiece
 * It is inherited by the Scout, Dwarf and Slayer classes
 * because of their special attacks or movements
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
public class SpecialMovablePiece extends MovablePiece implements Piece{
    @Override
    public Result attack(Piece defpiece) {
        return super.attack(defpiece);
    }
}
