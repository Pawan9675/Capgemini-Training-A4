package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BubbleSortTest {

    @Test
    void testNormalArray() {
        BubbleSort obj = new BubbleSort();

        int[] input = {5, 2, 9, 1, 3};
        int[] expected = {1, 2, 3, 5, 9};

        obj.sort(input);
        int[] actual = input;

        assertArrayEquals(expected, actual);
    }

    @Test
    void testAlreadySortedArray() {
        BubbleSort obj = new BubbleSort();

        int[] input = {1, 2, 3, 4, 5};
        int[] expected = {1, 2, 3, 4, 5};

        obj.sort(input);
        int[] actual = input;

        assertArrayEquals(expected, actual);
    }

    @Test
    void testReverseSortedArray() {
        BubbleSort obj = new BubbleSort();

        int[] input = {9, 7, 5, 3, 1};
        int[] expected = {1, 3, 5, 7, 9};

        obj.sort(input);
        int[] actual = input;

        assertArrayEquals(expected, actual);
    }

    @Test
    void testSingleElementArray() {
        BubbleSort obj = new BubbleSort();

        int[] input = {10};
        int[] expected = {10};

        obj.sort(input);
        int[] actual = input;

        assertArrayEquals(expected, actual);
    }

    @Test
    void testEmptyArray() {
        BubbleSort obj = new BubbleSort();

        int[] input = {};
        int[] expected = {};

        obj.sort(input);
        int[] actual = input;

        assertArrayEquals(expected, actual);
    }

    @Test
    void testArrayWithDuplicates() {
        BubbleSort obj = new BubbleSort();

        int[] input = {4, 2, 4, 1, 2};
        int[] expected = {1, 2, 2, 4, 4};

        obj.sort(input);
        int[] actual = input;

        assertArrayEquals(expected, actual);
    }

    @Test
    void testNullArray() {
        BubbleSort obj = new BubbleSort();

        assertThrows(IllegalArgumentException.class, () -> {
            obj.sort(null);
        });
    }
}
