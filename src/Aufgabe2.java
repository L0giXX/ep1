/*
    Aufgabe 2) while-Schleifen
*/
public class Aufgabe2 {

    public static void main(String[] args) {
        String text = "Eine nennenswerte und geeignete Sprache.";
        // text = "Anzahl der Zeichen ist nicht genug!";

        // a
        int count = 0;
        while (count < text.length()) {
            if ((count + 1) % 3 == 0 && text.charAt(count) != 'e') {
                System.out.print(text.charAt(count));
            }
            count++;
        }
        System.out.println();

        // b
        count = 0;
        while (count < text.length()) {
            System.out.print(text.charAt(count));
            if ((text.charAt(count) >= 'n' && text.charAt(count) <= 'z') || (text.charAt(count) >= 'N' && text.charAt(count) <= 'Z')) {
                System.out.print(text.charAt(count));
            }
            count++;
        }
        System.out.println();
        
        // c
        count = 13;
        while (count < 130) {
            if (count % 2 != 0 && count % 13 == 0) {
                System.out.print(count + " ");
            }
            count++;
        }
    }
}






