/*
    Aufgabe 1) Zweidimensionale Arrays
*/

import java.util.Arrays;

public class Aufgabe1 {

    private static void changeRows(int[][] workArray) {
        int len0 = workArray[0].length;
        int len1 = workArray[1].length;
        int len2 = workArray[2].length;

        if (len0 == len1 && len1 == len2) {
            return;
        }

        int minIndex = 0;
        int minLen = len0;

        if (len1 < minLen && len1 <= len2) {
            minIndex = 1;
            minLen = len1;
        }

        if (len2 < minLen) {
            minIndex = 2;
            minLen = len2;
        }

        int maxIndex = 0;
        int maxLen = len0;

        if (len1 > maxLen && len1 >= len2) {
            maxIndex = 1;
            maxLen = len1;
        }

        if (len2 > maxLen) {
            maxIndex = 2;
            maxLen = len2;
        }

        int[] shortest = workArray[minIndex];
        int[] longest = workArray[maxIndex];

        int[] middle = new int[shortest.length + longest.length];
        System.arraycopy(shortest, 0, middle, 0, shortest.length);
        System.arraycopy(longest, 0, middle, shortest.length, longest.length);

        workArray[0] = shortest;
        workArray[1] = middle;
        workArray[2] = longest;

    }

    //Vorgegebene Methode - BITTE NICHT VERÄNDERN!
    private static void printArray(int[][] inputArray) {
        if (inputArray != null) {
            for (int i = 0; i < inputArray.length; i++) {
                for (int j = 0; j < inputArray[i].length; j++) {
                    System.out.print(inputArray[i][j] + "\t");
                }
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {

        System.out.println("Test changeRows:");
        System.out.println("-----");
        int[][] array1 = new int[][]{{1, 6, 9, 5}, {7, 3, 2}, {4, 8}};
        System.out.println("Before:");
        printArray(array1);
        int[] referenceCheck = array1[0];
        changeRows(array1);
        assert referenceCheck == array1[2] : "No reference copy!";
        assert (Arrays.deepEquals(array1, new int[][]{{4, 8}, {4, 8, 1, 6, 9, 5}, {1, 6, 9, 5}}));
        System.out.println("-----");
        System.out.println("After:");
        printArray(array1);
        System.out.println("-----");

        System.out.println("-----");
        array1 = new int[][]{{7, 8}, {2, 4, 6}, {1, 2, 3, 4}};
        System.out.println("Before:");
        printArray(array1);
        changeRows(array1);
        assert (Arrays.deepEquals(array1, new int[][]{{7, 8}, {7, 8, 1, 2, 3, 4}, {1, 2, 3, 4}}));
        System.out.println("-----");
        System.out.println("After:");
        printArray(array1);
        System.out.println("-----");

        array1 = new int[][]{{1, 3, 5}, {2}, {2, 4}};
        System.out.println("Before:");
        printArray(array1);
        changeRows(array1);
        assert (Arrays.deepEquals(array1, new int[][]{{2}, {2, 1, 3, 5}, {1, 3, 5}}));
        System.out.println("-----");
        System.out.println("After:");
        printArray(array1);
        System.out.println("-----");

        array1 = new int[][]{{1, 2, 3}, {1, 1}, {2, 1, 2, 1}};
        System.out.println("Before:");
        printArray(array1);
        changeRows(array1);
        assert (Arrays.deepEquals(array1, new int[][]{{1, 1}, {1, 1, 2, 1, 2, 1}, {2, 1, 2, 1}}));
        System.out.println("-----");
        System.out.println("After:");
        printArray(array1);
        System.out.println("-----");

        array1 = new int[][]{{3, 4, 1}, {2, 3, 3}, {1, 2, 5}};
        System.out.println("Before:");
        printArray(array1);
        changeRows(array1);
        assert (Arrays.deepEquals(array1, new int[][]{{3, 4, 1}, {2, 3, 3}, {1, 2, 5}}));
        System.out.println("-----");
        System.out.println("After:");
        printArray(array1);
        System.out.println("-----");

        array1 = new int[][]{{3, 4, 5}, {6, 7, 8}, {1, 2}};
        System.out.println("Before:");
        printArray(array1);
        changeRows(array1);
        assert (Arrays.deepEquals(array1, new int[][]{{1, 2}, {1, 2, 3, 4, 5}, {3, 4, 5}}));
        System.out.println("-----");
        System.out.println("After:");
        printArray(array1);
        System.out.println("-----");

    }
}
