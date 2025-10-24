package com.david.study.class6.test3;

import com.david.study.class6.utils.Tools;

import javax.swing.*;

public class Test3 {
    public static void chafter3() {
        int length = Integer.parseInt(JOptionPane.showInputDialog(null, "Length of array: "));
        int[] numbers = Tools.getInputs(length);

        long[] factorialArray = new long[length];
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < 0) {
                factorialArray[i] = -1; // Indicate invalid for negative numbers
            } else {
                long total = 1;
                for (int j = numbers[i]; j > 1; j--) {
                    total *= j;
                }
                factorialArray[i] = total;
            }
        }
        Tools.printMatrixInLine(numbers); // Update this method to support long[]
        Tools.printMatrixInLine(factorialArray); // Update this method to support long[]
    }
}
