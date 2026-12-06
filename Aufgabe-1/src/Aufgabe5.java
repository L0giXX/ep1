/*
    Aufgabe 5) Schleifen und Zeichnen innerhalb des CodeDraw-Fensters
*/

import codedraw.CodeDraw;
import codedraw.Palette;

public class Aufgabe5 {

    public static void main(String[] args) {
        int n = 5;

        if (n < 5 || n > 19 || n % 2 == 0) {
            System.out.println("Error: n=" + n + " => n muss ungerade und zwischen 5 und 19 sein!");
        } else {
            int pixelWidth = 300;
            int pixelHeight = 300;
            CodeDraw cd = new CodeDraw(pixelWidth, pixelHeight);
            double height = (double) pixelHeight / n;
            double width = (double) pixelWidth / n;

            // Rote Quadrate
            for (int i = 0; i < n; i++) {
                cd.setColor(Palette.RED);
                cd.setLineWidth(4);
                cd.drawRectangle(i * width, i * height, width, height);
            }

            // Blaue Quadrate links
            for (int i = 1; i < n; i++) {
                cd.setColor(Palette.BLUE);
                cd.setLineWidth(2);
                cd.drawRectangle(0, i * height, width, height);
            }

            // Blaue Quadrate rechts
            for (int i = 0; i < n - 1; i++) {
                cd.setColor(Palette.BLUE);
                cd.setLineWidth(2);
                cd.drawRectangle(pixelWidth - width, i * height, width, height);
            }
            cd.show();
        }
    }
}
