package com.david.study.class6.test8;

import javax.swing.*;
import java.util.ArrayList;

public class Test8 {
    // 8. Inicializar un ArrayList con los 20 primeros números pares ascendentemente
    //y realice lo siguiente:
    //a) Imprima el ArrayList leído.
    //b) Lea un numero cualquiera e insértelo en la posición correcta de acuerdo
    //con el orden del ArrayList. Imprima de nuevo el ArrayList para verificar
    //que el valor se insertó en la posición correcta.
    //c) Borre un valor dentro del ArrayList solicitándolo al usuario. Imprima de
    //nuevo el arreglo para verificar que el valor se retiró.
    public static void chafter8() {
        // a) Initialize an ArrayList with the first 20 even numbers
        ArrayList<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            numbers.add(i * 2); // Add even numbers to the ArrayList
        }

        // a) Print the ArrayList
        System.out.println("Initial ArrayList: " + numbers);

        // b) Read a number and insert it into the correct position
        int inputNumber = Integer.parseInt(JOptionPane.showInputDialog(null, "Insert a positive integer: "));
        int insertIndex = 0;
        while (insertIndex < numbers.size() && numbers.get(insertIndex) < inputNumber) {
            insertIndex++; // Find the position to insert
        }
        numbers.add(insertIndex, inputNumber); // Insert the number at the correct position
        System.out.println("ArrayList after insertion: " + numbers);

        // c) Read a value to delete from the ArrayList
        int valueToRemove = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter a value to remove: "));
        if (numbers.remove((Integer) valueToRemove)) { // Remove the value if it exists
            System.out.println("ArrayList after removal: " + numbers);
        } else {
            System.out.println("The value " + valueToRemove + " was not found in the ArrayList.");
        }
    }
}
