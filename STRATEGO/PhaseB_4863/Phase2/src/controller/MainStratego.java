package controller;

import model.Board.Board;
import view.VisualBoard;

import java.io.IOException;

public class MainStratego {
    public static void main(String[] args) throws IOException, InterruptedException {
        Board theBoard = new Board();
        VisualBoard theView = new VisualBoard();
        Controller StrategoController = new Controller(theBoard, theView);
        theView.setVisible(true);
    }
}