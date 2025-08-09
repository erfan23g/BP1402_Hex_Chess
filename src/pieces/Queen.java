package pieces;


import ir.sharif.math.bp02_1.hex_chess.util.PieceName;
import main.Game;
import main.Main;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;

public class Queen extends Piece {
    public Queen(int row, char col, Color color) {
        super(row, col, color);
        if (color.equals(Color.white)){
            name = PieceName.WHITE_QUEEN;
        } else {
            name = PieceName.BLACK_QUEEN;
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
        while (Game.cells2.contains(m)){
            if (kingInCell(revertIndex(a1))){
                // TODO check
                this.canCheck = true;
                break;
            }
            Piece tmp = Main.game.findInCell(revertIndex(a1).get("row"), (char) revertIndex(a1).get("col").intValue());
            if (tmp != null && tmp.isWhite() == this.isWhite()){
                break;
            } else if (tmp != null && tmp.isWhite() != this.isWhite() && !(tmp instanceof King)) {
                output.add(revertIndex(a1));
                break;
            }
            output.add(revertIndex(a1));
            a1.put("row", a1.get("row") - 1);
            a1.put("col", a1.get("col") - 1);
            m = (char) revertIndex(a1).get("col").intValue() + "" + revertIndex(a1).get("row");
        }
        HashMap<String, Integer> a2 = new HashMap<>();
        a2.put("row", newRow - 1);
        a2.put("col", newCol);
        m = (char) revertIndex(a2).get("col").intValue() + "" + revertIndex(a2).get("row");
        while (Game.cells2.contains(m)){
            if (kingInCell(revertIndex(a2))){
                // TODO check
                this.canCheck = true;
                break;
            }
            Piece tmp = Main.game.findInCell(revertIndex(a2).get("row"), (char) revertIndex(a2).get("col").intValue());
            if (tmp != null && tmp.isWhite() == this.isWhite()){
                break;
            } else if (tmp != null && tmp.isWhite() != this.isWhite() && !(tmp instanceof King)) {
                output.add(revertIndex(a2));
                break;
            }
            output.add(revertIndex(a2));
            a2.put("row", a2.get("row") - 1);
            a2.put("col", a2.get("col"));
            m = (char) revertIndex(a2).get("col").intValue() + "" + revertIndex(a2).get("row");
        }
        HashMap<String, Integer> a3 = new HashMap<>();
        a3.put("row", newRow);
        a3.put("col", newCol - 1);
        m = (char) revertIndex(a3).get("col").intValue() + "" + revertIndex(a3).get("row");
        while (Game.cells2.contains(m)){
            if (kingInCell(revertIndex(a3))){
                // TODO check
                this.canCheck = true;
                break;
            }
            Piece tmp = Main.game.findInCell(revertIndex(a3).get("row"), (char) revertIndex(a3).get("col").intValue());
            if (tmp != null && tmp.isWhite() == this.isWhite()){
                break;
            } else if (tmp != null && tmp.isWhite() != this.isWhite() && !(tmp instanceof King)) {
                output.add(revertIndex(a3));
                break;
            }
            output.add(revertIndex(a3));
            a3.put("row", a3.get("row"));
            a3.put("col", a3.get("col") - 1);
            m = (char) revertIndex(a3).get("col").intValue() + "" + revertIndex(a3).get("row");
        }
        HashMap<String, Integer> a4 = new HashMap<>();
        a4.put("row", newRow);
        a4.put("col", newCol + 1);
        m = (char) revertIndex(a4).get("col").intValue() + "" + revertIndex(a4).get("row");
        while (Game.cells2.contains(m)){
            if (kingInCell(revertIndex(a4))){
                // TODO check
                this.canCheck = true;
                break;
            }
            Piece tmp = Main.game.findInCell(revertIndex(a4).get("row"), (char) revertIndex(a4).get("col").intValue());
            if (tmp != null && tmp.isWhite() == this.isWhite()){
                break;
            } else if (tmp != null && tmp.isWhite() != this.isWhite() && !(tmp instanceof King)) {
                output.add(revertIndex(a4));
                break;
            }
            output.add(revertIndex(a4));
            a4.put("row", a4.get("row"));
            a4.put("col", a4.get("col") + 1);
            m = (char) revertIndex(a4).get("col").intValue() + "" + revertIndex(a4).get("row");
        }
        HashMap<String, Integer> a5 = new HashMap<>();
        a5.put("row", newRow + 1);
        a5.put("col", newCol + 1);
        m = (char) revertIndex(a5).get("col").intValue() + "" + revertIndex(a5).get("row");
        while (Game.cells2.contains(m)){
            if (kingInCell(revertIndex(a5))){
                // TODO check
                this.canCheck = true;
                break;
            }
            Piece tmp = Main.game.findInCell(revertIndex(a5).get("row"), (char) revertIndex(a5).get("col").intValue());
            if (tmp != null && tmp.isWhite() == this.isWhite()){
                break;
            } else if (tmp != null && tmp.isWhite() != this.isWhite() && !(tmp instanceof King)) {
                output.add(revertIndex(a5));
                break;
            }
            output.add(revertIndex(a5));
            a5.put("row", a5.get("row") + 1);
            a5.put("col", a5.get("col") + 1);
            m = (char) revertIndex(a5).get("col").intValue() + "" + revertIndex(a5).get("row");
        }
        HashMap<String, Integer> a6 = new HashMap<>();
        a6.put("row", newRow + 1);
        a6.put("col", newCol);
        m = (char) revertIndex(a6).get("col").intValue() + "" + revertIndex(a6).get("row");
        while (Game.cells2.contains(m)){
            if (kingInCell(revertIndex(a6))){
                // TODO check
                this.canCheck = true;
                break;
            }
            Piece tmp = Main.game.findInCell(revertIndex(a6).get("row"), (char) revertIndex(a6).get("col").intValue());
            if (tmp != null && tmp.isWhite() == this.isWhite()){
                break;
            } else if (tmp != null && tmp.isWhite() != this.isWhite() && !(tmp instanceof King)) {
                output.add(revertIndex(a6));
                break;
            }
            output.add(revertIndex(a6));
            a6.put("row", a6.get("row") + 1);
            a6.put("col", a6.get("col"));
            m = (char) revertIndex(a6).get("col").intValue() + "" + revertIndex(a6).get("row");
        }

        // part 2
        HashMap<String, Integer> b1 = new HashMap<>();
        b1.put("row", newRow + 1);
        b1.put("col", newCol - 1);
        m = (char) revertIndex(b1).get("col").intValue() + "" + revertIndex(b1).get("row");
        while (Game.cells2.contains(m)){
            if (kingInCell(revertIndex(b1))){
                // TODO check
                this.canCheck = true;
                break;
            }
            Piece tmp = Main.game.findInCell(revertIndex(b1).get("row"), (char) revertIndex(b1).get("col").intValue());
            if (tmp != null && tmp.isWhite() == this.isWhite()){
                break;
            } else if (tmp != null && tmp.isWhite() != this.isWhite() && !(tmp instanceof King)) {
                output.add(revertIndex(b1));
                break;
            }
            output.add(revertIndex(b1));
            b1.put("row", b1.get("row") + 1);
            b1.put("col", b1.get("col") - 1);
            m = (char) revertIndex(b1).get("col").intValue() + "" + revertIndex(b1).get("row");
        }
        HashMap<String, Integer> b2 = new HashMap<>();
        b2.put("row", newRow - 1);
        b2.put("col", newCol - 2);
        m = (char) revertIndex(b2).get("col").intValue() + "" + revertIndex(b2).get("row");
        while (Game.cells2.contains(m)){
            if (kingInCell(revertIndex(b2))){
                // TODO check
                this.canCheck = true;
                break;
            }
            Piece tmp = Main.game.findInCell(revertIndex(b2).get("row"), (char) revertIndex(b2).get("col").intValue());
            if (tmp != null && tmp.isWhite() == this.isWhite()){
                break;
            } else if (tmp != null && tmp.isWhite() != this.isWhite() && !(tmp instanceof King)) {
                output.add(revertIndex(b2));
                break;
            }
            output.add(revertIndex(b2));
            b2.put("row", b2.get("row") - 1);
            b2.put("col", b2.get("col") - 2);
            m = (char) revertIndex(b2).get("col").intValue() + "" + revertIndex(b2).get("row");
        }
        HashMap<String, Integer> b3 = new HashMap<>();
        b3.put("row", newRow - 2);
        b3.put("col", newCol - 1);
        m = (char) revertIndex(b3).get("col").intValue() + "" + revertIndex(b3).get("row");
        while (Game.cells2.contains(m)){
            if (kingInCell(revertIndex(b3))){
                // TODO check
                this.canCheck = true;
                break;
            }
            Piece tmp = Main.game.findInCell(revertIndex(b3).get("row"), (char) revertIndex(b3).get("col").intValue());
            if (tmp != null && tmp.isWhite() == this.isWhite()){
                break;
            } else if (tmp != null && tmp.isWhite() != this.isWhite() && !(tmp instanceof King)) {
                output.add(revertIndex(b3));
                break;
            }
            output.add(revertIndex(b3));
            b3.put("row", b3.get("row") - 2);
            b3.put("col", b3.get("col") - 1);
            m = (char) revertIndex(b3).get("col").intValue() + "" + revertIndex(b3).get("row");
        }
        HashMap<String, Integer> b4 = new HashMap<>();
        b4.put("row", newRow - 1);
        b4.put("col", newCol + 1);
        m = (char) revertIndex(b4).get("col").intValue() + "" + revertIndex(b4).get("row");
        while (Game.cells2.contains(m)){
            if (kingInCell(revertIndex(b4))){
                // TODO check
                this.canCheck = true;
                break;
            }
            Piece tmp = Main.game.findInCell(revertIndex(b4).get("row"), (char) revertIndex(b4).get("col").intValue());
            if (tmp != null && tmp.isWhite() == this.isWhite()){
                break;
            } else if (tmp != null && tmp.isWhite() != this.isWhite() && !(tmp instanceof King)) {
                output.add(revertIndex(b4));
                break;
            }
            output.add(revertIndex(b4));
            b4.put("row", b4.get("row") - 1);
            b4.put("col", b4.get("col") + 1);
            m = (char) revertIndex(b4).get("col").intValue() + "" + revertIndex(b4).get("row");
        }
        HashMap<String, Integer> b5 = new HashMap<>();
        b5.put("row", newRow + 1);
        b5.put("col", newCol + 2);
        m = (char) revertIndex(b5).get("col").intValue() + "" + revertIndex(b5).get("row");
        while (Game.cells2.contains(m)){
            if (kingInCell(revertIndex(b5))){
                // TODO check
                this.canCheck = true;
                break;
            }
            Piece tmp = Main.game.findInCell(revertIndex(b5).get("row"), (char) revertIndex(b5).get("col").intValue());
            if (tmp != null && tmp.isWhite() == this.isWhite()){
                break;
            } else if (tmp != null && tmp.isWhite() != this.isWhite() && !(tmp instanceof King)) {
                output.add(revertIndex(b5));
                break;
            }
            output.add(revertIndex(b5));
            b5.put("row", b5.get("row") + 1);
            b5.put("col", b5.get("col") + 2);
            m = (char) revertIndex(b5).get("col").intValue() + "" + revertIndex(b5).get("row");
        }
        HashMap<String, Integer> b6 = new HashMap<>();
        b6.put("row", newRow + 2);
        b6.put("col", newCol + 1);
        m = (char) revertIndex(b6).get("col").intValue() + "" + revertIndex(b6).get("row");
        while (Game.cells2.contains(m)){
            if (kingInCell(revertIndex(b6))){
                // TODO check
                this.canCheck = true;
                break;
            }
            Piece tmp = Main.game.findInCell(revertIndex(b6).get("row"), (char) revertIndex(b6).get("col").intValue());
            if (tmp != null && tmp.isWhite() == this.isWhite()){
                break;
            } else if (tmp != null && tmp.isWhite() != this.isWhite() && !(tmp instanceof King)) {
                output.add(revertIndex(b6));
                break;
            }
            output.add(revertIndex(b6));
            b6.put("row", b6.get("row") + 2);
            b6.put("col", b6.get("col") + 1);
            m = (char) revertIndex(b6).get("col").intValue() + "" + revertIndex(b6).get("row");
        }



        return output;
    }

}
