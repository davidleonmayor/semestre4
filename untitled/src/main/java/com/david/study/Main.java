package com.david.study;


import com.david.study.program1.MiddlePoint;
import com.david.study.program2.MatrisNxM;
import com.david.study.program3.RandomNums;
import com.david.study.program5.Sudoku;

public class Main {
    public static void main(String[] args) {
        MiddlePoint middlePoint = new MiddlePoint();
        // middlePoint.test();

//        MatrisNxM matrisNxM = new MatrisNxM();
//        matrisNxM.test();

        RandomNums randomNums = new RandomNums();
        // randomNums.test();

        Sudoku sudoku = new Sudoku();
        sudoku.test();
    }
}