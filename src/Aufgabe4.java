/*
    Aufgabe 4) CodeDraw Bibliothek und Schleifen
*/

import codedraw.CodeDraw;
import codedraw.Palette;

public class Aufgabe4 {

    public static void main(String[] args) {

        int pixelWidth = 500;
        int pixelHeight = 500;
        CodeDraw myDrawObj = new CodeDraw(pixelWidth, pixelHeight);

        int numLinesQuadrant = 5;
        // numLinesQuadrant = 2;
        // numLinesQuadrant = 11;
        // numLinesQuadrant = 21;
        // numLinesQuadrant = 50;
        // numLinesQuadrant = 100;

        myDrawObj.setCanvasPositionX(600);
        myDrawObj.setCanvasPositionX(100);

        for (int i = 0; i < numLinesQuadrant; i++) {
            //Green quadrant top left
            myDrawObj.setColor(Palette.GREEN);
            myDrawObj.drawLine(i * (pixelWidth / 2.0 / numLinesQuadrant), pixelHeight / 2.0, pixelWidth / 2.0, pixelHeight / 2.0 - ((i + 1) * (pixelHeight / 2.0 / numLinesQuadrant)));

            myDrawObj.setColor(Palette.ORANGE);
            myDrawObj.drawLine(i * (pixelWidth / 2.0 / numLinesQuadrant), pixelHeight / 2.0, pixelWidth / 2.0, pixelHeight / 2.0 - ((-i - 1) * (pixelHeight / 2.0 / numLinesQuadrant)));

            // startX auf positive x Achse verschieben, y Achse korrigieren: y0=5, y1=4,...
            myDrawObj.setColor(Palette.CYAN);
            myDrawObj.drawLine((i + numLinesQuadrant + 1) * (pixelWidth / 2.0 / numLinesQuadrant), pixelHeight / 2.0, pixelWidth / 2.0, pixelHeight / 2.0 - ((numLinesQuadrant - i) * (pixelHeight / 2.0 / numLinesQuadrant)));

            myDrawObj.setColor(Palette.MAGENTA);
            myDrawObj.drawLine((i + numLinesQuadrant + 1) * (pixelWidth / 2.0 / numLinesQuadrant), pixelHeight / 2.0, pixelWidth / 2.0, pixelHeight / 2.0 - ((-numLinesQuadrant + i) * (pixelHeight / 2.0 / numLinesQuadrant)));
        }

        myDrawObj.setLineWidth(2);
        myDrawObj.setColor(Palette.BLACK);
        myDrawObj.drawLine(pixelWidth / 2.0, 0, pixelWidth / 2.0, pixelHeight);//vertical line
        myDrawObj.drawLine(0, pixelHeight / 2.0, pixelWidth, pixelHeight / 2.0);//horizontal line

        myDrawObj.show();
    }
}
