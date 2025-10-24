package com.david.study.utils;

import java.util.ArrayList;

public class MathFunctionalities {

    public static float sumArrayList(ArrayList<Float> nums) {
        float sum = 0;
        for (float i : nums) {
            System.out.println("item: " +i);
            sum = sum + i;
        }
        System.out.println("sum: " + sum);

        return sum;
    }
}
