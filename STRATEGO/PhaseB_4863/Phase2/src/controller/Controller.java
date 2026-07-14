package controller;


import model.Board.Board;
import model.Board.State;
import model.Piece.*;
import model.Player.Player;
import model.Team;
import view.VisualBoard;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.IOException;

import static view.VisualBoard.piecename;

/**
 * Contains the methods needed for
 * the Controller of the game
 * @version 1.0
 * @author IOANNIS GONIANAKIS
 */
public class Controller
{
    Board DataBoard;
    VisualBoard theView;
    //popUp options;
    Player playerf, playeri;
    int turn, TurnCount;
    boolean GameOver,  isPieceSelected =false, RedFlagCaptured = false, BlueFlagCaptured= false;
    VisualBoard.PieceButton selectedButton;
    /**
     * <b>constructor</b>: Constructs a new controller for the game.
     * @param firstBoard The Model for the board.
     * @param firstVisualBoard the View for the board.
     */
    public Controller(Board firstBoard, VisualBoard firstVisualBoard) throws IOException, InterruptedException {
        this.DataBoard = firstBoard;
        this.theView = firstVisualBoard;

        playerf = new Player("PLAYER 2", Team.FIRE);
        playeri = new Player("PLAYER 1", Team.ICE);
        StartGame();
    }


    /**
     * Starts the game.
     */
    public void StartGame(){
        createButtons();
        this.TurnCount =1;
        this.GameOver = false;
        this.theView.getGui().setData(playeri, this.TurnCount);

    }

    /**
     * Generates the Buttons/pieces for the View based on the dataBoard
     */
    public void createButtons(){
        for (int i = 0; i < 8; i++){
            for (int j = 0; j < 10; j++){
                this.DataBoard.getTile(i, j);
                if (this.DataBoard.getTile(i, j).getState() == State.OCCUPIED) {
                    PieceButtonListener cl = new PieceButtonListener();
                    this.theView.setPieceButton(this.DataBoard.getTile(i, j).getCurrentPiece(), i, j, cl);

                }else if (this.DataBoard.getTile(i, j).getState() == State.UNOCCUPIED){
                    PieceButtonListener cl = new PieceButtonListener();
                    this.theView.setEmptyPieceButton(i, j, cl);

                } else if (this.DataBoard.getTile(i, j).getState() == State.LAKE) {
                    this.theView.setLakeButton(i, j);
                }
            }
        }
        this.theView.addPanelOnFrame();
    }

