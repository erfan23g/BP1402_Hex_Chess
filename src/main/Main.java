package main;

import ir.sharif.math.bp02_1.hex_chess.graphics.Application;
import ir.sharif.math.bp02_1.hex_chess.util.PieceName;

import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.*;

public class Main {
    // Defining static variables
    public static Application application;
    public static Game game;
    public static Listener listener;
    public static File file;

    public static void main(String[] args) {
        listener = new Listener();
        // Creating a file to save the game status every moment
        file = new File("file.txt");
        // Checking if the file exists
        if (!file.exists()) {
            try {
                boolean newFile = file.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        // Create a new game if the file is empty
        if (file.length() == 0) {
            application = new Application();
            application.registerEventListener(new Listener());
            String timeSetting = application.showTimePopup();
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
            String GameMode = application.showGameModePopup();
            game = new Game(time, met, GameMode.equals("One Player"));
        }
        // Load the previous game if the file isn't empty
        else {
            application = new Application();
            application.registerEventListener(new Listener());
            listener.onLoad(file);
        }
        // Call the time function once evey 100 milliseconds to keep track of each player's time
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        Runnable task = () -> {
            Main.game.time();
        };
        scheduler.scheduleAtFixedRate(task, 100, 100, TimeUnit.MILLISECONDS);
    }
}