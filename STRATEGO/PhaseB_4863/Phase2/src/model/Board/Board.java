package model.Board;
import model.Piece.*;
import model.Player.Army;
import model.Team;
import java.util.Random;

/**
 * This class creates the board tha the game will be played
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
public class Board
{
    private Tile [] [] newBoard;
    private Army newarmy;
    private Team capturedFlag;
    private boolean FlagCaptured= false;
    /**
     * <b>constructor</b>: Constructs a new instance of Board.
     */
    public Board(){
        this.newarmy = new Army();
        createEmptyBoard();
        setArmy();
        setLake();
    }

    /**
     * This method creates a 8x10 Board of empty Tiles
     * @post an empty Board is created.
     */
    public void createEmptyBoard()
    {
        newBoard = new Tile[8][10];

        for (int i = 0; i< 8; i++){

            for (int j = 0; j < 10; j++){

                Tile newtile = new Tile();
                newBoard[i][j] = newtile;

            }
        }
    }
    /**
     * This method sets the Pieces of parameter Army on the board
     * @post the pieces are placed on the board
     */
    public void setArmy()
    {
        setIceArmy();
        setFireArmy();
    }
    /**
     * This method sets the fire Pieces of parameter Army on the board.
     * @post the fire pieces are placed on the board.
     */
    public void setFireArmy(){
        for (int row = 5; row < 8; row++){
            for (int col = 0; col < 10; col++){

                this.newBoard[row][col].setCurrentPiece(getRandomPiece(Team.FIRE));
                //this.newBoard[row][col].setCurrentPiece(getCorrectPiece(newarmy.getPieces(), row, col));
            }
        }
    }


    /**
     * This method sets the ice Pieces of parameter Army on the board.
     * @post the ice pieces are placed on the board.
     */
    public void setIceArmy(){
        for (int row = 0; row < 3; row++){
            for (int col = 0; col < 10; col++){

                this.newBoard[row][col].setCurrentPiece(getRandomPiece(Team.ICE));
            }
        }
    }
    /**
     * This method sets the Lake tiles of the board
     * @post The newboard has Lake Tiles.
     */
    public void setLake(){
        this.newBoard[3][2].setLake();
        this.newBoard[3][3].setLake();
        this.newBoard[4][2].setLake();
        this.newBoard[4][3].setLake();
        this.newBoard[3][6].setLake();
        this.newBoard[3][7].setLake();
        this.newBoard[4][6].setLake();
        this.newBoard[4][7].setLake();

    }
    /**
     * This method returns the 2D baord of Tiles of the Board.
     * @post the newboard is returned.
     * @return Tile [][]
     */
    public Tile[][] getTiles(){
        return this.newBoard;
    }
    /**
     * Overides the toString method for the Board
     * @return a string representation of the Board.
     * @post the string representation of the board is returned.
     */
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();

        for (int i=0; i<8; i++){
            for (int j=0; j<10; j++){

                if (this.newBoard[i][j].getState() == State.OCCUPIED){;
                    s.append(this.newBoard[i][j].getCurrentPiece().getRank()).append(" ");

                }else if (this.newBoard[i][j].getState() == State.UNOCCUPIED){
                    s.append("0 ");

                }else if (this.newBoard[i][j].getState() == State.LAKE) {
                    s.append("-1 ");
                }
            }
            s.append("\n");
        }
        return s.toString();
    }


    /**
     * This method places a random piece of the chosen team on a specific tile of the board
     * @param team
     * @return  Piece
     * @post A piece is placed on the appropriate tile, and is removed from the available pieces.
     */
    private Piece getRandomPiece(Team team) {
        if (team == Team.FIRE){

            int piecesleft = this.newarmy.getFirePieces().size();

            for (int i = 0; i <piecesleft; i++){
                Random rand = new Random();
                int int_random_index = rand.nextInt(piecesleft);

                Piece temp = getArmy().getFirePiece(int_random_index);
                getArmy().getFirePieces().remove(int_random_index);
                return temp;
            }
        }else {
            int piecesleft = this.newarmy.getIcePieces().size();

            for (int i = 0; i <piecesleft; i++){
                Random rand = new Random();
                int int_random_index = rand.nextInt(piecesleft);

                Piece temp = getArmy().getIcePiece(int_random_index);
                getArmy().getIcePieces().remove(int_random_index);
                return temp;
            }
        }

        return null;
    }

    /**
     * This method returns true if the chosen piece has available moves
     * @param startrow
     * @param startcol
     * @return boolean
     *
     */
    public boolean hasAvailableMoves(int startrow, int startcol){
        //check left, right, up and down
        return this.checkLeft(startrow, startcol)
                || this.checkRight(startrow, startcol)
                || this.checkUp(startrow, startcol)
                || this.checkDown(startrow, startcol);
    }
    /**
     * This method returns true if the chosen piece has available left move.
     * @param startrow
     * @param startcol
     * @return boolean
     *
     */
    public boolean checkLeft(int startrow, int startcol){
        if (startcol == 0)return false;

        Tile lefttile = this.newBoard[startrow][startcol-1];

        if (lefttile.getState() == State.UNOCCUPIED){
            return true;
        }else return lefttile.getState() == State.OCCUPIED &&
                this.newBoard[startrow][startcol].getCurrentPiece().getTeam() != lefttile.getCurrentPiece().getTeam();
    }
    /**
     * This method returns true if the chosen piece has available right move.
     * @param startrow
     * @param startcol
     * @return boolean
     *
     */
    public boolean checkRight(int startrow, int startcol){
        if (startcol == 9)return false;

        Tile righttile = this.newBoard[startrow][startcol+1];

        if (righttile.getState() == State.UNOCCUPIED){
            return true;
        }else return righttile.getState() == State.OCCUPIED &&
                this.newBoard[startrow][startcol].getCurrentPiece().getTeam() != righttile.getCurrentPiece().getTeam();
    }
    /**
     * This method returns true if the chosen piece has available Up move.
     * @param startrow
     * @param startcol
     * @return boolean
     *
     */
    public boolean checkUp(int startrow, int startcol){
        if (startrow == 0)return false;

        Tile uptile = this.newBoard[startrow-1][startcol];

        if (uptile.getState() == State.UNOCCUPIED){
            return true;
        }else return uptile.getState() == State.OCCUPIED &&
                this.newBoard[startrow][startcol].getCurrentPiece().getTeam() != uptile.getCurrentPiece().getTeam();
    }

    /**
     * This method returns true if the chosen piece has available down move.
     * @param startrow
     * @param startcol
     * @return boolean
     *
     */
    public boolean checkDown(int startrow, int startcol){
        if (startrow == 7)return false;

        Tile downtile = this.newBoard[startrow+1][startcol];

        if (downtile.getState() == State.UNOCCUPIED){
            return true;
        }else return downtile.getState() == State.OCCUPIED &&
                this.newBoard[startrow][startcol].getCurrentPiece().getTeam() != downtile.getCurrentPiece().getTeam();
    }


    /**
     * This method moves the pieces on the board and returns the result of the move.
     * @param startrow
     * @param startcol
     * @param destrow
     * @param destcol
     * @return
     */
    public Result MoveTile(int startrow, int startcol, int destrow, int destcol){
        //already checked in PieceButtonListener
        if (this.newBoard[startrow][startcol].getCurrentPiece() instanceof ImmovablePiece) {
            System.out.println("I cant move");
        }
        else
        {
            if (this.newBoard [destrow][destcol].getState() == State.UNOCCUPIED){

                this.newBoard [destrow][destcol] = this.newBoard[startrow][startcol];
                this.newBoard [startrow][startcol] = new Tile();
                return null;
            } else if (this.newBoard [destrow][destcol].getState() == State.OCCUPIED) {
                //if enemy piece then attack
                if (this.newBoard [startrow][startcol].getCurrentPiece().getTeam() != this.newBoard [destrow][destcol].getCurrentPiece().getTeam() ){

                    Result result = this.newBoard [startrow][startcol].getCurrentPiece().attack(this.newBoard [destrow][destcol].getCurrentPiece());

                    if (result == Result.WIN){
                        if (this.newBoard [destrow][destcol].getCurrentPiece() instanceof Flag){//if a flag is captured
                            capturedFlag = this.newBoard [destrow][destcol].getCurrentPiece().getTeam();
                            FlagCaptured = true;
                        }
                        this.newBoard [destrow][destcol] = newBoard[startrow][startcol];
                        newBoard [startrow][startcol] = new Tile();
                        this.newarmy.removePiece(this.newBoard [destrow][destcol].getCurrentPiece());
                        return Result.WIN;
                    }else if (result == Result.LOSS){
                        newBoard [startrow][startcol] = new Tile();
                        return Result.LOSS;
                    } else if (result == Result.DRAW) {
                        newBoard [startrow][startcol] = new Tile();
                        this.newBoard [destrow][destcol] = new Tile();
                        return Result.DRAW;
                    }
                } else {// not enemy piece
                    System.out.println("cant move there");
                    return null;
                }
            }
        }
        return null;
    }


    /**
     * This method returns true if the given team has available moves on the board and else otherwise
     * @param team
     * @return
     */
    public boolean checkForAvailableMoves(Team team){
        for (int i = 0; i < 8; i++){
            for (int j = 0; j < 10; j++){
                if (this.newBoard[i][j].getState() == State.OCCUPIED){
                    if (this.newBoard[i][j].getCurrentPiece().getTeam() == team){
                        if (hasAvailableMoves(i,j)) return true;
                    }
                }
            }
        }
        return true;
    };

    /**
     * This method returns the tile on the given point
     * @param row
     * @param col
     * @return
     */
    public Tile getTile(int row, int col) {
        return this.newBoard[row][col];
    }

    /**
     * This method returns the army of the board.
     * @return Army
     * @post the army of the board is returned.
     */

    public Army getArmy(){
        return this.newarmy;
    }

    /**
     * This method returns the team of the captured flag
     * @return team
     */
    public Team getCapturedFlag() {
        return capturedFlag;
    }
    /**
     * This method returns true if a flag is captured, false otherwise
     * @return boolean
     */
    public boolean isFlagCaptured(){
        return this.FlagCaptured;
    }
}