package com.david.study.class6.utils;

import java.util.Scanner;
public class MathFunctionalities {
    private Scanner scanner = new Scanner(System.in);

    public int[] pairsNumbers(int quality) {
        int counter = 2;
        int [] complete = new int[quality];
        for (int i=0; i<quality; i++) {
            complete[i] = counter;
            counter += 2;
        }

        return complete;
    }

    public int[] primeNumbersInRange(int start, int end) {
        int count = 0;
        for (int i = start; i <= end; i++) {
            if (isPrime(i)) {
                count++;
            }
        }

        int[] primes = new int[count];
        int index = 0;

        for (int i = start; i <= end; i++) {
            if (isPrime(i)) {
                primes[index] = i;
                index++;
            }
        }

        return primes;
    }

    private boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

}
