package com.david.study.class6.test7;

import com.david.study.class6.utils.Tools;

import javax.swing.*;
import java.util.ArrayList;

public class Test7 {
    // 7. Escribe un programa que lea números enteros y los guarde en un ArrayList
    //hasta que se lea un 0 y muestra los números leídos, su suma y su media.
    public static void chafter7() {
        ArrayList<Integer> numbers = new ArrayList<>();
        int sumTotal = 0, average = 0;
        int num;
        do {
            num = Integer.parseInt(JOptionPane.showInputDialog(null, "Insert an integer number or 0 if you what to finish: "));
            if (num == 0) {
                break;
            }
            sumTotal += num;
            numbers.add(num);
        } while (num != 0);

        average = sumTotal / numbers.size();
        Tools.printMatrixInLine(numbers);
        System.out.println("Sum: " + sumTotal + " Average: " + average);
    }
}
