/*
    Aufgabe 4) Passwordfinder - Entropieberechnung
*/

import java.util.Scanner;

public class Aufgabe4 {

    private static boolean isValidPassword(String password) {
        boolean hasDigit = false;
        boolean hasUpperCase = false;
        boolean hasLowerCase = false;
        if (password.length() < 12 || password == null) {
            return false;
        }
        for (int i = 0; i < password.length(); i++) {
            if (!Character.isLetterOrDigit(password.charAt(i))) {
                return false;
            }
            if (Character.isDigit(password.charAt(i))) {
                hasDigit = true;
            }
            if (Character.isUpperCase(password.charAt(i))) {
                hasUpperCase = true;
            }
            if (Character.isLowerCase(password.charAt(i))) {
                hasLowerCase = true;
            }
        }
        return hasDigit && hasUpperCase && hasLowerCase;
    }

    private static double calculateEntropy(String password) {
        if (password == null) {
            return 0;
        }
        int L = password.length();
        int N = 0;
        boolean hasUpperCase = false;
        boolean hasLowerCase = false;
        boolean hasDigit = false;
        for (int i = 0; i < L; i++) {
            if (Character.isDigit(password.charAt(i))) {
                hasDigit = true;
            }
            if (Character.isUpperCase(password.charAt(i))) {
                hasUpperCase = true;
            }
            if (Character.isLowerCase(password.charAt(i))) {
                hasLowerCase = true;
            }
        }
        if (hasDigit && !hasUpperCase && !hasLowerCase) {
            N = 10;
        }
        if ((!hasDigit && hasUpperCase && !hasLowerCase) || (!hasDigit && !hasUpperCase && hasLowerCase)) {
            N = 26;
        }
        if ((hasDigit && hasUpperCase) || (hasDigit && hasLowerCase)) {
            N = 36;
        }
        if ((!hasDigit && hasUpperCase && hasLowerCase)) {
            N = 52;
        }
        if (hasDigit && hasUpperCase && hasLowerCase) {
            N = 62;
        }

        return L * (Math.log10(N) / Math.log10(2));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String password;
        System.out.println("Enter a password with at least 12 characters containing uppercase letters, " +
                "lowercase letters and numbers: ");
        password = sc.nextLine();
        while (!isValidPassword(password)) {
            System.out.print("Wrong password, try again: ");
            password = sc.nextLine();
        }
        System.out.println("Your password is: " + password);

        double entropy = calculateEntropy(password);
        String security;
        if (entropy < 60) {
            security = "weak";
        } else if (entropy >= 60 && entropy < 120) {
            security = "strong";
        } else {
            security = "very strong";
        }
        System.out.println("Entrophy of your password: " + entropy + " -> The password is: " + security);

        assert (isValidPassword("") == false);
        assert (isValidPassword("BuchstabenAberKeineZiffer") == false);
        assert (isValidPassword("123456789123456789") == false);
        assert (isValidPassword("Passwort12") == false);
        assert (isValidPassword("Passwort1234") == true);
        assert (isValidPassword("passwort1234") == false);
        assert (isValidPassword("Passwort#1234") == false);
        assert (isValidPassword("PasswortKannAuchSehrLangSein123") == true);

        assert (Double.isNaN(calculateEntropy("")) == true);
        assert (calculateEntropy("BuchstabenAberKeineZiffer") == 142.5109929535273);
        assert (calculateEntropy("123456789123456789") == 59.79470570797252);
        assert (calculateEntropy("Passwort12") == 59.54196310386875);
        assert (calculateEntropy("Passwort1234") == 71.45035572464249);
        assert (calculateEntropy("passwort1234") == 62.039100017307746);
        assert (calculateEntropy("PasswortKannAuchSehrLangSein123") == 184.58008562199313);
    }
}
