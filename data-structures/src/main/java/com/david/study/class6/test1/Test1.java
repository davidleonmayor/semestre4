package com.david.study.class6.test1;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Collections;


public class Test1 {
    public static void chafter1() {
        int[] primos = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29};

        System.out.print("[");
        for (int primo : primos) {
            System.out.print(primo + ", ");
        }
        System.out.print("]");
    }
}
