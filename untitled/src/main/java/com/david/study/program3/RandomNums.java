package com.david.study.program3;

import com.david.study.utils.Input;
import com.david.study.utils.MathFunctionalities;
import com.david.study.utils.Printer;

import java.util.ArrayList;

public class RandomNums {
    // utils
    private Input input = new Input();
    private Printer printer = new Printer();
    private MathFunctionalities mathF = new MathFunctionalities();

    private ArrayList<Float> nums;

    public RandomNums() {
        nums = new ArrayList<Float>();
    }

    public void test () {
        // Creates a new array with random items
        int amount = 3;
        // ArrayList<Float> nums = Input.generateNRandomFloats(amount);
        ArrayList<Float> nums = new ArrayList<Float>();
        nums.add(1.0f);
        nums.add(2.0f);
        nums.add(3.0f);
        nums.add(5.0f);
        nums.add(1.0f);
        nums.add(6.0f);
        nums.add(9.0f);

        for (float i : nums) {
            System.out.println(i);
        }

        // average
        float average = MathFunctionalities.sumArrayList(nums);
        System.out.println("Media: " + average);
        System.out.println("____________________");


        // Remove duplicates values
        ArrayList<Float> numsWithoutDuplicates = nums;
        for (float i : nums) {
            System.out.println(i);
        }
        System.out.println("____________________");

        int iterator = 0;
        while(iterator < numsWithoutDuplicates.size()) {
            // revisamos si tiene duplicados
            for (int index =0; index<numsWithoutDuplicates.size(); index++) {
                // si es el mismo elemento
                //if (iterator == index) continue;
                // if (iterator == index && numsWithoutDuplicates.get(iterator) == numsWithoutDuplicates.get(index)) continue;

                if (numsWithoutDuplicates.get(iterator) == numsWithoutDuplicates.get(index)) {
                    numsWithoutDuplicates.remove(index);
                }
            }

            iterator++;
        }

        // split in two new arrays, one with values less than the average
        // and another with values equal or more big than then.
        ArrayList<Float> numsLess = new ArrayList<Float>();
        ArrayList<Float> numsmore = new ArrayList<Float>();
        for (float i : numsWithoutDuplicates) {
            if (i >= average) {
                numsmore.add(i);
            } else {
                numsLess.add(i);
            }
        }
        Printer.printMatrixFloatInLine(numsLess);
        Printer.printMatrixFloatInLine(numsmore);
    }
}
