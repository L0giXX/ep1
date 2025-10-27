/*
    Aufgabe 2) Erste Methoden
*/
public class Aufgabe2 {
    private static void printNumChars(char startChar, int numChars) {
        if (numChars >= 0) {
            for (int i = 0; i < numChars; i++) {
                int ascii = (int) startChar + i;
                System.out.print((char) ascii);
            }
        }
    }

    private static void printNumbersInInterval(int start, int end) {
        if (start < end) {
            for (int i = start; i <= end; i++) {
                System.out.print(i);
                if (i < end) {
                    System.out.print(" ");
                }
            }
        }
    }

    private static int countDigitsInString(String text) {
        if (text == null) {
            return 0;
        }
        // return text.length
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (Character.isDigit(text.charAt(i))) {
                count++;
            }
        }
        return count;
    }

    private static boolean isCharOnceInString(String text, char character) {
        boolean result = false;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == character) {
                if (result) {
                    return false;
                } else {
                    result = true;
                }
            }
        }
        return result;
    }

    private static String removeLettersInString(String text) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isAlphabetic(text.charAt(i))) {
                result += text.charAt(i);
            }
        }
        return result;
    }

    public static void main(String[] args) {

        //DIE NACHFOLGENDEN ZEILEN SIND ZUM TESTEN DER METHODEN.
        //ENTFERNEN SIE DIE KOMMENTARE, UM IHRE METHODEN ZU TESTEN.
        assert (countDigitsInString("123 wir sind 100 Prozent dabei.") == 6);
        assert (countDigitsInString("keine Ziffern vorhanden!") == 0);
        assert (countDigitsInString("123456789") == 9);

        assert (!isCharOnceInString("", 'a'));
        assert (isCharOnceInString("a", 'a'));
        assert (isCharOnceInString("abc", 'b'));
        assert (!isCharOnceInString("nennenswerte Worte", 'n'));
        assert (isCharOnceInString("nennenswerte Worte", 'o'));
        assert (!isCharOnceInString("nennenswerte Worte", 'z'));

        assert (removeLettersInString("123 wir sind 100 Prozent dabei.").equals("123   100  ."));
        assert (removeLettersInString("keine Ziffern vorhanden!").equals("  !"));
        assert (removeLettersInString("123456789").equals("123456789"));

        //**********************************************************************

        //TODO: Testen Sie hier zusätzlich alle Methoden mit verschiedenen Inputs!
        assert (countDigitsInString("tex1t4z2") == 3);
        assert (!isCharOnceInString("aabc", 'a'));
        assert (removeLettersInString("Ich bin 21 Jahre alt!").equals("  21  !"));
        printNumChars('d', 4);
        System.out.println();
        printNumChars('d', -1);
        System.out.println();
        printNumbersInInterval(0, 5);
        System.out.println();
        printNumbersInInterval(5, 0);


    }
}