    /**
     * An Implementation of the MouseListen for the button Pieces.
     * Updates the games based on the Buttons pressed on the GUI
     */
    private class PieceButtonListener implements MouseListener {
        @Override
        public void mouseClicked(MouseEvent e) {

            VisualBoard.PieceButton destinationbutton = ((VisualBoard.PieceButton) e.getSource());

            if (isPieceSelected && !destinationbutton.equals(selectedButton)) { // move/attack other buttons

                if (destinationbutton.isAvailable()) {

                    Result result = DataBoard.MoveTile(selectedButton.getRow(), selectedButton.getCol(),
                            destinationbutton.getRow(), destinationbutton.getCol());

                    if (result == Result.WIN) {
                        if (theView.isIcePlayer()){
                            playeri.setTotalAttacks(playeri.getTotalAttacks()+1);
                        }else {
                            playerf.setTotalAttacks(playeri.getTotalAttacks()+1);
                        }
                        if (theView.isIcePlayer()){
                            playeri.setSuccessfulattacks(playeri.getSuccessfulattacks()+1);
                        }else {
                            playerf.setSuccessfulattacks(playeri.getSuccessfulattacks()+1);
                        }
                            //move to empty tile
                        destinationbutton.setIcon(selectedButton.getIcon());
                        destinationbutton.setimageBack(selectedButton.getimageBack());
                        destinationbutton.setName(piecename);
                        selectedButton.setIcon(null);
                        selectedButton.setimageBack(null);
                        selectedButton.setBorder(BorderFactory.createLineBorder(Color.black));
                        selectedButton.setName(null);
                        selectedButton = destinationbutton;

                    } else if (result == Result.LOSS) {
                        if (theView.isIcePlayer()){
                            playeri.setTotalAttacks(playeri.getTotalAttacks()+1);
                        }else {
                            playerf.setTotalAttacks(playeri.getTotalAttacks()+1);
                        }
                        //remove piece from original position
                        selectedButton.setIcon(null);
                        selectedButton.setimageBack(null);
                        selectedButton.setBorder(BorderFactory.createLineBorder(Color.black));
                        selectedButton.setName(null);
                    } else if (result == Result.DRAW) {
                        if (theView.isIcePlayer()){
                            playeri.setTotalAttacks(playeri.getTotalAttacks()+1);
                        }else {
                            playerf.setTotalAttacks(playeri.getTotalAttacks()+1);
                        }
                        //remove both pieces
                        selectedButton.setIcon(null);
                        selectedButton.setimageBack(null);
                        selectedButton.setBorder(BorderFactory.createLineBorder(Color.black));
                        selectedButton.setName(null);

                        destinationbutton.setIcon(null);
                        destinationbutton.setimageBack(null);
                        destinationbutton.setBorder(BorderFactory.createLineBorder(Color.black));
                        destinationbutton.setName(null);
                    } else {//result == null
                        destinationbutton.setIcon(selectedButton.getIcon());
                        destinationbutton.setimageBack(selectedButton.getimageBack());
                        destinationbutton.setName(piecename);

                        selectedButton.setimageBack(null);
                        selectedButton.setIcon(null);
                        selectedButton.setBorder(BorderFactory.createLineBorder(Color.black));
                        selectedButton.setName(null);
                        selectedButton = destinationbutton;
                    }
                    EndTurn();

                }else {
                    System.out.println("This is not an available position.");
                }
                //if a pieceButton hasn't been selected and the destinationbutton is not an empty tile
            } else if (!isPieceSelected && destinationbutton.getName() != null) {

                // if that piece is Immovable piece or belongs to opponent
                Piece destinationPiece = DataBoard.getTile(destinationbutton.getRow(), destinationbutton.getCol()).getCurrentPiece();
                if (destinationPiece instanceof ImmovablePiece ||
                        (theView.isIcePlayer() && destinationPiece.getTeam() != Team.ICE) ||
                        (!theView.isIcePlayer() && destinationPiece.getTeam() == Team.ICE)){

                    isPieceSelected = false;
                    System.out.println("you cant move this piece");

                }else {//if the piece is selectable select it

                    isPieceSelected = true;
                    selectedButton = destinationbutton;
                    destinationbutton.setBorder(BorderFactory.createLineBorder(Color.YELLOW, 3));
                    boolean isScout = (DataBoard.getTile(selectedButton.getRow(), selectedButton.getCol()).getCurrentPiece() instanceof Scout);
                    //if there are no available moves for the selected piece restart the process
                    boolean ismovable = highlightAvailableMoves(isScout);
                    if (!ismovable){
                        destinationbutton.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                        isPieceSelected =false;
                        System.out.println("There are no available moves for this piece, select another piece");
                    }
                }
            } else { // if already selected or not selected at all
                if (isPieceSelected) {
                    System.out.println("Already Selected");
                } else {
                    System.out.println("Not selected");
                }
            }
        }

