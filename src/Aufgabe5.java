import codedraw.CodeDraw;
import codedraw.Palette;
import codedraw.TextFormat;
import codedraw.TextOrigin;

import java.awt.*;
import java.util.Scanner;

/*
    Aufgabe 5) Kreativaufgabe
*/
public class Aufgabe5 {
    private static void drawChessboard(CodeDraw cd, String startingField) {
        int size = 50;
        for (int i = 1; i <= 8; i++) {
            for (int j = 1; j <= 8; j++) {
                if ((i + j) % 2 == 0) {
                    if (startingField.equals("w")) {
                        cd.setColor(Palette.CORNSILK);
                    } else {
                        cd.setColor(Palette.SANDY_BROWN);
                    }
                    cd.fillSquare(size * i, size * j, size);
                } else if ((i + j) % 2 != 0) {
                    if (startingField.equals("w")) {
                        cd.setColor(Palette.SANDY_BROWN);
                    } else {
                        cd.setColor(Palette.CORNSILK);
                    }
                    cd.fillSquare(size * i, size * j, size);
                }
            }
        }
    }

    private static void labelling(CodeDraw cd) {
        TextFormat tf = cd.getTextFormat();
        tf.setTextOrigin(TextOrigin.CENTER);
        cd.setTextFormat(tf);
        int size = 50;
        cd.setColor(Palette.BLACK);
        // top
        for (int i = 1; i <= 8; i++) {
            int decimal = i + 96;
            char ascii = (char) decimal;
            cd.drawText(size * i + size / 2.0, 25, String.valueOf(ascii));
        }
        // left
        for (int i = 1; i <= 8; i++) {
            cd.drawText(25, size * i + size / 2.0, String.valueOf(i));
        }
        // bottom
        for (int i = 1; i <= 8; i++) {
            int decimal = i + 96;
            char ascii = (char) decimal;
            cd.drawText(size * i + size / 2.0, 475, String.valueOf(ascii));
        }
        // right
        for (int i = 1; i <= 8; i++) {
            cd.drawText(475, size * i + size / 2.0, String.valueOf(i));
        }
    }

    private static void drawPieces(CodeDraw cd, String startingField) {
        // https://en.wikipedia.org/wiki/Chess_symbols_in_Unicode
        int size = 50;
        int whiteMainRow, whitePawnRow, blackMainRow, blackPawnRow;

        TextFormat tf = cd.getTextFormat();
        tf.setTextOrigin(TextOrigin.CENTER);
        tf.setFontSize(24);
        cd.setTextFormat(tf);

        if (startingField.equals("w")) {
            whiteMainRow = 8;
            whitePawnRow = 7;
            blackMainRow = 1;
            blackPawnRow = 2;
        } else {
            whiteMainRow = 1;
            whitePawnRow = 2;
            blackMainRow = 8;
            blackPawnRow = 7;
        }

        // Bauern
        for (int j = 1; j <= 8; j++) {
            cd.drawText(j * size + size / 2.0, whitePawnRow * size + size / 2.0, "♙");
        }
        // Türme
        cd.drawText(size + size / 2.0, whiteMainRow * size + size / 2.0, "♖");
        cd.drawText(8 * size + size / 2.0, whiteMainRow * size + size / 2.0, "♖");
        // Pferde
        cd.drawText(2 * size + size / 2.0, whiteMainRow * size + size / 2.0, "♘");
        cd.drawText(7 * size + size / 2.0, whiteMainRow * size + size / 2.0, "♘");
        // Läufer
        cd.drawText(3 * size + size / 2.0, whiteMainRow * size + size / 2.0, "♗");
        cd.drawText(6 * size + size / 2.0, whiteMainRow * size + size / 2.0, "♗");
        // Königin
        cd.drawText(4 * size + size / 2.0, whiteMainRow * size + size / 2.0, "♕");
        // König
        cd.drawText(5 * size + size / 2.0, whiteMainRow * size + size / 2.0, "♔");

        // Bauern
        for (int j = 1; j <= 8; j++) {
            cd.drawText(j * size + size / 2.0, blackPawnRow * size + size / 2.0, "♟");
        }
        // Türme
        cd.drawText(size + size / 2.0, blackMainRow * size + size / 2.0, "♜");
        cd.drawText(8 * size + size / 2.0, blackMainRow * size + size / 2.0, "♜");
        // Pferde
        cd.drawText(2 * size + size / 2.0, blackMainRow * size + size / 2.0, "♞");
        cd.drawText(7 * size + size / 2.0, blackMainRow * size + size / 2.0, "♞");
        // Läufer
        cd.drawText(3 * size + size / 2.0, blackMainRow * size + size / 2.0, "♝");
        cd.drawText(6 * size + size / 2.0, blackMainRow * size + size / 2.0, "♝");
        // Königin
        cd.drawText(4 * size + size / 2.0, blackMainRow * size + size / 2.0, "♛");
        // König
        cd.drawText(5 * size + size / 2.0, blackMainRow * size + size / 2.0, "♚");

    }

    public static void main(String[] args) {
        int canvasSize = 500;
        int chessboardSize = canvasSize - 100;
        int size = chessboardSize / 8;
        String input;
        CodeDraw cd = new CodeDraw(canvasSize, canvasSize);

        Scanner sc = new Scanner(System.in);
        System.out.print("Ist deine Königin auf weiß [w] oder schwarz[s]: ");
        input = sc.next();

        while (!input.equals("w") && !input.equals("s")) {
            System.out.print("Falsche Eingabe [w] oder [s], probiere es erneut: ");
            input = sc.next();
        }

        cd.setColor(Palette.BLACK);
        cd.setLineWidth(4);
        cd.drawRectangle(size, size, chessboardSize, chessboardSize);
        drawChessboard(cd, input);
        labelling(cd);
        drawPieces(cd, input);

        cd.show();
    }
}
