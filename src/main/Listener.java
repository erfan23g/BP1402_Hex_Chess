package main;

import ir.sharif.math.bp02_1.hex_chess.graphics.Application;
import ir.sharif.math.bp02_1.hex_chess.graphics.listeners.EventListener;
import ir.sharif.math.bp02_1.hex_chess.graphics.models.StringColor;
import ir.sharif.math.bp02_1.hex_chess.util.PieceName;
import pieces.*;

import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Listener implements EventListener {
    public Listener() {
    }

    @Override
    public void onClick(int row, char col) {
        // Making the clicked cell blue if it's not empty and there isn't any other blue cell
        if (Main.game.singlePlayer && !Main.game.isWhiteToMove()) {
            return;
        }
        if (Main.game.getBlueRow() == 0 && Main.game.getBlueCol() == 'z') {
            if (Main.game.findInCell(row, col) != null && Main.game.findInCell(row, col).isWhite() == Main.game.isWhiteToMove()) {
                Main.game.setBlueRow(row);
                Main.game.setBlueCol(col);
                Main.application.setCellProperties(row, col, Main.game.findInCell(row, col).getName(), Color.BLUE, Main.game.findInCell(row, col).getColor());
                // Making all the valid cells for the piece yellow
                for (HashMap<String, Integer> move : Main.game.findInCell(row, col).validMoves()) {
                    if (!Main.game.findInCell(row, col).willBeChecked(move)) {
                        int altRow = move.get("row");
                        char altCol = (char) move.get("col").intValue();
                        if (Main.game.findInCell(altRow, altCol) == null) {
                            Main.application.setCellProperties(altRow, altCol, null, Color.YELLOW, null);
                        } else {
                            Main.application.setCellProperties(altRow, altCol, Main.game.findInCell(altRow, altCol).getName(), Color.YELLOW, Main.game.findInCell(altRow, altCol).getColor());
                        }
                    }
                }
            }
        } else {
            int brow = Main.game.getBlueRow();
            char bcol = Main.game.getBlueCol();
            Main.game.setBlueRow(0);
            Main.game.setBlueCol('z');
            Main.application.setCellProperties(brow, bcol, Main.game.findInCell(brow, bcol).getName(), null, Main.game.findInCell(brow, bcol).getColor());
            for (HashMap<String, Integer> move : Main.game.findInCell(brow, bcol).validMoves()) {
                int altRow = move.get("row");
                char altCol = (char) move.get("col").intValue();
                if (Main.game.findInCell(altRow, altCol) == null) {
                    Main.application.setCellProperties(altRow, altCol, null, null, null);
                } else {
                    Main.application.setCellProperties(altRow, altCol, Main.game.findInCell(altRow, altCol).getName(), null, Main.game.findInCell(altRow, altCol).getColor());
                }
            }
            // Moving the piece to the clicked cell if it's valid
            if (!(Main.game.findInCell(row, col) != null && Main.game.findInCell(row, col).isWhite() == Main.game.findInCell(brow, bcol).isWhite())) {
                Main.game.findInCell(brow, bcol).move(row, col);
            } else {
                Main.game.setBlueRow(row);
                Main.game.setBlueCol(col);
                Main.application.setCellProperties(row, col, Main.game.findInCell(row, col).getName(), Color.BLUE, Main.game.findInCell(row, col).getColor());
                for (HashMap<String, Integer> move : Main.game.findInCell(row, col).validMoves()) {
                    if (!Main.game.findInCell(row, col).willBeChecked(move)) {
                        int altRow = move.get("row");
                        char altCol = (char) move.get("col").intValue();
                        if (Main.game.findInCell(altRow, altCol) == null) {
                            Main.application.setCellProperties(altRow, altCol, null, Color.YELLOW, null);
                        } else {
                            Main.application.setCellProperties(altRow, altCol, Main.game.findInCell(altRow, altCol).getName(), Color.YELLOW, Main.game.findInCell(altRow, altCol).getColor());
                        }
                    }
                }
            }
        }
    }

    @Override
    public void onSave(File file) {
        try {
            // Creating a file to write into
            boolean newFile = file.createNewFile();
            new FileWriter(file.getAbsoluteFile(), false).close();
            try (FileWriter fw = new FileWriter(file)) {
                // Writing the fields of the Game class into the file
                fw.write(Main.game.isWhiteToMove() + "\n");
                fw.write(Main.game.isCheck() + "\n");
                for (Piece piece : Main.game.getPieces()) {
                    if (piece instanceof Pawn){
                        fw.write(piece.getName() + " " + piece.getRow() + " " + piece.getCol() + " " + piece.isWhite() + " " + ((Pawn) piece).isEnPassant() + " " + ((Pawn) piece).getsRow() + " " + ((Pawn) piece).getsCol() + "\n");
                    } else {
                        fw.write(piece.getName() + " " + piece.getRow() + " " + piece.getCol() + " " + piece.isWhite() + "\n");
                    }
                }
                fw.write("00" + "\n");
                for (StringColor piece : Main.game.getRemovedPieces()) {
                    fw.write(piece.getText() + " " + piece.getColor().equals(Color.WHITE) + "\n");
                }
                fw.write("00" + "\n");
                fw.write(Main.game.getWhiteTime() + "\n");
                fw.write(Main.game.getBlackTime() + "\n");
                fw.write(Main.game.getMet() + "\n");
                fw.flush();
                fw.close();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void onLoad(File file) {
        // Emptying the board to refill it with the data read from the file
        Main.application.setRemovedPieces(new StringColor[]{});
        for (int i = 1; i <= 11; i++) {
            for (char j = 'a'; j <= 'l'; j++) {
                if (Game.cells2.contains(j + "" + i)) {
                    Main.application.setCellProperties(i, j, null, null, null);
                }
                if (j == 'i') {
                    j++;
                }
            }
        }
        // Defining fields for the data
        boolean isWhiteToMove, isCheck;
        int whiteTime, blackTime, met;
        ArrayList<Piece> pieces = new ArrayList<>();
        ArrayList<StringColor> removedPieces = new ArrayList<>();
        try {
            // Reading data from the file
            Scanner fr = new Scanner(file);
            isWhiteToMove = fr.nextLine().equals("true");
            isCheck = fr.nextLine().equals("true");
            String tmp = fr.nextLine();
            while (!tmp.equals("00")) {
                String[] words = tmp.split(" ");
                if (words[0].equals(PieceName.WHITE_PAWN) || words[0].equals(PieceName.BLACK_PAWN)) {
                    pieces.add(new Pawn(Integer.parseInt(words[1]), words[2].charAt(0), words[3].equals("true") ? Color.WHITE : Color.BLACK, words[4].equals("true"), Integer.parseInt(words[5]), words[6].charAt(0)));
                } else if (words[0].equals(PieceName.WHITE_BISHOP) || words[0].equals(PieceName.BLACK_BISHOP)) {
                    pieces.add(new Bishop(Integer.parseInt(words[1]), words[2].charAt(0), words[3].equals("true") ? Color.WHITE : Color.BLACK));
                } else if (words[0].equals(PieceName.WHITE_ROCK) || words[0].equals(PieceName.BLACK_ROCK)) {
                    pieces.add(new Rock(Integer.parseInt(words[1]), words[2].charAt(0), words[3].equals("true") ? Color.WHITE : Color.BLACK));
                } else if (words[0].equals(PieceName.WHITE_QUEEN) || words[0].equals(PieceName.BLACK_QUEEN)) {
                    pieces.add(new Queen(Integer.parseInt(words[1]), words[2].charAt(0), words[3].equals("true") ? Color.WHITE : Color.BLACK));
                } else if (words[0].equals(PieceName.WHITE_KNIGHT) || words[0].equals(PieceName.BLACK_KNIGHT)) {
                    pieces.add(new Knight(Integer.parseInt(words[1]), words[2].charAt(0), words[3].equals("true") ? Color.WHITE : Color.BLACK));
                } else if (words[0].equals(PieceName.WHITE_KING) || words[0].equals(PieceName.BLACK_KING)) {
                    pieces.add(new King(Integer.parseInt(words[1]), words[2].charAt(0), words[3].equals("true") ? Color.WHITE : Color.BLACK));
                }
                Main.application.setCellProperties(Integer.parseInt(words[1]), words[2].charAt(0), words[0], null, words[3].equals("true") ? Color.WHITE : Color.BLACK);
                tmp = fr.nextLine();
            }
            tmp = fr.nextLine();
            while (!tmp.equals("00")) {
                String[] words = tmp.split(" ");
                removedPieces.add(new StringColor(words[0], words[1].equals("true") ? Color.WHITE : Color.BLACK));
                tmp = fr.nextLine();
            }
            whiteTime = Integer.parseInt(fr.nextLine());
            blackTime = Integer.parseInt(fr.nextLine());
            met = Integer.parseInt(fr.nextLine());
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        // Creating a new object of the Game class with the data read from the file
        StringColor[] rp = new StringColor[removedPieces.size()];
        for (int i = 0; i < removedPieces.size(); i++) {
            rp[i] = removedPieces.get(i);
        }
        Main.application.setRemovedPieces(rp);
        Main.game = new Game(isWhiteToMove, isCheck, pieces, removedPieces, whiteTime, blackTime, met);
    }



    @Override
    public void onNewGame() {
        try {
            new FileWriter(Main.file.getAbsoluteFile(), false).close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        // Emptying the board
        Main.application.setRemovedPieces(new StringColor[]{});
        for (int i = 1; i <= 11; i++) {
            for (char j = 'a'; j <= 'l'; j++) {
                if (Game.cells2.contains(j + "" + i)) {
                    Main.application.setCellProperties(i, j, null, null, null);
                }
                if (j == 'i') {
                    j++;
                }
            }
        }
        // Creating a new game
        String timeSetting = Main.application.showTimePopup();
        int time, met;
        if (timeSetting.equals("15 min | 10 sec")) {
            time = 900000;
            met = 10000;
        } else if (timeSetting.equals("10 min | 3 sec")) {
            time = 600000;
            met = 3000;
        } else if (timeSetting.equals("3 min | 2 sec")) {
            time = 180000;
            met = 2000;
        } else {
            time = 60000;
            met = 1000;
        }
        //TODO fix
        Main.game = new Game(time, met, false);
    }
}