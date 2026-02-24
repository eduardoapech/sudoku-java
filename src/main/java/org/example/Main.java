package org.example;

import org.example.model.Board;
import org.example.model.Cell;
import org.example.service.SudokuService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Board board = new Board(args);
        SudokuService service = new SudokuService(board);
        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\nDigite linha, coluna e valor (ou -1 para sair):");

            int row = scanner.nextInt();

            if (row == -1) {
                System.out.println("Encerrando jogo...");
                break;
            }

            int col = scanner.nextInt();
            int value = scanner.nextInt();

            // 🔎 Validação de limites
            if (row < 0 || row > 8 || col < 0 || col > 8 || value < 1 || value > 9) {
                System.out.println("Valores inválidos! Linha/Coluna (0-8) | Valor (1-9)");
                continue;
            }

            Cell cell = board.getCell(row, col);

            if (cell.isFixed()) {
                System.out.println("Essa posição é fixa! Não pode alterar.");
                continue;
            }

            if (service.isValidMove(row, col, value)) {
                cell.setValue(value);
                System.out.println("Jogada válida!");
            } else {
                System.out.println("Jogada inválida!");
            }
        }

        scanner.close();
    }
}