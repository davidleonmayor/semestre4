package com.david.study.class6.test6;

import java.util.ArrayList;
import java.util.Collections;

public class Test6 {
    // 6. Crear un ArrayList con 5 nombres y realizar las siguientes operaciones:
    //a) Imprimir el ArrayList
    //b) Adicionar en la posición 1 un nuevo nombre
    //c) Remover de la posición 0 el nombre correspondiente
    //d) Adicionar en la posición 0 un nuevo nombre
    //e) Imprimir el ArrayList
    //f) Obtener el nombre de la posición 1 como String
    //g) Obtener el ultimo nombre de la posición e imprimirlo
    public static void chafter6() {
        ArrayList<String> names = new ArrayList<>();
        Collections.addAll(names, "Juan", "Pedro", "Julian", "Silvio", "Maria");

        System.out.println("Names: " + names);

        names.add(1, "David");

        names.remove(0);

        names.add(0, "Andrea");

        System.out.println("Updated names: " + names);

        String name = names.get(1);
        System.out.println("Name: " + name);

        String lastNameInList = names.getLast();
        System.out.println(lastNameInList);
    }
}
