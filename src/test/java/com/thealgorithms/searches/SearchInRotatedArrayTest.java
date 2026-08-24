package com.thealgorithms.searches;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SearchInRotatedArrayTest {

    @Test
    void testTargetFound() {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};

        assertEquals(4, SearchInRotatedArray.search(nums, 0));
    }

    @Test
    void testTargetNotFound() {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};

        assertEquals(-1, SearchInRotatedArray.search(nums, 3));
    }

    @Test
    void testSortedArray() {
        int[] nums = {1, 2, 3, 4, 5};

        assertEquals(2, SearchInRotatedArray.search(nums, 3));
    }

    @Test
    void testSingleElementFound() {
        int[] nums = {5};

        assertEquals(0, SearchInRotatedArray.search(nums, 5));
    }

    @Test
    void testSingleElementNotFound() {
        int[] nums = {5};

        assertEquals(-1, SearchInRotatedArray.search(nums, 3));
    }

    @Test
    void testEmptyArray() {
        int[] nums = {};

        assertEquals(-1, SearchInRotatedArray.search(nums, 3));
    }

    @Test
    void testNullArray() {
        assertEquals(-1, SearchInRotatedArray.search(null, 3));
    }

    @Test
    void testTargetAtBeginning() {
        int[] nums = {6, 7, 0, 1, 2, 4, 5};

        assertEquals(2, SearchInRotatedArray.search(nums, 0));
    }

    @Test
    void testTargetAtEnd() {
        int[] nums = {6, 7, 0, 1, 2, 4, 5};

        assertEquals(6, SearchInRotatedArray.search(nums, 5));
    }
}