package org.example.service;

import org.springframework.stereotype.Service;

@Service
public class MutantDetector {

    private static final int SEQUENCE_LENGTH = 4;

    public boolean isMutant(String[] dna) {
        if (dna == null || dna.length == 0) {
            throw new IllegalArgumentException("Invalid DNA");
        }

        int n = dna.length;
        char[][] matrix = new char[n][];

        // Convertir a char[][] para acceso O(1) y validar tamaño
        for (int i = 0; i < n; i++) {
            matrix[i] = dna[i].toCharArray();
        }

        int sequenceCount = 0;

        // Iterar sobre la matriz
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                // Verificar Horizontal
                if (j <= n - SEQUENCE_LENGTH) {
                    if (checkHorizontal(matrix, i, j)) {
                        sequenceCount++;
                        if (sequenceCount > 1)
                            return true; // Terminación temprana
                    }
                }

                // Verificar Vertical
                if (i <= n - SEQUENCE_LENGTH) {
                    if (checkVertical(matrix, i, j)) {
                        sequenceCount++;
                        if (sequenceCount > 1)
                            return true; // Terminación temprana
                    }
                }

                // Verificar Diagonal Principal (\)
                if (i <= n - SEQUENCE_LENGTH && j <= n - SEQUENCE_LENGTH) {
                    if (checkDiagonalMain(matrix, i, j)) {
                        sequenceCount++;
                        if (sequenceCount > 1)
                            return true; // Terminación temprana
                    }
                }

                // Verificar Diagonal Anti (/)
                if (i <= n - SEQUENCE_LENGTH && j >= SEQUENCE_LENGTH - 1) {
                    if (checkDiagonalAnti(matrix, i, j)) {
                        sequenceCount++;
                        if (sequenceCount > 1)
                            return true; // Terminación temprana
                    }
                }
            }
        }

        return false;
    }

    private boolean checkHorizontal(char[][] matrix, int row, int col) {
        char base = matrix[row][col];
        return matrix[row][col + 1] == base &&
                matrix[row][col + 2] == base &&
                matrix[row][col + 3] == base;
    }

    private boolean checkVertical(char[][] matrix, int row, int col) {
        char base = matrix[row][col];
        return matrix[row + 1][col] == base &&
                matrix[row + 2][col] == base &&
                matrix[row + 3][col] == base;
    }

    private boolean checkDiagonalMain(char[][] matrix, int row, int col) {
        char base = matrix[row][col];
        return matrix[row + 1][col + 1] == base &&
                matrix[row + 2][col + 2] == base &&
                matrix[row + 3][col + 3] == base;
    }

    private boolean checkDiagonalAnti(char[][] matrix, int row, int col) {
        char base = matrix[row][col];
        return matrix[row + 1][col - 1] == base &&
                matrix[row + 2][col - 2] == base &&
                matrix[row + 3][col - 3] == base;
    }
}
