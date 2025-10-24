package com.david.study.program5;

import com.david.study.utils.Input;
import com.david.study.utils.MathFunctionalities;
import com.david.study.utils.Printer;

public class Sudoku {
    // utils
    private Input input = new Input();
    private Printer printer = new Printer();
    private MathFunctionalities mathF = new MathFunctionalities();

    //
    private int rows = 3;
    private int cols = 3;
    // private int[][] board = new  int[rows][cols];
    private int[][] board = { {1,2,3}, {1, 2, 3}, {1, 2, 3} };

    public void test () {
        // generate random board
//        for (int i=0; i<rows; i++) {
//            int[] col = Input.generateArrayRandomInts(rows);
//            board[i] = col;
//        }

        // print
        for (int[] row : board) {
            System.out.println("-------");
            for (int col : row) {
                System.out.println(col);
            }
        }

        // coinciden filas ?

        // suma de una fila
//        for (int i=0; i<board.length; i++) {
//            int sum = 0;
//            for (int y=0; y<board[i].length; y++) {
//                sum = sum + y;
//            }
//        }

        // conincided todas las filas?
        int row0 = sumRow(board[0]);
        int row1 = sumRow(board[1]);
        int row2 = sumRow(board[2]);
        if (row0 == row1 && row0 == row2) {

        }



        // coinciden columnas ?
    }

    private int sumRow(int[] row) {
        int sumRow = 0;
        // sum a row
        for (int y=0; y<row.length; y++) {
            sumRow = sumRow + y;
        }

        return sumRow;
    }
}
