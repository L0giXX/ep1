/*
    Aufgabe 4) Zweidimensionale Arrays und CodeDraw - "Schwärzen ähnlicher Bildbereiche"
*/

import codedraw.CodeDraw;
import codedraw.Palette;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;

public class Aufgabe4 {

    // converts BufferedImage object to a grayscale array
    private static int[][] convertImg2Array(BufferedImage img) {
        int width = img.getWidth();
        int height = img.getHeight();
        int[][] imgArray = new int[height][width];
        Color tempColor;

        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                tempColor = new Color(img.getRGB(col, row));
                imgArray[row][col] = (int) (tempColor.getRed() * 0.3 + tempColor.getGreen() * 0.59 + tempColor.getBlue() * 0.11);
            }

        }
        return imgArray;
    }

    //draws the image array to the canvas
    private static void drawImage(int[][] imgArray) {
        CodeDraw cd = new CodeDraw(Math.max(imgArray[0].length, 150), Math.max(imgArray.length, 150));

        for (int y = 0; y < imgArray.length; y++) {
            for (int x = 0; x < imgArray[y].length; x++) {
                cd.setPixel(x, y, Palette.fromGrayscale(imgArray[y][x]));
            }
        }
        cd.show();
    }

    private static int[][] blackenSimilarRegions(int[][] imgArray, int rowStart, int rowEnd, int colStart, int colEnd, double threshold) {
        int templateH = rowEnd - rowStart + 1;
        int templateW = colEnd - colStart + 1;
        int rows = imgArray.length;
        int cols = imgArray[0].length;
        int rowCounter = 0;
        int colCounter = 0;
        double sum;

        int[][] arr = new int[rows][cols];
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                arr[row][col] = imgArray[row][col];
            }
        }

        // Template
        int[][] template = new int[templateH][templateW];
        for (int i = 0; i < templateH; i++) {
            for (int j = 0; j < templateW; j++) {
                template[i][j] = imgArray[rowStart + i][colStart + j];
            }
        }

        while (rowCounter + templateH <= rows) {
            while (colCounter + templateW <= cols) {
                sum = 0;
                for (int i = 0; i < templateH; i++) {
                    for (int j = 0; j < templateW; j++) {
                        sum += Math.pow(imgArray[rowCounter + i][colCounter + j] - template[i][j], 2);
                    }
                }

                if (sum < threshold) {
                    for (int i = 0; i < templateH; i++) {
                        for (int j = 0; j < templateW; j++) {
                            arr[rowCounter + i][colCounter + j] = 0; // 0 = schwarz
                        }
                    }
                }
                colCounter++;
            }
            rowCounter++;
            colCounter = 0;
        }

        return arr;
    }


    public static void main(String[] args) {

        String fileName = "./src/page4.png";
        BufferedImage img = null;
        // try to open image file
        try {
            img = ImageIO.read(new File(fileName));
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        int[][] imgArray = convertImg2Array(img);
        for (int i = 0; i < imgArray.length; i++) {
            System.out.println(Arrays.toString(imgArray[i]));
        }

        //blacken the "g"
        int[][] resultImg = blackenSimilarRegions(imgArray, 148, 158, 321, 328, 1e5);

        //blacken the "while"
        //int[][] resultImg = blackenSimilarRegions(imgArray, 214, 230, 233, 270, 1e6);

        //binarize by comparing to a single black pixel region
        //int[][] resultImg = blackenSimilarRegions(imgArray, 150, 150, 95, 95, 220 * 220);

        drawImage(imgArray);
        if (resultImg != null) {
            drawImage(resultImg);
        }
    }
}
