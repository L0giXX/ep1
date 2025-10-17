/*
    Aufgabe 1) for-Schleifen
*/
public class Aufgabe1 {

    public static void main(String[] args) {

        // TODO: Implementieren Sie hier Ihre Lösung für die Angabe
        // a
        int count = 0;
        for (int i = 17; i < 340; i++) {
            if (i % 17 == 0) {
                count += i;
            }
        }
        System.out.println(count);

        // b
        for (int i = 63; i <= 119; i++) {
            if (i % 7 == 0 & i % 8 != 0) {
                System.out.print("#" + i);
            }
        }
        System.out.println("#");

        // c
        for (int i = 57; i >= 48; i--) {
            char ascii = (char) i;
            System.out.print(ascii);
            if (i > 48) {
                System.out.print(",");
            }
        }
        System.out.println();
        
        // d
        String input = "Drei durstige Dromedare durchqueren die Wüste der dutzenden dunklen Dünen!";
        count = 0;
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == 'd' || input.charAt(i) == 'D') {
                count++;
            }
        }
        System.out.println(count);

    }
}
