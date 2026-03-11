package org.example;

import java.util.Random;

public class RandomNumberGenerator {
    public int[] generateRandomNumbers() {
        Random random = new Random();
        int[] numbers = new int[10];

        for (int i = 0; i < 10; i++) {
            numbers[i] = random.nextInt(10) + 1;
        }

        return numbers;
    }
}