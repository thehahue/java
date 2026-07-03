package at.bbrz.lambdas;

public class Uebung02ErstesLambda {

    public static void main(String[] args) {
        System.out.println("Uebung 02: Erstes Lambda");

        Rechner addition = (wert1, wert2) -> wert1 + wert2;
        Rechner subtraktion = (a, b) -> a - b;
        Rechner multiplikation = (a, b) -> a * b;
        Rechner division = (a, b) -> a / b;
        Rechner maximum = (a, b) -> Math.max(a, b);
        Rechner minimum = (a, b) -> Math.min(a, b);

        System.out.println("8 + 2 = " + addition.berechne(8, 2));
        System.out.println("8 - 2 = " + subtraktion.berechne(8, 2));
        System.out.println("8 * 2 = " + multiplikation.berechne(8, 2));
        System.out.println("8 / 2 = " + division.berechne(8, 2));
        System.out.println("Maximum von 8 und 2 = " + maximum.berechne(8, 2));
        System.out.println("Minimum von 8 und 2 = " + minimum.berechne(8, 2));

        ausfuehren("Plus", (a, b) -> a + b);
        ausfuehren("Quadratsumme", (a, b) -> a * a + b * b);
        ausfuehren("Rest", (a, b) -> a % b);

        Rechner potenz = (a, b) -> (int) Math.pow(a, b);
        Rechner mittelwert = (a, b) -> (a + b) / 2;

        System.out.println("8 hoch 2 = " + potenz.berechne(8, 2));
        System.out.println("Mittelwert von 8 und 2 = " + mittelwert.berechne(8, 2));

        ausfuehren("Potenz", (a, b) -> (int) Math.pow(a, b));
        ausfuehren("Mittelwert", (a, b) -> (a + b) / 2);
    }

    private static void ausfuehren(String name, Rechner rechner) {
        System.out.println(name + " mit 9 und 3 = " + rechner.berechne(9, 3));
    }
}
