/*
    Aufgabe 3) Simulation mit Schleifen
*/

import codedraw.CodeDraw;
import codedraw.Palette;

public class Aufgabe3 {

    public static void main(String[] args) {
        double numNests = 50.0;
        double numBears = 10.0;
        double maxCap = 100.0;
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

            System.out.print("Iteration: " + i + " | numNests: ");
            System.out.format("%.2f", numNests);
            System.out.print(" | numBears: ");
            System.out.format("%.2f%n", numBears);
            for (int j = 0; j < Math.round(numNests * 2); j++) {
                System.out.print("#");
            }
            System.out.println();
            for (int j = 0; j < Math.round(numBears * 4); j++) {
                System.out.print("B");
            }
            System.out.println();
        }

    }
}
