package org.example;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;
public class RandomNumberGeneratorTest {

    @Test
    void test1() {
        RandomNumberGenerator obj = new RandomNumberGenerator();
        int[] result = obj.generateRandomNumbers();
        assertNotNull(result);
    }

    @Test
    void test2() {
        RandomNumberGenerator obj = new RandomNumberGenerator();
        int[] result = obj.generateRandomNumbers();
        assertEquals(10, result.length);
    }

    @Test
    void test3() {
        RandomNumberGenerator obj = new RandomNumberGenerator();
        int[] result = obj.generateRandomNumbers();
        for (int num : result) {
            assertTrue(num >= 1 && num <= 10);
        }
        // assertTrue(Arrays.stream(result).allMatch(n -> n >=1 && n <= 10));
    }

    @Test
    void test4() {
        RandomNumberGenerator obj = new RandomNumberGenerator();
        int[] result1 = obj.generateRandomNumbers();
        int[] result2 = obj.generateRandomNumbers();
        assertNotEquals(Arrays.toString(result1), Arrays.toString(result2));
    }

}