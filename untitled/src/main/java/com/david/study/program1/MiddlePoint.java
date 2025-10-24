package com.david.study.program1;

import com.david.study.utils.Input;
import com.david.study.utils.Printer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class MiddlePoint {
    // utils
    private Input input = new Input();
    Printer printer = new Printer();

    // inputs
    private Scanner scanner = new Scanner(System.in);

    public void test () {
        // contains the reference between a middle point and his value
        HashMap<Integer, Integer> indexes = new HashMap<>();

        // Creates a new array with random items
        // IMPORTANT: if you need a random numbers unable that random functionality and comment the inserted values
//        System.out.println("Length of array: ");
//        int amount = scanner.nextInt();
         // ArrayList<Integer> nums = Input.generateNRandomIntegers(amount);

        // IMPORTANT: if you need a random numbers unable that random functionality and comment the inserted values
        ArrayList<Integer> nums = new ArrayList<Integer>();
        nums.add(1);
        nums.add(2);
        nums.add(1);
        nums.add(5);
        nums.add(3);
        nums.add(1);
        for (int i : nums) {
            System.out.println(i);
        }

        // Iterates every item and sum if exist and
        for (int iterator=0; iterator<nums.size(); iterator++) {
            // sum right left
            int sumRight = 0;
            for (int right=iterator+1; right<nums.size(); right++) {
                sumRight = sumRight + nums.get(right);
//                System.out.println("num" + nums.get(right));
//                System.out.println("sum" + sum);
            }

            // sum left right
            int sumLeft = 0;
            for (int left=0; left<iterator; left++) {
                sumLeft = sumLeft + nums.get(left);
//                System.out.println("num" + nums.get(right));
//                System.out.println("sum" + sum);
            }

            if (sumRight == sumLeft) {
                indexes.put(iterator, nums.get(iterator));
            }

            sumLeft = 0;
            sumRight = 0;
        }

        if (indexes.size() == 0) {
            System.out.println("Without middle point..");
        }
        else {
            printer.printIndexes(indexes);
        }
    }
}
