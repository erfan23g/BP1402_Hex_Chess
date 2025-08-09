package main;

import ir.sharif.math.bp02_1.hex_chess.graphics.models.StringColor;
import ir.sharif.math.bp02_1.hex_chess.util.PieceName;

import java.awt.*;
import java.io.*;
import java.io.IOException;
import java.util.*;
import java.util.List;

import pieces.*;

public class Game {
    // Storing the properties of each cell in a list
    public final static String[] cells = {"a1", "a2", "a3", "a4", "a5", "a6", "b1", "b2", "b3", "b4", "b5", "b6", "b7", "c1", "c2", "c3", "c4", "c5", "c6", "c7", "c8", "d1", "d2", "d3", "d4", "d5", "d6", "d7", "d8", "d9", "e1", "e2", "e3", "e4", "e5", "e6", "e7", "e8", "e9", "e10", "f1", "f2", "f3", "f4", "f5", "f6", "f7", "f8", "f9", "f10", "f11", "g1", "g2", "g3", "g4", "g5", "g6", "g7", "g8", "g9", "g10", "h1", "h2", "h3", "h4", "h5", "h6", "h7", "h8", "h9", "i1", "i2", "i3", "i4", "i5", "i6", "i7", "i8", "k1", "k2", "k3", "k4", "k5", "k6", "k7", "l1", "l2", "l3", "l4", "l5", "l6"};
    public final static List<String> cells2 = Arrays.asList(cells);
    // Storing the properties of the cells in which white pawns promote in a list
    public final static List<String> whitePromotionCells = List.of(
            "a6", "b7", "c8", "d9", "e10", "f11", "g10", "h9", "i8", "k7", "l6"
    );
    // Marking each column with a number
    public static Map<Character, Integer> chars = Map.ofEntries(
            Map.entry('a', 1),
            Map.entry('b', 2),
            Map.entry('c', 3),
            Map.entry('d', 4),
            Map.entry('e', 5),
            Map.entry('f', 6),
            Map.entry('g', 7),
            Map.entry('h', 8),
            Map.entry('i', 9),
            Map.entry('k', 10),
            Map.entry('l', 11)
    );
    // Defining variables to keep the game status
    private boolean isWhiteToMove;
    private final ArrayList<Piece> pieces;
    private final ArrayList<StringColor> removedPieces;
    private int blueRow;
    private char blueCol;
    private boolean check;
    private int whiteTime;
    private int blackTime;
    private int met;
    public final boolean singlePlayer;


    // This constructor is used when a new game is created
    public Game(int time, int met, boolean singlePlayer) {
        // Initializing variables
        this.singlePlayer = singlePlayer;
        this.whiteTime = time;
        this.blackTime = time;
        this.met = met;
        check = false;
        Main.application.setMessage("White's Turn");
        removedPieces = new ArrayList<>();
        blueRow = 0;
        blueCol = 'z';
        isWhiteToMove = true;
        pieces = new ArrayList<>();
        // Adding pawns to the board
        char left = 'b', right = 'k';
        for (int i = 1; i <= 5; i++, left++, right--) {
            Main.application.setCellProperties(i, left, PieceName.WHITE_PAWN, null, Color.WHITE);
            pieces.add(new Pawn(i, left, Color.WHITE));
            if (right != 'f'){
                Main.application.setCellProperties(i, right, PieceName.WHITE_PAWN, null, Color.WHITE);
                pieces.add(new Pawn(i, right, Color.WHITE));
            }
            Main.application.setCellProperties(7, left, PieceName.BLACK_PAWN, null, Color.BLACK);
            pieces.add(new Pawn(7, left, Color.BLACK));
            if (right != 'f'){
                Main.application.setCellProperties(7, right, PieceName.BLACK_PAWN, null, Color.BLACK);
                pieces.add(new Pawn(7, right, Color.BLACK));
            }
            if (right == 'k') {
                right--;
            }
        }

        

        // Adding rocks to the board
        Main.application.setCellProperties(1, 'c', PieceName.WHITE_ROCK, null, Color.WHITE);
        pieces.add(new Rock(1, 'c', Color.WHITE));
        Main.application.setCellProperties(1, 'i', PieceName.WHITE_ROCK, null, Color.WHITE);
        pieces.add(new Rock(1, 'i', Color.WHITE));
        Main.application.setCellProperties(8, 'c', PieceName.BLACK_ROCK, null, Color.BLACK);
        pieces.add(new Rock(8, 'c', Color.BLACK));
        Main.application.setCellProperties(8, 'i', PieceName.BLACK_ROCK, null, Color.BLACK);
        pieces.add(new Rock(8, 'i', Color.BLACK));
        // Adding knights to the board
        Main.application.setCellProperties(1, 'd', PieceName.WHITE_KNIGHT, null, Color.WHITE);
        pieces.add(new Knight(1, 'd', Color.WHITE));
        Main.application.setCellProperties(1, 'h', PieceName.WHITE_KNIGHT, null, Color.WHITE);
        pieces.add(new Knight(1, 'h', Color.WHITE));
        Main.application.setCellProperties(9, 'd', PieceName.BLACK_KNIGHT, null, Color.BLACK);
        pieces.add(new Knight(9, 'd', Color.BLACK));
        Main.application.setCellProperties(9, 'h', PieceName.BLACK_KNIGHT, null, Color.BLACK);
        pieces.add(new Knight(9, 'h', Color.BLACK));
        // Adding queens to the board
        Main.application.setCellProperties(1, 'e', PieceName.WHITE_QUEEN, null, Color.WHITE);
        pieces.add(new Queen(1, 'e', Color.WHITE));
        Main.application.setCellProperties(10, 'e', PieceName.BLACK_QUEEN, null, Color.BLACK);
        pieces.add(new Queen(10, 'e', Color.BLACK));
        // Adding kings to the board
        Main.application.setCellProperties(1, 'g', PieceName.WHITE_KING, null, Color.WHITE);
        pieces.add(new King(1, 'g', Color.WHITE));
        Main.application.setCellProperties(10, 'g', PieceName.BLACK_KING, null, Color.BLACK);
        pieces.add(new King(10, 'g', Color.BLACK));
        // Adding bishops to the board
        for (int i = 1; i <= 3; i++) {
            Main.application.setCellProperties(i, 'f', PieceName.WHITE_BISHOP, null, Color.WHITE);
            pieces.add(new Bishop(i, 'f', Color.WHITE));
            Main.application.setCellProperties(12 - i, 'f', PieceName.BLACK_BISHOP, null, Color.BLACK);
            pieces.add(new Bishop(12 - i, 'f', Color.BLACK));
        }

    }

