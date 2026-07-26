package com.practice.matrix;

import java.util.HashSet;

public class SudokuValid {
//    O(1) - Your code iterates over every cell in the 9×9 Sudoku board:
//    Outer loop: runs 9 times (i from 0 to 8).
//    Inner loop: runs 9 times (j from 0 to 8).
//    Inside: constant-time operations (HashSet contains, add, index calculation).
//    So total operations = 9×9=81
//    Each contains and add in a HashSet is O(1) on average.
    public static boolean isValidSudoku(char[][] board) {
        HashSet<Character>[] rows = new HashSet[9];
        HashSet<Character>[] cols = new HashSet[9];
        HashSet<Character>[] boxes = new HashSet[9];
        //
        for(int i=0;i<9;i++){
            rows[i] = new HashSet<>();
            cols[i] = new HashSet<>();
            boxes[i] = new HashSet<>();
        }
        //
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char c = board[i][j];
                if (c == '.') continue;
                if(rows[i].contains(c)) return false;
                rows[i].add(c);
                if(cols[j].contains(c)) return false;
                cols[j].add(c);
                int boxIndex = (i/3)*3 +(j/3);
                if(boxes[boxIndex].contains(c)) return false;
                boxes[boxIndex].add(c);
            }
        }
        return true;
    }

    public static void main(String[] args) {
        char[][] validBoard = {
                {'5','3','.','.','7','.','.','.','.'},
                {'6','.','.','1','9','5','.','.','.'},
                {'.','9','8','.','.','.','.','6','.'},
                {'8','.','.','.','6','.','.','.','3'},
                {'4','.','.','8','.','3','.','.','1'},
                {'7','.','.','.','2','.','.','.','6'},
                {'.','6','.','.','.','.','2','8','.'},
                {'.','.','.','4','1','9','.','.','5'},
                {'.','.','.','.','8','.','.','7','9'}
        };
        System.out.println(isValidSudoku(validBoard)); // true
    }
}
