package org.example.service;

import org.example.model.Board;

public class SudokuService {

    private Board board;
    public SudokuService(Board board) {
        this.board = board;
    }
    public boolean isValidMove(int row, int col, int value) {
        return !existsInRow(row, value) &&
                !existsInCol(col, value) &&
                !existsInBlock(row, col, value);
    }
    private boolean existsInRow(int row, int value) {
        for (int col = 0; col < 9; col++) {
            if (board.getCell(row, col) != null &&
                    board.getCell(row, col).getValue() == value) {
                return true;
            }
        }
        return false;
    }
    private boolean existsInCol(int col, int value) {
        for (int row = 0; row < 9; row++) {
            if (board.getCell(row, col) != null &&
                    board.getCell(row, col).getValue() == value) {
                return true;
            }
        }
        return false;
    }
    private boolean existsInBlock(int row, int col, int value) {
        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;
        for (int r = startRow; r < startRow + 3; r++) {
            for (int c = startCol; c < startCol + 3; c++) {
                if (board.getCell(r, c) != null &&
                        board.getCell(r, c).getValue() == value) {
                    return true;
                }
            }
        }
        return false;
    }
}
