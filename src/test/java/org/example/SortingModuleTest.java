package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

/**
 * Headless tests for the sorting logic in {@link SortingModule}.
 *
 * <p>The module is a Swing panel, so the test subclass overrides the
 * animation hooks ({@code safeSleep}, {@code updateHUD}, {@code refreshView})
 * to no-ops. That lets the protected sort methods run instantly without a
 * display. No window is created.
 *
 * <p>Note: the other modules (graph traversal, BST/heap, stack/queue,
 * linked list) keep their logic private and intertwined with animation
 * threads and repaint calls, with no accessors to assert on, so they are
 * not unit-tested here yet. Extracting that logic into plain classes is
 * the natural next step before adding tests for them.
 */
class SortingModuleTest {

    private SortingModule testModule;
    private final int[] unsortedArray = {45, 12, 89, 34, 7, 66, 23};
    private final int[] expectedSortedArray = {7, 12, 23, 34, 45, 66, 89};

    @BeforeEach
    void setUp() {
        // Instantiate a headless test subclass that overrides animation speeds and visual calls
        testModule = new SortingModule() {
            @Override
            protected void safeSleep() throws InterruptedException {
                // Instantly return - bypassing delays during unit testing
            }

            @Override
            protected void updateHUD(int codeLine, String commentary) {
                // Headless mock - do nothing
            }

            @Override
            protected void refreshView() {
                // Headless mock - do nothing
            }
        };
    }

    /** Runs one named algorithm against a copy of {@code input} and returns the result. */
    private int[] runSort(String algorithm, int[] input) throws InterruptedException {
        int[] target = input.clone();
        testModule.setArray(target);
        switch (algorithm) {
            case "bubble" -> testModule.bubbleSort();
            case "selection" -> testModule.selectionSort();
            case "insertion" -> testModule.insertionSort();
            case "merge" -> testModule.mergeSort(0, target.length - 1);
            case "quick" -> testModule.quickSort(0, target.length - 1);
            default -> throw new IllegalArgumentException("Unknown algorithm: " + algorithm);
        }
        return testModule.getArray();
    }

    private static final String[] ALL_ALGORITHMS =
            {"bubble", "selection", "insertion", "merge", "quick"};

    /** Asserts every algorithm turns {@code input} into its sorted form. */
    private void assertAllAlgorithmsSort(int[] input) throws InterruptedException {
        int[] expected = input.clone();
        Arrays.sort(expected);
        for (String algorithm : ALL_ALGORITHMS) {
            assertArrayEquals(expected, runSort(algorithm, input),
                    algorithm + " sort failed for input " + Arrays.toString(input));
        }
    }

    @Test
    void testBubbleSortCorrectness() throws InterruptedException {
        testModule.setArray(unsortedArray.clone());
        testModule.bubbleSort();
        assertArrayEquals(expectedSortedArray, testModule.getArray(), "Bubble Sort failed programmatic validation.");
    }

    @Test
    void testSelectionSortCorrectness() throws InterruptedException {
        testModule.setArray(unsortedArray.clone());
        testModule.selectionSort();
        assertArrayEquals(expectedSortedArray, testModule.getArray(), "Selection Sort failed programmatic validation.");
    }

    @Test
    void testInsertionSortCorrectness() throws InterruptedException {
        testModule.setArray(unsortedArray.clone());
        testModule.insertionSort();
        assertArrayEquals(expectedSortedArray, testModule.getArray(), "Insertion Sort failed programmatic validation.");
    }

    @Test
    void testMergeSortCorrectness() throws InterruptedException {
        int[] target = unsortedArray.clone();
        testModule.setArray(target);
        testModule.mergeSort(0, target.length - 1);
        assertArrayEquals(expectedSortedArray, testModule.getArray(), "Merge Sort failed programmatic validation.");
    }

    @Test
    void testQuickSortCorrectness() throws InterruptedException {
        int[] target = unsortedArray.clone();
        testModule.setArray(target);
        testModule.quickSort(0, target.length - 1);
        assertArrayEquals(expectedSortedArray, testModule.getArray(), "Quick Sort failed programmatic validation.");
    }

    @Test
    void testEdgeCaseEmptyAndSingleElementArrays() throws InterruptedException {
        // Single element validation matrix
        int[] singleItem = {42};
        testModule.setArray(singleItem);
        testModule.quickSort(0, singleItem.length - 1);
        assertArrayEquals(new int[]{42}, testModule.getArray(), "Sorting algorithms should gracefully handle single element structures.");
    }

    @Test
    void testEdgeCaseIdenticalElements() throws InterruptedException {
        int[] identicalItems = {5, 5, 5, 5};
        testModule.setArray(identicalItems);
        testModule.bubbleSort();
        assertArrayEquals(new int[]{5, 5, 5, 5}, testModule.getArray(), "Sorting algorithms should handle collections containing uniform value distributions.");
    }

    // --- Edge cases across every algorithm ---

    @Test
    void emptyArrayIsHandledByEveryAlgorithm() throws InterruptedException {
        assertAllAlgorithmsSort(new int[]{});
    }

    @Test
    void singleElementIsHandledByEveryAlgorithm() throws InterruptedException {
        assertAllAlgorithmsSort(new int[]{42});
    }

    @Test
    void twoElementsInBothOrders() throws InterruptedException {
        assertAllAlgorithmsSort(new int[]{1, 2});
        assertAllAlgorithmsSort(new int[]{2, 1});
        assertAllAlgorithmsSort(new int[]{7, 7});
    }

    @Test
    void alreadySortedArrayStaysSorted() throws InterruptedException {
        assertAllAlgorithmsSort(new int[]{1, 2, 3, 4, 5, 6, 7, 8});
    }

    @Test
    void reverseSortedArrayIsSorted() throws InterruptedException {
        assertAllAlgorithmsSort(new int[]{89, 66, 45, 34, 23, 12, 7});
    }

    @Test
    void duplicatesArePreservedAndSorted() throws InterruptedException {
        assertAllAlgorithmsSort(new int[]{5, 1, 5, 3, 1, 5, 3});
    }

    @Test
    void negativeAndZeroValuesAreSorted() throws InterruptedException {
        assertAllAlgorithmsSort(new int[]{0, -3, 17, -42, 8, 0, -3});
    }

    @Test
    void largerDeterministicArrayMatchesArraysSort() throws InterruptedException {
        // Fixed pseudo-random-looking data (no Random, so the test is stable).
        int[] input = new int[100];
        for (int i = 0; i < input.length; i++) {
            input[i] = (i * 37 + 11) % 101 - 50;
        }
        assertAllAlgorithmsSort(input);
    }

    @Test
    void sortingDoesNotChangeLengthOrLoseElements() throws InterruptedException {
        int[] input = {9, -1, 9, 0, 4, 4, 23, -7};
        for (String algorithm : ALL_ALGORITHMS) {
            int[] result = runSort(algorithm, input);
            assertEquals(input.length, result.length,
                    algorithm + " sort changed the array length");
            int[] expected = input.clone();
            Arrays.sort(expected);
            assertArrayEquals(expected, result,
                    algorithm + " sort lost or invented elements");
        }
    }
}
