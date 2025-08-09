package pieces;

import ir.sharif.math.bp02_1.hex_chess.graphics.models.StringColor;
import ir.sharif.math.bp02_1.hex_chess.util.PieceName;
import main.*;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public abstract class Piece {
    // Defining some variables
    protected boolean canCheck;
    protected final boolean isWhite;
    protected int row;
    protected char col;
    protected String name;
    protected final Color color;


    public Piece(int row, char col, Color color) {
        // Initializing variables
        this.isWhite = color.equals(Color.WHITE);
        this.row = row;
        this.col = col;
        this.color = color;
        this.canCheck = false;
    }
    // This abstract function returns each piece's valid moves as Maps from Strings to Integers
    abstract public ArrayList<HashMap<String, Integer>> validMoves();
    // This function is responsible for moving the pieces
    public void move(int row, char col) {
        if (isValidMove(row, col)) {
            if (Main.game.findInCell(row, col) != null) {
                StringColor removed = new StringColor(Main.game.findInCell(row, col).getName(), Main.game.findInCell(row, col).getColor());
                Main.game.getRemovedPieces().add(removed);
                StringColor[] tmp = new StringColor[Main.game.getRemovedPieces().size()];
                for (int i = 0; i < tmp.length; i++) {
                    tmp[i] = Main.game.getRemovedPieces().get(i);
                }
                Main.application.setRemovedPieces(tmp);
                Main.game.getPieces().remove(Main.game.findInCell(row, col));
            }
            Main.application.setCellProperties(getRow(), getCol(), null, null, null);
            Main.application.setCellProperties(row, col, getName(), null, getColor());
            this.row = row;
            this.col = col;
            Main.game.setWhiteToMove(!Main.game.isWhiteToMove());
            Main.game.message();
            Main.game.addTime(isWhite);
            Main.game.updateCheck();
            Main.game.endGame();
            Main.listener.onSave(Main.file);
            if (Main.game.singlePlayer && !Main.game.isWhiteToMove()) {
                Main.game.aiMove();
            }
        }
    }
    // This function converts each cell's properties to another format
    public HashMap<String, Integer> convertIndex(int row, char col) {
        int col2 = Game.chars.get(col);
        int row2;
        if (col2 <= 6) {
            row2 = row;
        } else {
            row2 = row + col2 - 6;
        }
        HashMap<String, Integer> output = new HashMap<>();
        output.put("row", row2);
        output.put("col", col2);
        return output;
    }
    // This function reverses the cell properties
    public HashMap<String, Integer> revertIndex(HashMap<String, Integer> a) {
        HashMap<String, Integer> b = new HashMap<>();
        if (a.get("col") > 6) {
            b.put("row", a.get("row") - a.get("col") + 6);
        } else {
            b.put("row", a.get("row"));
        }
        if (a.get("col") == 10){
            b.put("col", (int) 'k');
        } else if (a.get("col") == 11) {
            b.put("col", (int) 'l');
        } else if (a.get("col") > 11){
            b.put("col", (int) 'o');
        } else {
            b.put("col", a.get("col") + 96);
        }
        return b;
    }
    // This function checks if a move results in a check or not
    public boolean willBeChecked(HashMap<String, Integer> move){
         for (Piece piece : Main.game.getPieces()){
            piece.setCanCheck(false);
        }
        int prevRow = this.row;
        char prevCol = this.col;
        setRow(move.get("row"));
        setCol((char) move.get("col").intValue());
        for (Piece piece : Main.game.getPieces()){
            if (!(piece.getRow() == this.getRow() && piece.getCol() == this.getCol()) && piece.isWhite() != this.isWhite()){
                piece.validMoves();
                if (piece.canCheck()){
                    setRow(prevRow);
                    setCol(prevCol);
                    piece.setCanCheck(false);
                    return true;
                }
            }
        }
        setRow(prevRow);
        setCol(prevCol);
        return false;
    }
    // This function checks if a move is valid
    public boolean isValidMove(int row, char col) {
        for (HashMap<String, Integer> move : validMoves()) {
            if ((row == move.get("row") && col == (char) move.get("col").intValue()) && !willBeChecked(move)) {
                return true;
            }
        }
        return false;
    }

    // This function checks if there sits a king in the given cell or not
    public boolean kingInCell (HashMap<String, Integer> move){
        for (Piece piece : Main.game.getPieces()){
            if (piece.getRow() == move.get("row") && piece.getCol() == (char) move.get("col").intValue() && piece instanceof King && this.isWhite() != piece.isWhite()){
                return true;
            }
        }
        return false;
    }
    // Some getters and setters
    public boolean canCheck() {
        return canCheck;
    }

    public void setCanCheck(boolean canCheck) {
        this.canCheck = canCheck;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public char getCol() {
        return col;
    }

    public void setCol(char col) {
        this.col = col;
    }

    public String getName() {
        return name;
    }

    public Color getColor() {
        return color;
    }

    public boolean isWhite() {
        return isWhite;
    }
}
