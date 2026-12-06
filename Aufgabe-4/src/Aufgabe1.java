/*
    Aufgabe 1) Code Analyse - Eindimensionale Arrays
*/
public class Aufgabe1 {

    private static void printArray(int[] workArray) {
        for (int i = 0; i < workArray.length; i++) {
            System.out.print(workArray[i] + " ");
        }
        System.out.println();
    }

    private static void fillArray(int[] filledArray) {
        int number = 7;
        for (int i = 0; i < filledArray.length; i++) {
            filledArray[i] = number;
            number += 7;
        }
    }

    private static void printContentFilteredArray(int[] workArray) {
        int[] copiedArray = workArray;
        for (int i = 0; i < copiedArray.length; i++) {
            if (copiedArray[i] % 14 == 0) {
                copiedArray[i] = -1;
            }
        }
        printArray(copiedArray);
    }

    private static void fillArrayWithNewContent(int[] workArray) {
        int[] helpArray = new int[15];
        int number = 8;
        for (int i = 0; i < helpArray.length; i++) {
            helpArray[i] = number;
            number += 8;
        }
        workArray = helpArray;
        printArray(workArray);
    }

    public static void main(String[] args) {
        int[] filledArray = new int[15];
        fillArray(filledArray);
        printArray(filledArray);

        printContentFilteredArray(filledArray);
        printArray(filledArray);

        filledArray[0] = 2412;
        printArray(filledArray);

        fillArrayWithNewContent(filledArray);
        printArray(filledArray);
    }

    //**************************************************************************
    //**** Notizen und Fragebeantwortungen bitte hier unterhalb durchführen! ***
    //**************************************************************************
    //Antwort zu Punkt a:
    // Die Länge des Arrays ist 15, somit gibt es 15 Indexes, die Schleife beginnt aber bei -1 und hört bei 14 auf,
    // durch die Anpassung bei [i+1] gehen wir dann die Indexes 0-15 durch, wir haben aber nur 0-14 -> Exception.
    // Den Fehler kann man beheben, indem man die Schleife bei i=0 starten lässt und den Index i ausgibt.
    //Antwort zu Punkt b:
    // Das Array wird bei der Methode fillArray als Referenz übergeben, das bedeutet, dass direkt das übergebene Array
    // verändert wird. Die Änderungen sind somit auch außerhalb der Methode sichtbar.
    //Antwort zu Punkt c:
    // copiedArray ist keine echte Kopie, sondern nur eine weitere Referenz auf dasselbe Array.
    // Somit zeigen workArray und copiedArray auf dasselbe Objekt im Speicher.
    // Änderungen an copiedArray wirken sich daher direkt auf filledArray aus.
    //Antwort zu Punkt d:
    // workArray ist nur eine lokale Referenzvariable der Methode.
    // Durch die Zuweisung workArray = helpArray wird lediglich die lokale Referenz geändert.
    // Das ursprüngliche filledArray im main bleibt unverändert und zeigt weiterhin auf das alte Array.
    // 1. int
    // 2. Die Länge eines Arrays ist fix, kann somit nicht mehr geändert werden
    // man kann aber ein neues Array mit der gewünschten Länge erstellen und die Werte hineinkopieren
    // 3. System.arraycopy(original, 0, kopie, 0, original.length);
    // 4. == vergleicht nur die Referenzen, aber nicht den Inhalt -> Arrays.equals() verwenden


}
