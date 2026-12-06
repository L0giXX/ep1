/*
    Aufgabe 3) Verschachtelung Schleifen und Methoden - Fröhliche Zahlen
*/
public class Aufgabe3 {

    private static boolean isHappyNumber(int number) {
        if (number <= 0) {
            return false;
        }
        while (number != 1 && number != 4) {
            int sum = 0;
            while (number > 0) {
                int digit = number % 10;
                sum += digit * digit;
                number /= 10;
            }
            number = sum;
        }
        return number == 1;
    }

    private static int countHappyNumbers(int start, int end) {
        int count = 0;
        if (start <= 0 || end <= 0) {
            return count;
        }
        for (int i = start; i <= end; i++) {
            if (isHappyNumber(i)) {
                count++;
            }
        }
        return count;
    }

    private static void printHappyNumbers(int start, int end) {
        boolean first = true;
        for (int i = start; i <= end; i++) {
            if (isHappyNumber(i)) {
                if (!first) {
                    System.out.print(" ");
                }
                System.out.print(i);
                first = false;
            }
        }
    }

    public static void main(String[] args) {
        //DIE NACHFOLGENDEN ZEILEN SIND ZUM TESTEN DER METHODE isHappyNumber(...) UND countHappyNumbers(...).
        System.out.println("23 --> " + isHappyNumber(23));
        assert (isHappyNumber(23));
        System.out.println("97 --> " + isHappyNumber(97));
        assert (isHappyNumber(97));
        System.out.println("7 --> " + isHappyNumber(7));
        assert (isHappyNumber(7));
        assert (isHappyNumber(1));
        System.out.println("58 --> " + isHappyNumber(58));
        assert (!isHappyNumber(58));
        System.out.println("40 --> " + isHappyNumber(40));
        assert (!isHappyNumber(40));
        System.out.println("5 --> " + isHappyNumber(5));
        assert (!isHappyNumber(5));
        assert (!isHappyNumber(4));
        System.out.println();
        assert (countHappyNumbers(1, 100) == 20);
        assert (countHappyNumbers(50, 250) == 28);
        assert (countHappyNumbers(250, 10000) == 1403);
        //**********************************************************************
        System.out.println("20 --> " + isHappyNumber(20));
        assert (!isHappyNumber(-1));
        assert (countHappyNumbers(-1, 5) == 0);
        assert (countHappyNumbers(10, -20) == 0);
        assert (countHappyNumbers(0, 5) == 0);
        printHappyNumbers(1, 100);
        System.out.println();
        printHappyNumbers(50, 250);

    }
}