        /**
         * Highlights the available board Tiles for the selected button to move.
         * Returns true if it has available moves, false otherwise.
         * @param isScout not implemented
         * @return bool
         */
        public boolean highlightAvailableMoves(boolean isScout){
            //if we cant move this piece return false
            if (!DataBoard.hasAvailableMoves(selectedButton.getRow(), selectedButton.getCol()))
                return false;
            if (!isScout) {

                if (DataBoard.checkLeft(selectedButton.getRow(), selectedButton.getCol()))
                    theView.HighlightButton(selectedButton.getRow(), selectedButton.getCol() - 1);

                if (DataBoard.checkRight(selectedButton.getRow(), selectedButton.getCol()))
                    theView.HighlightButton(selectedButton.getRow(), selectedButton.getCol() + 1);

                if (DataBoard.checkUp(selectedButton.getRow(), selectedButton.getCol()))
                    theView.HighlightButton(selectedButton.getRow() - 1, selectedButton.getCol());

                if (DataBoard.checkDown(selectedButton.getRow(), selectedButton.getCol()))
                    theView.HighlightButton(selectedButton.getRow() + 1, selectedButton.getCol());

            } else {// not solved
                if (DataBoard.checkLeft(selectedButton.getRow(), selectedButton.getCol()))
                    theView.HighlightButton(selectedButton.getRow(), selectedButton.getCol() - 1);

                if (DataBoard.checkRight(selectedButton.getRow(), selectedButton.getCol()))
                    theView.HighlightButton(selectedButton.getRow(), selectedButton.getCol() + 1);

                if (DataBoard.checkUp(selectedButton.getRow(), selectedButton.getCol()))
                    theView.HighlightButton(selectedButton.getRow() - 1, selectedButton.getCol());

                if (DataBoard.checkDown(selectedButton.getRow(), selectedButton.getCol()))
                    theView.HighlightButton(selectedButton.getRow() + 1, selectedButton.getCol());
                /*
                for(int i = selectedButton.getCol(); i > 0;){
                    if (DataBoard.checkLeft(selectedButton.getRow(), i)) {
                        i--;
                        theView.HighlightButton(selectedButton.getRow(), i);
                    }
                }
                for(int i = selectedButton.getCol(); i < 10;){
                    if (DataBoard.checkRight(selectedButton.getRow(), i)) {
                        i++;
                        theView.HighlightButton(selectedButton.getRow(), i);
                    }
                }
                for(int i = selectedButton.getRow(); i > 0;){
                    if (DataBoard.checkUp(i, selectedButton.getCol())) {
                        i--;
                        theView.HighlightButton(i, selectedButton.getCol());
                    }
                }
                for(int i = selectedButton.getRow(); i < 8;){
                    if (DataBoard.checkUp(i, selectedButton.getCol())) {
                        i++;
                        theView.HighlightButton(i, selectedButton.getCol());
                    }
                }

                 */
                /*
                boolean available = DataBoard.checkLeft(selectedButton.getRow(), selectedButton.getCol());
                while(available){
                    theView.HighlightButton(selectedButton.getRow(), selectedButton.getCol() - 1);
                    available = DataBoard.checkLeft(selectedButton.getRow(), selectedButton.getCol() - 1);
                }
                available = DataBoard.checkRight(selectedButton.getRow(), selectedButton.getCol());
                while(available){
                    theView.HighlightButton(selectedButton.getRow(), selectedButton.getCol() + 1);
                    available = DataBoard.checkRight(selectedButton.getRow(), selectedButton.getCol() + 1);
                }
                available = DataBoard.checkUp(selectedButton.getRow(), selectedButton.getCol());
                while(available){
                    theView.HighlightButton(selectedButton.getRow() - 1, selectedButton.getCol());
                    available = DataBoard.checkUp(selectedButton.getRow() - 1, selectedButton.getCol());
                }
                available = DataBoard.checkDown(selectedButton.getRow(), selectedButton.getCol());
                while(available){
                    theView.HighlightButton(selectedButton.getRow() + 1, selectedButton.getCol());
                    available = DataBoard.checkDown(selectedButton.getRow() + 1, selectedButton.getCol());

               */
            }
            return true;
        }

        @Override
        public void mousePressed(MouseEvent e) {
        }

        @Override
        public void mouseReleased(MouseEvent e) {
        }

        @Override
        public void mouseEntered(MouseEvent e) {
        }

        @Override
        public void mouseExited(MouseEvent e) {
        }
    }


    /**
     * if the game is over stops the game or updates the game and continues.
     */
    public void EndTurn(){
        if(isGameOver()){
            if (DataBoard.isFlagCaptured()){
                if (DataBoard.getCapturedFlag() == Team.ICE){
                    System.out.println("Volcandria army won buy capturing the enemy flag.");
                    System.out.println("Total turns " + TurnCount);
                }else {
                    System.out.println("Everwinter army won buy capturing the enemy flag.");
                    System.out.println("Total turns " + TurnCount);
                }
            }else if (theView.isIcePlayer()){
                System.out.println("Everwinter army has no available moves.\nVolcandria army won.");
                System.out.println("Total turns " + TurnCount);
            }else {
                System.out.println("Volcandria army has no available moves.\nEverwinter army won.");
                System.out.println("Total turns " + TurnCount);
            }
            theView.dispose();
        }
        isPieceSelected = false;
        theView.changeActivePlayer();
        theView.removeHighlighters();
        this.TurnCount += 1;
        if (this.theView.isIcePlayer()){
            this.theView.getGui().setData(playeri, this.TurnCount);
        }else {
            this.theView.getGui().setData(playerf, this.TurnCount);
        }
    }
    /*
    public boolean isnotAlly(int row, int col){
        if (this.DataBoard.getTile(row, col).getCurrentPiece() == null) return true;
        return this.DataBoard.getTile(row, col).getCurrentPiece().getTeam() != this.DataBoard.getTile(selectedButton.getRow(), selectedButton.getCol()).getCurrentPiece().getTeam();
    }

     */
    /*
    public void setCapturedFlag(){
        if (theView.isIcePlayer()) RedFlagCaptured = true;
        else BlueFlagCaptured = true;
    }


     */
    /**
     * Checks if the game is over
     * @post the state of the game has returned.
     * @return True if the game has ended, false otherwise.
     */
    public boolean isGameOver(){
        if (DataBoard.isFlagCaptured()){
            return true;
        }
        // search for piece that can move
        if (theView.isIcePlayer()) return !DataBoard.checkForAvailableMoves(Team.ICE);
        else return !DataBoard.checkForAvailableMoves(Team.FIRE);
    }

}