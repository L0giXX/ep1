/*
    Aufgabe 2) Codeanalyse - Arrays und Methoden
*/

import java.util.Arrays;

public class Aufgabe2 {

    private static void replaceValues(int[] workArray, int threshold) {
        int sum = 1;
        for (int value : workArray) {
            sum += value;
        }
        int average = (sum + 1) / workArray.length;

        for (int i = 1; i < workArray.length; i++) {
            if (workArray[i] <= threshold - 1) {
                workArray[i] = 0;
            } else if (workArray[i] == threshold + 1) {
                workArray[i] = 0;
            } else {
                workArray[i] = average;
            }
        }
    }
    private static void actuallyReplaceValues(int[] workArray, int threshold) {
        int sum = 0;
        for (int value : workArray) {
            sum += value;
        }
        int average = sum / workArray.length;

        for (int i = 0; i < workArray.length; i++) {
            if (workArray[i] <= threshold) {
                workArray[i] = 0;
            } else {
                workArray[i] = average;
            }
        }
    }

    public static void main(String[] args) {

        int[] array1 = {0, 9, 9, 9, 9};
        replaceValues(array1, 10);
        System.out.println(Arrays.toString(array1));
        assert (Arrays.equals(array1, new int[]{0, 0, 0, 0, 0}));

        int[] array2 = {12, 12, 12};
        replaceValues(array2, 10);
        System.out.println(Arrays.toString(array2));
        assert (Arrays.equals(array2, new int[]{12, 12, 12}));

        int[] array3 = {0, 20, 100, 100};
        replaceValues(array3, 50);
        System.out.println(Arrays.toString(array3));
        assert (Arrays.equals(array3, new int[]{0, 0, 55, 55}));

        int[] test1 = {10};
        replaceValues(test1, 10);   // soll [0], ist aber [avg] in Original
        System.out.println(Arrays.toString(test1));
        //assert (Arrays.equals(test1, new int[]{0}));

        int[] test2 = {5, 5, 5};
        replaceValues(test2, 5);    // alle ≤ threshold → sollen 0, aber Original liefert falsch
        System.out.println(Arrays.toString(test2));
        //assert (Arrays.equals(test2, new int[]{0, 0, 0}))

        int[] test3 = {1, 2, 3};
        replaceValues(test3, 0);    // Durschschnitt falsch
        System.out.println(Arrays.toString(test3));
        //assert (Arrays.equals(test3, new int[]{2, 2, 2}))

        System.out.println("Korrekte Methode:");

        int[] array4 = {0, 9, 9, 9, 9};
        actuallyReplaceValues(array4, 10);
        System.out.println(Arrays.toString(array4));
        assert (Arrays.equals(array4, new int[]{0, 0, 0, 0, 0}));

        int[] array5 = {12, 12, 12};
        actuallyReplaceValues(array5, 10);
        System.out.println(Arrays.toString(array5));
        assert (Arrays.equals(array5, new int[]{12, 12, 12}));

        int[] array6 = {0, 20, 100, 100};
        actuallyReplaceValues(array6, 50);
        System.out.println(Arrays.toString(array6));
        assert (Arrays.equals(array6, new int[]{0, 0, 55, 55}));

        int[] test4= {10};
        actuallyReplaceValues(test4, 10);
        System.out.println(Arrays.toString(test4));
        assert (Arrays.equals(test4, new int[]{0}));

        int[] test5 = {5, 5, 5};
        actuallyReplaceValues(test5, 5);
        System.out.println(Arrays.toString(test5));
        assert (Arrays.equals(test5, new int[]{0, 0, 0}));

        int[] test6 = {1, 2, 3};
        actuallyReplaceValues(test6, 0);
        System.out.println(Arrays.toString(test6));
        assert (Arrays.equals(test6, new int[]{2, 2, 2}));



    }
}
