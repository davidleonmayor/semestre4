package com.david.study.class6.utils;

import java.util.ArrayList;
import java.util.Scanner;

public class Tools {
    public static void printMatrix(int[] array) {
        for (int i=0; i<array.length; i++) {
                System.out.print(array[i] + " ");
            System.out.println();
        }
    }

    public static void printMatrixInLine(int[] array) {
        System.out.println("____________________ one line  ____________________");
        for (int number : array) {
            System.out.print(number + " ");
        }
        System.out.println();
    }

    public static void printMatrixInLine(long[] array) {
        System.out.println("____________________ one line  ____________________");
        for (long number : array) {
            System.out.print(number + " ");
        }
        System.out.println();
    }


    public static void printMatrixInLine(ArrayList<Integer> array) {
        System.out.println("____________________ one line ____________________");
        for (Integer number : array) {
            System.out.print(number + " ");
        }
        System.out.println();
    }

    public static void printMatrixMultiline(int[] array, int n) {
        System.out.println("____________________ one line ____________________");
        int elementsPerLine = (int) Math.ceil((double) array.length / n);

        for (int i = 0; i < array.length; i++) {
            if (i % elementsPerLine == 0) {
                System.out.print("\nLínea " + ((i / elementsPerLine) + 1) + ": "); // Imprime el número de línea
            }
            System.out.print(array[i] + " "); // Imprime el elemento
        }
        System.out.println(); // Salto de línea final
    }

    public static int[] getInputs(int length) {
        int[] array = new int[length];
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter " + length + " integers:");

        int index = 0;
        while (index < length) {
            try {
                System.out.print("Enter integer " + (index + 1) + ": ");
                array[index] = Integer.parseInt(scanner.nextLine()); // Ensure input is an integer
                index++; // Move to the next index only if input is valid
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter an integer."); // Handle non-integer inputs
            }
        }

        System.out.println("All inputs have been successfully collected.");
        return array;
    }
}
