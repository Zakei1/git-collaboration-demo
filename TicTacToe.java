package edu.rpi.csci2600.gildem4;

import java.util.*;

// Game state enum
enum TicTacToeWinner { INIT, IN_PROGRESS, PLAYER1_WON, PLAYER2_WON, DRAW }

class TicTacToe {
    private String[][] grid;
    private int rows, cols;
    private String player1;
    private String player2;
    private TicTacToeWinner state;

    public TicTacToe(String player1, String player2, int rows, int cols) {
        if (rows < 3 || cols < 3 || rows != cols || player1 == null || player2 == null ||
            !(player1.equalsIgnoreCase("x") || player1.equalsIgnoreCase("o")) ||
            !(player2.equalsIgnoreCase("x") || player2.equalsIgnoreCase("o")) ||
            player1.equalsIgnoreCase(player2)) {
            throw new IllegalArgumentException("Invalid arguments passed to <init>()");
        }
        this.rows = rows;
        this.cols = cols;
        this.player1 = player1;
        this.player2 = player2;
        reset();
    }

    public void reset() {
        grid = new String[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = "";
            }
        }
        state = TicTacToeWinner.INIT;
    }

    public void resize(int rows, int cols) {
        if (rows < 3 || cols < 3 || rows != cols) {
            throw new IllegalArgumentException("Invalid arguments passed to resize()");
        }
        this.rows = rows;
        this.cols = cols;
        reset();
    }

    public String getCell(int row, int col) {
        if (row < 0 || col < 0 || row >= rows || col >= cols) {
            throw new IllegalArgumentException("Invalid arguments passed to getCell()");
        }
        return grid[row][col];
    }

    public void setCell(String player, int row, int col) {
        if (row < 0 || col < 0 || row >= rows || col >= cols || player == null ||
            !(player.equalsIgnoreCase("x") || player.equalsIgnoreCase("o"))) {
            throw new IllegalArgumentException("Invalid arguments passed to setCell()");
        }
        if (!(state == TicTacToeWinner.INIT || state == TicTacToeWinner.IN_PROGRESS) ||
            !grid[row][col].equals("")) {
            throw new IllegalStateException("Illegal state in setCell()");
        }

        if (getUnmarkedCellsCount() == rows * cols) {
            state = TicTacToeWinner.IN_PROGRESS;
        }

        grid[row][col] = player;

        if (isWinner(player1)) {
            state = TicTacToeWinner.PLAYER1_WON;
        } else if (isWinner(player2)) {
            state = TicTacToeWinner.PLAYER2_WON;
        } else if (getUnmarkedCellsCount() == 0) {
            state = TicTacToeWinner.DRAW;
        }
    }

    public TicTacToeWinner getState() {
        return state;
    }

    public String getPlayer1() {
        return player1;
    }

    public String getPlayer2() {
        return player2;
    }

    private boolean isWinner(String player) {
        // rows
        for (int i = 0; i < rows; i++) {
            boolean win = true;
            for (int j = 0; j < cols; j++) {
                if (!grid[i][j].equalsIgnoreCase(player)) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        // columns
        for (int j = 0; j < cols; j++) {
            boolean win = true;
            for (int i = 0; i < rows; i++) {
                if (!grid[i][j].equalsIgnoreCase(player)) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        // diagonals
        boolean win = true;
        for (int i = 0; i < rows; i++) {
            if (!grid[i][i].equalsIgnoreCase(player)) {
                win = false;
                break;
            }
        }
        if (win) return true;

        win = true;
        for (int i = 0; i < rows; i++) {
            if (!grid[i][cols - 1 - i].equalsIgnoreCase(player)) {
                win = false;
                break;
            }
        }
        return win;
    }

    private int getUnmarkedCellsCount() {
        int count = 0;
        for (String[] row : grid) {
            for (String cell : row) {
                if (cell.equals("")) count++;
            }
        }
        return count;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sb.append(grid[i][j].equals("") ? "." : grid[i][j]);
                if (j < cols - 1) sb.append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}

// change made by me
