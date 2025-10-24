package com.david.study.class6.game;

import java.util.Scanner;
import java.util.Random;

public class BatallaNaval {
    static final int FILAS = 5;
    static final int COLUMNAS = 5;
    static final int TURNOS_MAXIMOS = 10;
    static char[][] tablero = new char[FILAS][COLUMNAS];      // Tablero interno: agua, barcos, aciertos y fallos
    static char[][] tableroMostrar = new char[FILAS][COLUMNAS]; // Tablero que ve el jugador (oculta los barcos)
    static int partesBarcos = 0; // Total de partes de barco que se deben hundir

    // Inicia el juego y contiene la lógica principal
    public static void iniciarJuego() {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        // Inicialización de ambos tableros con agua ('~')
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                tablero[i][j] = '~';
                tableroMostrar[i][j] = '~';
            }
        }

        // Definición de los tamaños de los barcos (ejemplo: uno de 3 celdas y dos de 2 celdas)
        int[] tamanosBarcos = {3, 2, 2};
        for (int tam : tamanosBarcos) {
            if (colocarBarco(tam, rand)) {
                partesBarcos += tam;
            }
        }

        System.out.println("¡Bienvenido a Batalla Naval!");
        int turno = 0;
        // Bucle del juego: máximo 10 turnos o hasta hundir todos los barcos
        while (turno < TURNOS_MAXIMOS && partesBarcos > 0) {
            System.out.println("\nTurno " + (turno + 1) + " de " + TURNOS_MAXIMOS);
            imprimirTableroMostrar();

            System.out.print("Ingresa la fila (0-" + (FILAS - 1) + "): ");
            int fila = sc.nextInt();
            System.out.print("Ingresa la columna (0-" + (COLUMNAS - 1) + "): ");
            int columna = sc.nextInt();

            // Validar coordenadas
            if (fila < 0 || fila >= FILAS || columna < 0 || columna >= COLUMNAS) {
                System.out.println("Coordenadas inválidas. Intenta de nuevo.");
                continue;
            }
            // Verificar si ya se disparó en esa posición
            if (tableroMostrar[fila][columna] == 'P' || tableroMostrar[fila][columna] == '-') {
                System.out.println("Ya disparaste a esa posición. Prueba otra.");
                continue;
            }
            // Evaluación del disparo
            if (tablero[fila][columna] == 'X') {
                System.out.println("¡Has acertado!");
                tableroMostrar[fila][columna] = 'P';
                tablero[fila][columna] = 'P'; // marcar acierto en el tablero interno
                partesBarcos--;
            } else {
                System.out.println("Has fallado.");
                tableroMostrar[fila][columna] = '-';
            }
            turno++;
        }

        if (partesBarcos == 0) {
            System.out.println("\n¡Felicidades, has hundido todos los barcos!");
        } else {
            System.out.println("\nSe han acabado los turnos. ¡Mejor suerte la próxima vez!");
        }
        System.out.println("\nTablero final:");
        imprimirTableroFinal();
        sc.close();
    }

    // Coloca aleatoriamente un barco de tamaño 'tam' sin superposiciones ni en diagonal
    public static boolean colocarBarco(int tam, Random rand) {
        boolean colocado = false;
        int intentos = 0;
        while (!colocado && intentos < 100) { // límite de intentos para evitar bucles infinitos
            intentos++;
            int orientacion = rand.nextInt(2); // 0 = horizontal, 1 = vertical
            if (orientacion == 0) { // Colocación horizontal
                int fila = rand.nextInt(FILAS);
                int colInicio = rand.nextInt(COLUMNAS - tam + 1);
                boolean libre = true;
                for (int j = 0; j < tam; j++) {
                    if (tablero[fila][colInicio + j] != '~') {
                        libre = false;
                        break;
                    }
                }
                if (libre) {
                    for (int j = 0; j < tam; j++) {
                        tablero[fila][colInicio + j] = 'X';
                    }
                    colocado = true;
                }
            } else { // Colocación vertical
                int col = rand.nextInt(COLUMNAS);
                int filaInicio = rand.nextInt(FILAS - tam + 1);
                boolean libre = true;
                for (int i = 0; i < tam; i++) {
                    if (tablero[filaInicio + i][col] != '~') {
                        libre = false;
                        break;
                    }
                }
                if (libre) {
                    for (int i = 0; i < tam; i++) {
                        tablero[filaInicio + i][col] = 'X';
                    }
                    colocado = true;
                }
            }
        }
        return colocado;
    }

    // Imprime el tablero que ve el jugador, ocultando los barcos no golpeados
    public static void imprimirTableroMostrar() {
        System.out.print("  ");
        for (int j = 0; j < COLUMNAS; j++) {
            System.out.print(j + " ");
        }
        System.out.println();
        for (int i = 0; i < FILAS; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < COLUMNAS; j++) {
                System.out.print(tableroMostrar[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Imprime el tablero final revelando la posición de todos los barcos
    public static void imprimirTableroFinal() {
        System.out.print("  ");
        for (int j = 0; j < COLUMNAS; j++) {
            System.out.print(j + " ");
        }
        System.out.println();
        for (int i = 0; i < FILAS; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < COLUMNAS; j++) {
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println();
        }
    }
}
