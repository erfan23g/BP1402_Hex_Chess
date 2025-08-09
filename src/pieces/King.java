package pieces;


import ir.sharif.math.bp02_1.hex_chess.util.PieceName;
import main.Game;
import main.Main;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class King extends Piece {
    public King(int row, char col, Color color) {
        super(row, col, color);
        if (color.equals(Color.white)){
            name = PieceName.WHITE_KING;
        } else {
            name = PieceName.BLACK_KING;
        }
    }

    @Override
    public ArrayList<HashMap<String, Integer>> validMoves() {
        ArrayList<HashMap<String, Integer>> output = new ArrayList<>();
        String m;

        int newRow = convertIndex(row, col).get("row");
        int newCol = convertIndex(row, col).get("col");










        // part 1
        HashMap<String, Integer> a1 = new HashMap<>();
        a1.put("row", newRow - 1);
        a1.put("col", newCol - 1);
        m = (char) revertIndex(a1).get("col").intValue() + "" + revertIndex(a1).get("row");
        if (Game.cells2.contains(m)){
            output.add(revertIndex(a1));
        }
        HashMap<String, Integer> a2 = new HashMap<>();
        a2.put("row", newRow - 1);
        a2.put("col", newCol);
        m = (char) revertIndex(a2).get("col").intValue() + "" + revertIndex(a2).get("row");
        if (Game.cells2.contains(m)){
            output.add(revertIndex(a2));
        }
        HashMap<String, Integer> a3 = new HashMap<>();
        a3.put("row", newRow);
        a3.put("col", newCol - 1);
        m = (char) revertIndex(a3).get("col").intValue() + "" + revertIndex(a3).get("row");
        if (Game.cells2.contains(m)){
            output.add(revertIndex(a3));
        }
        HashMap<String, Integer> a4 = new HashMap<>();
        a4.put("row", newRow);
        a4.put("col", newCol + 1);
        m = (char) revertIndex(a4).get("col").intValue() + "" + revertIndex(a4).get("row");
        if (Game.cells2.contains(m)){
            output.add(revertIndex(a4));
        }
        HashMap<String, Integer> a5 = new HashMap<>();
        a5.put("row", newRow + 1);
        a5.put("col", newCol + 1);
        m = (char) revertIndex(a5).get("col").intValue() + "" + revertIndex(a5).get("row");
        if (Game.cells2.contains(m)){
            output.add(revertIndex(a5));
        }
        HashMap<String, Integer> a6 = new HashMap<>();
        a6.put("row", newRow + 1);
        a6.put("col", newCol);
        m = (char) revertIndex(a6).get("col").intValue() + "" + revertIndex(a6).get("row");
        if (Game.cells2.contains(m)){
            output.add(revertIndex(a6));
        }

        // part 2
        HashMap<String, Integer> b1 = new HashMap<>();
        b1.put("row", newRow + 1);
        b1.put("col", newCol - 1);
        m = (char) revertIndex(b1).get("col").intValue() + "" + revertIndex(b1).get("row");
        if (Game.cells2.contains(m)){
            output.add(revertIndex(b1));
        }
        HashMap<String, Integer> b2 = new HashMap<>();
        b2.put("row", newRow - 1);
        b2.put("col", newCol - 2);
        m = (char) revertIndex(b2).get("col").intValue() + "" + revertIndex(b2).get("row");
        if (Game.cells2.contains(m)){
            output.add(revertIndex(b2));
        }
        HashMap<String, Integer> b3 = new HashMap<>();
        b3.put("row", newRow - 2);
        b3.put("col", newCol - 1);
        m = (char) revertIndex(b3).get("col").intValue() + "" + revertIndex(b3).get("row");
        if (Game.cells2.contains(m)){
            output.add(revertIndex(b3));
        }
        HashMap<String, Integer> b4 = new HashMap<>();
        b4.put("row", newRow - 1);
        b4.put("col", newCol + 1);
        m = (char) revertIndex(b4).get("col").intValue() + "" + revertIndex(b4).get("row");
        if (Game.cells2.contains(m)){
            output.add(revertIndex(b4));
        }
        HashMap<String, Integer> b5 = new HashMap<>();
        b5.put("row", newRow + 1);
        b5.put("col", newCol + 2);
        m = (char) revertIndex(b5).get("col").intValue() + "" + revertIndex(b5).get("row");
        if (Game.cells2.contains(m)){
            output.add(revertIndex(b5));
        }
        HashMap<String, Integer> b6 = new HashMap<>();
        b6.put("row", newRow + 2);
        b6.put("col", newCol + 1);
        m = (char) revertIndex(b6).get("col").intValue() + "" + revertIndex(b6).get("row");
        if (Game.cells2.contains(m)){
            output.add(revertIndex(b6));
        }



        ArrayList<HashMap<String, Integer>> toRemove = new ArrayList<>();
        for (HashMap<String, Integer> move : output){
            Piece tmp = Main.game.findInCell(move.get("row"), (char) move.get("col").intValue());
            if (tmp != null && (tmp.isWhite() == this.isWhite() || tmp instanceof King)){
                toRemove.add(move);
            }
            if (kingInCell(move)){
                this.canCheck = true;
            }
        }
        output.removeAll(toRemove);
        return output;
    }

}
