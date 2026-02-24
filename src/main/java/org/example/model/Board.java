package org.example.model;

public class Board {
    private Cell[][] cells = new Cell[9][9];

    public Board(String[] args) {

        // 1️⃣ Inicializa TODAS as 81 posições
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                cells[row][col] = new Cell(row, col, 0, false);
            }
        }

        // 2️⃣ Depois aplica os valores fixos vindos dos argumentos
        for (String arg : args) {
            String[] parts = arg.split(";");
            String[] position = parts[0].split(",");
            String[] valuePart = parts[1].split(",");

            int row = Integer.parseInt(position[0]);
            int col = Integer.parseInt(position[1]);
            int value = Integer.parseInt(valuePart[0]);
            boolean fixed = Boolean.parseBoolean(valuePart[1]);

            cells[row][col] = new Cell(row, col, value, fixed);
        }
    }

    public Cell getCell(int row, int col) {
        return cells[row][col];
    }
}