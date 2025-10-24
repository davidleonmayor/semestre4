package com.david.study.class6.test5;

import com.david.study.class6.utils.Tools;

import javax.swing.*;

public class Test5 {
    public static void chafter5() {
        int length = Integer.parseInt(JOptionPane.showInputDialog(null, "Length of array: "));
        int[] numbers = Tools.getInputs(length);

        int[] reverseNumbers = new int[length];
        int firsIndex = 0;
        for (int item = numbers.length - 1; item > -1; item--) {
            reverseNumbers[firsIndex] = numbers[item];
            firsIndex++;
        }

        Tools.printMatrixInLine(numbers);
        Tools.printMatrixInLine(reverseNumbers);
    }
}
