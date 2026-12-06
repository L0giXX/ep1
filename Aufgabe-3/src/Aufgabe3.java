/*
    Aufgabe 3) Rekursion
*/
public class Aufgabe3 {

    private static String checkBrackets(String text) {
        if (text.isEmpty()) {
            return "";
        }
        if (text.length() == 1) {
            return "";
        }
        // Wenn das erste Zeichen kein '[' ist -> vorne abschneiden
        if (text.charAt(0) != '[') {
            return checkBrackets(text.substring(1));
        }
        // Wenn das letzte Zeichen kein ']' ist -> hinten abschneiden
        if (text.charAt(text.length() - 1) != ']') {
            return checkBrackets(text.substring(0, text.length() - 1));
        }
        // [CDE]
        return text.substring(1, text.length() - 1);
    }

    public static void main(String[] args) {

        System.out.println(checkBrackets("HGT[CDE]HJH"));
        System.out.println(checkBrackets("aa[[b]"));
        System.out.println(checkBrackets(""));
        System.out.println(checkBrackets("[a"));
        System.out.println(checkBrackets("]b["));
        //DIE NACHFOLGENDEN ZEILEN SIND ZUM TESTEN DER METHODE.
        //**********************************************************************
        assert (checkBrackets("HGT[CDE]HJH").equals("CDE"));
        assert (checkBrackets("aa[[b]").equals("[b"));
        assert (checkBrackets("abc").equals(""));
        assert (checkBrackets("[a").equals(""));
        assert (checkBrackets("]b[").equals(""));
        //**********************************************************************
    }
}
