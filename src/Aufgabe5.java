/*
    Aufgabe 5) Schleifen und Zeichnen innerhalb des CodeDraw-Fensters
*/

import codedraw.CodeDraw;
import codedraw.Palette;

public class Aufgabe5 {

    public static void main(String[] args) {
        double n = 15.0;
        int pixelWidth = 300;
        int pixelHeight = 300;
        CodeDraw cd = new CodeDraw(pixelWidth, pixelHeight);
        int blueLineWidth = 2;
        int redLineWidth = 4;
        double height = pixelHeight / n;
        double width = pixelWidth / n;

        // Rote Quadrate
        for (int i = 0; i < n; i++) {
            cd.setColor(Palette.RED);
            cd.setLineWidth(redLineWidth);
            cd.drawRectangle(i * width, i * height, width, height);
        }

        // Blaue Quadrate links
        for (int i = 1; i < n; i++) {
            cd.setColor(Palette.BLUE);
            cd.setLineWidth(blueLineWidth);
            cd.drawRectangle(0, i * height, width, height);
        }

        // Blaue Quadrate rechts
        for (int i = 0; i < n - 1; i++) {
            cd.setColor(Palette.BLUE);
            cd.setLineWidth(blueLineWidth);
            cd.drawRectangle(pixelWidth - width, i * height, width, height);
        }
        cd.show();
    }
}
