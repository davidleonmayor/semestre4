package com.david.study.class6.test4;

import com.david.study.class6.utils.Tools;

public class Test4 {
    // 4. Lea 10 números enteros, almacénelos en un arreglo y encuentre:
    //a) El número menor del arreglo.
    //b) El número mayor del arreglo.
    public static void chafter4() {
        int[] numbers = Tools.getInputs(10);
        int bigger = numbers[0], less = numbers[0];
        for (int item : numbers) {
            if (item > bigger) bigger = item;
            if (item < less) less = item;
        }

        System.out.printf("Bigger: %d, Less: %d\n", bigger, less);
    }
}
