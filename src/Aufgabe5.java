/*
    Aufgabe 4) Quadrate => Rekursiv
*/

import codedraw.*;

import java.awt.*;

public class Aufgabe5 {

    private static void drawRecursiveSquares(CodeDraw myDrawObj, int x, int y, int s) {
        if (s < 4) {
            return;
        }

        // neuer Mittelpunkt des nächsten Quadrats
        // neue Seitenlänge
        int half = s / 2;

        drawRecursiveSquares(myDrawObj, x + half, y - half, half); // rechts oben
        drawRecursiveSquares(myDrawObj, x + half, y + half, half); // rechts unten
        drawRecursiveSquares(myDrawObj, x - half, y - half, half); // links oben
        drawRecursiveSquares(myDrawObj, x - half, y + half, half); // links unten

        // Codedraw verwendet linke obere Ecke für das Zeichnen von Objekten
        // zB: statt (256,256) muss (128,128) als x,y Koordinate verwendet werden um das Quadrat in der Mitte zu zeichnen
        int squareX = x - s / 2;
        int squareY = y - s / 2;

        myDrawObj.setColor(Color.YELLOW);
        myDrawObj.fillSquare(squareX, squareY, s);
        myDrawObj.setColor(Color.BLACK);
        myDrawObj.drawSquare(squareX, squareY, s);
    }


    public static void main(String[] args) {
        CodeDraw cd = new CodeDraw(512, 512);
        drawRecursiveSquares(cd, 256, 256, 256);

        cd.show();
    }
}
