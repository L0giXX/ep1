/*
    Aufgabe 3) Simulation mit Schleifen
*/

import codedraw.CodeDraw;
import codedraw.Palette;

public class Aufgabe3 {

    public static void main(String[] args) {
        double numNests = 50;
        double numBears = 10;
        double maxCap = 100;
        double r = 0.8;
        double k = 0.045;
        double b = 0.17;
        double m = 0.12;
        double dt = 0.1;

        for (int i = 1; i <= 1000; i++) {
            double freeCap = maxCap - numNests;
            // temporäre Variablen damit die korrekten numNests und numBears verwendet werden
            double tempNests = ((1 / maxCap) * freeCap * r * numNests - k * numNests * numBears) * dt;
            double tempBears = (b * k * numNests * numBears - m * numBears) * dt;
            numNests += tempNests;
            numBears += tempBears;

            System.out.format("Iteration: %d | numNests: %.2f | numBears: %.2f%n", i, numNests, numBears);

            int maxNests = (int) Math.round(numNests * 2);
            if (maxNests > 100) {
                maxNests = 100;
            }
            for (int j = 0; j < maxNests; j++) {
                System.out.print("#");
            }
            System.out.println();

            int maxBears = (int) Math.round(numBears * 4);
            if (maxBears > 100) {
                maxBears = 100;
            }
            for (int j = 0; j < maxBears; j++) {
                System.out.print("B");
            }
            System.out.println();
        }

    }
}
