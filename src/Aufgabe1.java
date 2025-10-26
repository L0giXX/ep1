/*
    Aufgabe 1) Verschachtelte Schleifen - Optische Täuschung
*/

import codedraw.CodeDraw;
import codedraw.Palette;

public class Aufgabe1 {

    public static void main(String[] args) {
        int pixelWidth = 600;
        int pixelHeight = 400;
        CodeDraw cd = new CodeDraw(pixelWidth,pixelHeight);

        int quadrantLength = 40;
        int rows = pixelHeight / 40; // 10
        int columns = pixelWidth / 40; // 15

        for (int i = 0; i < rows; i++) {
            if (i != 0) {
                cd.setColor(Palette.GRAY);
                cd.setLineWidth(2);
                cd.drawLine(0, i * quadrantLength, pixelWidth, i*quadrantLength);
            }
            for (int j = 0; j < columns; j++) {
                if (i % 2 == 0  && j % 2 == 0) {
                    cd.setColor(Palette.BLACK);
                    cd.fillSquare(j * quadrantLength + 20, i * quadrantLength, quadrantLength);
                }
                if (i % 2 != 0  && j % 2 == 0) {
                    cd.setColor(Palette.BLACK);
                    cd.fillSquare(j * quadrantLength + 10, i * quadrantLength, quadrantLength);
                }
            }
        }
        cd.show();
    }
}
