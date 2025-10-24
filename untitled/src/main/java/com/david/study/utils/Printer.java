package com.david.study.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Printer {
    public void printIndexes(HashMap<Integer, Integer> indexes) {
        for (Map.Entry<Integer, Integer> entry : indexes.entrySet()) {
            Integer key = entry.getKey();
            Integer value = entry.getValue();
            System.out.println("Key: " + key + ", Value: " + value);
        }
    }

    public static void printMatrixInLine(ArrayList<Integer> array) {
        System.out.println("____________________ one line ____________________");
        for (Integer number : array) {
            System.out.print(number + " ");
        }
        System.out.println();
    }

    public static void printMatrixFloatInLine(ArrayList<Float> array) {
        System.out.println("____________________ one line ____________________");
        for (Float number : array) {
            System.out.print(number + " ");
        }
        System.out.println();
    }
}
