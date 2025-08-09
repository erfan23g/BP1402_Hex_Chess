package pieces;


import ir.sharif.math.bp02_1.hex_chess.graphics.models.StringColor;
import ir.sharif.math.bp02_1.hex_chess.util.PieceName;
import main.Game;
import main.Main;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class Pawn extends Piece {
    // sRow and sCol store the starting properties of each pawn
    final int sRow;
    final char sCol;
    // This boolean is true when a pawn has just moved 2 cells ahead
    boolean enPassant;
    // This constructor is used when a new game is started
    public Pawn(int row, char col, Color color) {
        super(row, col, color);
        if (color.equals(Color.white)) {
            name = PieceName.WHITE_PAWN;
        } else {
            name = PieceName.BLACK_PAWN;
        }
        sRow = row;
        sCol = col;
        enPassant = false;
    }
    // This constructor is used a when a game is being loaded from a file
    public Pawn (int row, char col, Color color, boolean enPassant, int sRow, char sCol){
        super(row, col, color);
        if (color.equals(Color.white)) {
            name = PieceName.WHITE_PAWN;
        } else {
            name = PieceName.BLACK_PAWN;
        }
        this.sRow = row;
        this.sCol = col;
        this.enPassant = enPassant;
    }

    @Override
    public ArrayList<HashMap<String, Integer>> validMoves() {
        ArrayList<HashMap<String, Integer>> output = new ArrayList<>();
        // moving forward
        int u = isWhite ? (row + 1) : (row - 1);
        if (Main.game.findInCell(u, col) == null) {
            HashMap<String, Integer> a = new HashMap<>();
            a.put("row", u);
            a.put("col", (int) col);
            output.add(a);
            u = isWhite ? (row + 2) : (row - 2);
            if (row == sRow && col == sCol && Main.game.findInCell(u, col) == null) {
                HashMap<String, Integer> b = new HashMap<>();
                b.put("row", u);
                b.put("col", (int) col);
                output.add(b);
            }
        }

        int newRow = convertIndex(row, col).get("row");
        int newCol = convertIndex(row, col).get("col");
        String m;
        Piece tmp;
        // capturing
        HashMap<String, Integer> a1 = new HashMap<>();
        a1.put("row", newRow);
        a1.put("col", isWhite ? (newCol - 1) : (newCol + 1));
        m = (char) revertIndex(a1).get("col").intValue() + "" + revertIndex(a1).get("row");
        tmp = Main.game.findInCell(revertIndex(a1).get("row"), (char) revertIndex(a1).get("col").intValue());
        if (Game.cells2.contains(m) && tmp != null && tmp.isWhite() != this.isWhite()) {
            if (kingInCell(revertIndex(a1))){
                this.canCheck = true;
            } else {
                output.add(revertIndex(a1));
            }
        }
        HashMap<String, Integer> a2 = new HashMap<>();
        a2.put("row", isWhite ? (newRow + 1) : (newRow - 1));
        a2.put("col", isWhite ? (newCol + 1) : (newCol - 1));
        m = (char) revertIndex(a2).get("col").intValue() + "" + revertIndex(a2).get("row");
        tmp = Main.game.findInCell(revertIndex(a2).get("row"), (char) revertIndex(a2).get("col").intValue());
        if (Game.cells2.contains(m) && tmp != null && tmp.isWhite() != this.isWhite()) {
            if (kingInCell(revertIndex(a2))){
                this.canCheck = true;
            } else {
                output.add(revertIndex(a2));
            }
        }





        // en passant
        HashMap<String, Integer> b1 = new HashMap<>();
        b1.put("row", newRow);
        b1.put("col", isWhite ? (newCol + 1) : (newCol - 1));
        m = (char) revertIndex(b1).get("col").intValue() + "" + revertIndex(b1).get("row");
        tmp = Main.game.findInCell(revertIndex(b1).get("row"), (char) revertIndex(b1).get("col").intValue());
        if (Game.cells2.contains(m) && tmp != null && tmp.isWhite() != this.isWhite() && tmp instanceof Pawn && ((Pawn) tmp).enPassant) {
            HashMap<String, Integer> o = revertIndex(b1);
            o.put("row", isWhite ? o.get("row") + 1 : o.get("row") - 1);
            output.add(o);
        }
        HashMap<String, Integer> b2 = new HashMap<>();
        b2.put("row", isWhite ? (newRow - 1) : (newRow + 1));
        b2.put("col", isWhite ? (newCol - 1) : (newCol + 1));
        m = (char) revertIndex(b2).get("col").intValue() + "" + revertIndex(b2).get("row");
        tmp = Main.game.findInCell(revertIndex(b2).get("row"), (char) revertIndex(b2).get("col").intValue());
        if (Game.cells2.contains(m) && tmp != null && tmp.isWhite() != this.isWhite() && tmp instanceof Pawn && ((Pawn) tmp).enPassant) {
            HashMap<String, Integer> o = revertIndex(b2);
            o.put("row", isWhite ? o.get("row") + 1 : o.get("row") - 1);
            output.add(o);
        }

        return output;
    }
    public void move(int row, char col){
        int prevSize = Main.game.getPieces().size();
        int prevRow = this.row;
        int prevCol = this.col;
        super.move(row, col);
        // Checking if the pawn has reached its promotion zone
        if ((isWhite && Game.whitePromotionCells.contains(this.col + "" + this.row)) || (!isWhite && this.row == 1)){
            String promotion = Main.application.showPromotionPopup();
            if (promotion.equals("Knight")){
                Main.game.getPieces().add(new Knight(this.row, this.col, this.color));
                Main.application.setCellProperties(this.row, this.col, isWhite ? PieceName.WHITE_KNIGHT : PieceName.BLACK_KNIGHT, null, this.color);
            } else if (promotion.equals("Bishop")) {
                Main.game.getPieces().add(new Bishop(this.row, this.col, this.color));
                Main.application.setCellProperties(this.row, this.col, isWhite ? PieceName.WHITE_BISHOP : PieceName.BLACK_BISHOP, null, this.color);
            } else if (promotion.equals("Rook")) {
                Main.game.getPieces().add(new Rock(this.row, this.col, this.color));
                Main.application.setCellProperties(this.row, this.col, isWhite ? PieceName.WHITE_ROCK : PieceName.BLACK_ROCK, null, this.color);
            } else if (promotion.equals("Queen")) {
                Main.game.getPieces().add(new Queen(this.row, this.col, this.color));
                Main.application.setCellProperties(this.row, this.col, isWhite ? PieceName.WHITE_QUEEN : PieceName.BLACK_QUEEN, null, this.color);
            }
            Main.game.getPieces().remove(this);
        }
        // Checking if the pawn has moved 2 cells
        if (Math.abs(this.row - prevRow) == 2){
            enPassant = true;
        }
        if (this.col != prevCol && Main.game.getPieces().size() == prevSize){
            StringColor removed = new StringColor(Main.game.findInCell(isWhite ? this.row - 1 : this.row + 1, this.col).getName(), Main.game.findInCell(isWhite ? this.row - 1 : this.row + 1, this.col).getColor());
            Main.game.getRemovedPieces().add(removed);
            StringColor[] tmp = new StringColor[Main.game.getRemovedPieces().size()];
            for (int i = 0; i < tmp.length; i++) {
                tmp[i] = Main.game.getRemovedPieces().get(i);
            }
            Main.application.setRemovedPieces(tmp);
            Main.game.getPieces().remove(Main.game.findInCell(isWhite ? this.row - 1 : this.row + 1, this.col));
            Main.application.setCellProperties(isWhite ? this.row - 1 : this.row + 1, this.col, null, null, null);
        }
    }

    public boolean isEnPassant() {
        return enPassant;
    }

    public void setEnPassant(boolean enPassant) {
        this.enPassant = enPassant;
    }

    public int getsRow() {
        return sRow;
    }


    public char getsCol() {
        return sCol;
    }

}
