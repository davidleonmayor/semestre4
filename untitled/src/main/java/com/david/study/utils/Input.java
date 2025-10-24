package com.david.study.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

public class Input {
    private ArrayList<Integer> nums = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private HashMap<Integer, Integer> indexes = new HashMap<>();

    //
    private static Random random = new Random();

    // NOTA: modificar a numeros aleatorios
    // Insert n elements in arrayList and return it
    public ArrayList<Integer> insertNNums () {
        while (true) {
            System.out.println("Insert a number or 'N' to end: ");
            String insertedValue = scanner.nextLine();
            if (insertedValue.equalsIgnoreCase("N")) {
                break;
            }
            int num = Integer.parseInt(insertedValue);
            nums.add(num);
        }
        scanner.close();

        return nums;
    }

    // generates a list then contains a random integers numbers
    public static ArrayList<Integer> generateNRandomIntegers(int amount) {
        ArrayList<Integer> nums = new ArrayList<>();
        for (int i = 0; i < amount; i++) {
            nums.add(random.nextInt(1, 10));
        }

        return nums;
    }

    // generates a list then contains a random floats numbers
    public static ArrayList<Float> generateNRandomFloats (int amount) {
        ArrayList<Float> nums = new ArrayList<>();
        for (int i = 0; i < amount; i++) {
            nums.add(random.nextFloat(100) + 1);
        }

        return nums;
    }

    // generates a array then contains a random integers numbers
    public static int[] generateArrayRandomInts (int amount) {
        int[] nums = new int[amount];
        for (int i = 0; i < amount; i++) {
            nums[i] = random.nextInt(10) + 1;
        }

        return nums;
    }

}
