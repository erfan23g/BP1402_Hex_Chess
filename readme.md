# Chess Game – Final Project for Computer Fundamentals

**Author:** Erfan Ghorbani  
**Student ID:** 402170216

## Overview
This project implements a chess game model in Java. Each chess piece is defined as a class that extends a base `Piece` class, with methods for determining valid moves and other game-related logic.

## Main Components

### 1. Piece Classes
- All chess pieces (`Pawn`, `Rook`, `Bishop`, `Knight`, `Queen`, `King`) extend from the base `Piece` class.
- Each piece implements the `validMoves` method to return all possible legal moves based on the current board position.
- Helper methods like `convertIndex` and `revertIndex` are used to map between board coordinates and array indices.
- The method `willBeChecked` determines whether moving a piece to a given position will result in the king being in check.

### 2. Pawn Special Rules
- The `Pawn` class contains a boolean field `enPassant` to handle the *en passant* capture rule.
- When a pawn moves two squares forward, `enPassant` becomes `true` for one turn, allowing an opponent pawn to capture it via *en passant*.
- After one move, `enPassant` is reset to `false`.

### 3. Game Class
- Stores the game state in an `ArrayList` of `Piece` objects.
- Maintains two listeners:
    - **Move Listener:** Tracks the current player's turn and piece selection.
    - **Promotion Listener:** Promotes pawns reaching the last rank (white pawns on rank 8, black pawns on rank 1).
- Contains two constructors:
    - One for starting a new game.
    - One for loading a saved game state.
- Includes a timer system:
    - Each player starts with a base time (e.g., 100 seconds).
    - Time is updated after each move with `addTime()`.
- Ends the game automatically (`endGame()`) when a player has no legal moves.

### 4. User Interaction
- `onClick` listener detects when the player clicks on a board square.
    - If it’s the player’s turn and the square contains their piece, possible moves are displayed.
    - If a valid move is clicked, the move is executed.

### 5. Saving and Loading
- `onSave`: Saves all pieces and relevant game fields to a file.
- `onLoad`: Loads the saved game from a file.
- `onNewGame`: Resets the game board to its initial state.

## Features
- Full chess rules implementation including check, checkmate, and special pawn rules (*en passant*, promotion).
- Move validation to prevent illegal moves.
- Game saving and loading functionality.
- Turn-based time tracking for both players.  

