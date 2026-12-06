/*
    Aufgabe 3) Zweidimensionale Arrays - Sortieren und Filtern
*/
public class Aufgabe3 {

    private static double[][] genCircleFilter(int n, double radius) {
        if (n % 2 == 0 || n < 1) {
            return null;
        }
        double[][] arr = new double[n][n];
        int center = n / 2;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                double distance = Math.sqrt(Math.pow(j - center, 2) + Math.pow(i - center, 2));
                if (distance < radius) {
                    arr[i][j] = 1.00;
                } else {
                    arr[i][j] = 0.00;
                }
            }
        }
        return arr;
    }

    private static double[][] applyFilter(double[][] workArray, double[][] filterArray) {
        double[][] arr = new double[workArray.length][workArray[0].length];
        int center = filterArray.length / 2;
        int rows = workArray.length;
        int cols = workArray[0].length;
        int rowCounter = 0;
        int colCounter = 0;
        double sum;

        while (rowCounter + filterArray.length <= rows) {
            while (colCounter + filterArray.length <= cols) {
                sum = 0;
                for (int i = 0; i < filterArray.length; i++) {
                    for (int j = 0; j < filterArray.length; j++) {
                        sum += workArray[rowCounter + i][colCounter + j] * filterArray[i][j];
                    }
                }
                arr[center + rowCounter][center + colCounter] = sum;
                colCounter++;
            }
            rowCounter++;
            colCounter = 0;
        }
        return arr;
    }

    private static void print(double[][] workArray) {
        if (workArray != null) {
            for (int y = 0; y < workArray.length; y++) {
                for (int x = 0; x < workArray[y].length; x++) {
                    System.out.printf("%.2f", workArray[y][x]);
                    System.out.print("\t");
                }
                System.out.println();
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        double[][] myResultArray;

        double[][] myFilter1 = genCircleFilter(3, 1.2);
        System.out.println("Output -> myFilter1 (genCircleFilter mit size = 3 und radius = 1.2):");
        print(myFilter1);

        double[][] myFilter2 = genCircleFilter(7, 2.5);
        System.out.println("Output -> myFilter2 (genCircleFilter mit size = 7 und radius = 2.5):");
        print(myFilter2);

        double[][] myArray1 = {{0, 0, 0, 0, 0}, {0, 1, 1, 1, 0}, {0, 2, 2, 2, 0}, {0, 3, 3, 3, 0}, {0, 0, 0, 0, 0}};
        System.out.println("Output -> myArray1:");
        print(myArray1);

        myResultArray = applyFilter(myArray1, myFilter1);
        System.out.println("Output -> myFilter1 applied to myArray1:");
        print(myResultArray);

        myResultArray = applyFilter(myArray1, myFilter2);
        System.out.println("Output -> myFilter2 applied to myArray1:");
        print(myResultArray);

        //Beispiel aus Aufgabenblatt
        double[][] myArray3 = {{0, 1, 2, 3}, {4, 5, 6, 7}, {8, 9, 10, 11}};
        double[][] myFilter3 = {{1, 0, 0}, {1, 2, 0}, {0, 0, 3}};
        System.out.println("Output -> myArray3:");
        print(myArray3);
        System.out.println("Output -> myFilter3:");
        print(myFilter3);
        myResultArray = applyFilter(myArray3, myFilter3);
        System.out.println("Output -> myFilter3 applied to myArray3:");
        print(myResultArray);

        double[][] myArray4 = {{0, 0, 0, 0, 0}, {0, 0, 0, 0, 0}, {0, 1, 2, 3, 0}, {0, 0, 0, 0, 0}, {0, 0, 0, 0, 0}};
        double[][] myFilter4 = {{0.00, 0.00, 0.00}, {0.00, 0.00, 0.00}, {0.00, 0.50, 0.00}};
        System.out.println("Output -> myArray4:");
        print(myArray4);
        myResultArray = applyFilter(myArray4, myFilter4);
        System.out.println("Output -> myFilter4 applied to myArray4:");
        print(myResultArray);
    }
}
