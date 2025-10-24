package com.david.study.class6.test9;

import java.util.ArrayList;

public class Test9 {
    // 9. Crear un ArrayList de objetos Integer y realizar los siguientes ejercicios.
    //a) Adicionar 6 datos (10,20,30,40,50,60) e imprimir la lista.
    //
    //b) Adicione 2 valores: en la posición 1 (1000) y en la posición 3 (2000) e
    //imprima de nuevo.
    //c) Reemplace 2 valores usando set en la posición 0 (5000) y en la posición
    //2(10000) e imprima.
    //d) Imprima la posición (índice) de la primera ocurrencia del valor 2000.
    //e) Imprima la posición (índice) de la última ocurrencia del valor 2000.
    //f) Adicione 2000 en la última posición.
    //g) Repita las impresiones de los puntos d) y e) y observe que
    //posiciones(índices) muestra ahora.
    //h) Averiguar si el valor (Objeto) 40 está en el ArrayList y en qué posición
    //(si esta).
    //i) Elimine el valor que se encuentre en la posición 5 del ArrayList e
    //imprima para verificar que se eliminó.
    //j) Averiguar si la lista esta vacía y si no, cuantos elementos tiene.
    //k) Crear un segundo ArrayList (nómbrelo =&gt;(b)) con 3 objetos enteros
    //111,222 y 333 e imprímalo.
    //l) Crear un tercer ArrayList (nómbrelo =&gt;(c)) con 2 objetos enteros 77777
    //y 88888 e imprímalo.
    //m) Agregar a la lista llamada (b) los elementos de las listas (a) y (c) e
    //imprima la lista (b).
    //n) Adicionar un nuevo valor (99999) a la lista (a) e imprímala.
    //o) Borre de la lista (b) UNICAMENTE los elementos de la lista (a) e
    //imprima la lista (b). Se puede hacer? Revise como quedo la lista (a).
    //p) Borre TODOS los elementos de la lista (a) y verifique que quedo vacía.
    public static void chafter9() {
        // a) Add 6 data values and print the list
        ArrayList<Integer> a = new ArrayList<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(40);
        a.add(50);
        a.add(60);
        System.out.println("a) ArrayList a: " + a);

        // b) Add values at position 1 and position 3, then print the list
        a.add(1, 1000);
        a.add(3, 2000);
        System.out.println("b) ArrayList a after adding at position 1 and 3: " + a);

        // c) Replace values at position 0 and position 2, then print the list
        a.set(0, 5000);
        a.set(2, 10000);
        System.out.println("c) ArrayList a after replacing values: " + a);

        // d) Print the index of the first occurrence of 2000
        int firstIndex2000 = a.indexOf(2000);
        System.out.println("d) First occurrence of 2000: " + firstIndex2000);

        // e) Print the index of the last occurrence of 2000
        int lastIndex2000 = a.lastIndexOf(2000);
        System.out.println("e) Last occurrence of 2000: " + lastIndex2000);

        // f) Add 2000 to the last position and print the list
        a.add(2000);
        System.out.println("f) ArrayList a after adding 2000 at the last position: " + a);

        // g) Repeat point d) and e) after the new addition
        firstIndex2000 = a.indexOf(2000);
        lastIndex2000 = a.lastIndexOf(2000);
        System.out.println("g) First occurrence of 2000: " + firstIndex2000);
        System.out.println("   Last occurrence of 2000: " + lastIndex2000);

        // h) Check if 40 exists in the list and find its index if present
        int index40 = a.indexOf(40);
        if (index40 != -1) {
            System.out.println("h) 40 exists in ArrayList a at index: " + index40);
        } else {
            System.out.println("h) 40 does not exist in ArrayList a.");
        }

        // i) Remove the value at position 5 and print the list
        a.remove(5);
        System.out.println("i) ArrayList a after removing element at position 5: " + a);

        // j) Check if the list is empty and if not, print the size
        if (a.isEmpty()) {
            System.out.println("j) ArrayList a is empty.");
        } else {
            System.out.println("j) ArrayList a is not empty and has " + a.size() + " elements.");
        }

        // k) Create a second ArrayList b with 3 integers and print it
        ArrayList<Integer> b = new ArrayList<>();
        b.add(111);
        b.add(222);
        b.add(333);
        System.out.println("k) ArrayList b: " + b);

        // l) Create a third ArrayList c with 2 integers and print it
        ArrayList<Integer> c = new ArrayList<>();
        c.add(77777);
        c.add(88888);
        System.out.println("l) ArrayList c: " + c);

        // m) Add elements of a and c to b and print b
        b.addAll(a);
        b.addAll(c);
        System.out.println("m) ArrayList b after adding elements of a and c: " + b);

        // n) Add 99999 to a and print it
        a.add(99999);
        System.out.println("n) ArrayList a after adding 99999: " + a);

        // o) Remove from b ONLY the elements of a and print b
        b.removeAll(a);
        System.out.println("o) ArrayList b after removing elements of a: " + b);
        System.out.println("   ArrayList a remains: " + a);

        // p) Remove ALL elements from a and verify it is empty
        a.clear();
        System.out.println("p) ArrayList a after clearing all elements: " + a);
        System.out.println("   Is ArrayList a empty? " + a.isEmpty());
    }
}