    // This constructor is used when a game is loaded from a saved file

    public Game (boolean isWhiteToMove, boolean check, ArrayList<Piece> pieces, ArrayList<StringColor> removedPieces, int whiteTime, int blackTime, int met){
        //TODO fix
        this.singlePlayer = false;
        this.isWhiteToMove = isWhiteToMove;
        this.check = check;
        this.blueRow = 0;
        this.blueCol = 'z';
        this.pieces = pieces;
        this.removedPieces = removedPieces;
        message();
        this.whiteTime = whiteTime;
        this.blackTime = blackTime;
        this.met = met;
    }

    // This function returns the piece that is located in the given cell
    public Piece findInCell(int row, char col){
        for (Piece piece : pieces){
            if (piece.getRow() == row && piece.getCol() == col){
                return piece;
            }
        }
        return null;
    }

    // This function sets show's in the screen whose turn is it
    public void message(){
        if (isWhiteToMove()){
            Main.application.setMessage("White's Turn");
        } else {
            Main.application.setMessage("Black's Turn");
        }
    }


    // This function determines whether or not a player is checked
    public void updateCheck() {
        for (Piece piece : Main.game.getPieces()){
            piece.setCanCheck(false);
        }
        for (Piece piece : pieces){
            if (piece.isWhite() != this.isWhiteToMove){
                piece.validMoves();
                if (piece.canCheck()){
                    this.check = true;
                    piece.setCanCheck(false);
                }
            }
        }
    }
    // This function checks if the game has ended
    public void endGame(){
        for (Piece piece : pieces){
            if (piece.isWhite() == this.isWhiteToMove && !piece.validMoves().isEmpty()){
                return;
            }
        }
        if (this.check){
            if (isWhiteToMove){
                Main.application.showMessagePopup("Black Won");
            } else {
                Main.application.showMessagePopup("White Won");
            }
        } else {
            Main.application.showMessagePopup("Pot");
        }
        Main.listener.onNewGame();
    }
    // This function is called once every 100 milliseconds to keep track of each player's time
    public void time(){
        if (isWhiteToMove){
            whiteTime-= 100;
            if (whiteTime == 0){
                Main.application.showMessagePopup("Black Won");
                Main.listener.onNewGame();
            }
        }
        else {
            blackTime-= 100;
            if (blackTime == 0) {
                Main.application.showMessagePopup("White Won");
                Main.listener.onNewGame();
            }
        }
        int minute, second;
        minute = whiteTime / 60000;
        second = whiteTime % 60000 / 1000;
        Main.application.setTime(true, (minute < 10 ? "0" : "") + minute + ":" + (second < 10 ? "0" : "") + second);
        minute = blackTime / 60000;
        second = blackTime % 60000 / 1000;
        Main.application.setTime(false, (minute < 10 ? "0" : "") + minute + ":" + (second < 10 ? "0" : "") + second);
        Main.listener.onSave(Main.file);
    }
    // This function adds a specific amount of time to each player's time after every move
    public void addTime(boolean isWhite){
        if (isWhite){
            whiteTime += met;
        } else {
            blackTime += met;
        }
    }

    public void aiMove(){
        
    }

    // Some getters and setters
    public boolean isCheck() {
        return check;
    }

    public void setCheck(boolean check) {
        this.check = check;
    }

    public boolean isWhiteToMove() {
        return isWhiteToMove;
    }

    public void setWhiteToMove(boolean whiteToMove) {
        isWhiteToMove = whiteToMove;
    }

    public int getBlueRow() {
        return blueRow;
    }

    public void setBlueRow(int blueRow) {
        this.blueRow = blueRow;
    }

    public char getBlueCol() {
        return blueCol;
    }

    public void setBlueCol(char blueCol) {
        this.blueCol = blueCol;
    }

    public ArrayList<Piece> getPieces() {
        return pieces;
    }

    public ArrayList<StringColor> getRemovedPieces() {
        return removedPieces;
    }

    public int getWhiteTime() {
        return whiteTime;
    }

    public void setWhiteTime(int whiteTime) {
        this.whiteTime = whiteTime;
    }

    public int getBlackTime() {
        return blackTime;
    }

    public void setBlackTime(int blackTime) {
        this.blackTime = blackTime;
    }

    public int getMet() {
        return met;
    }

    public void setMet(int met) {
        this.met = met;
    }
}
