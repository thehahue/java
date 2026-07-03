package at.bbrz.lambdas;

public class Uebung01OhneLambda {

    public static void main(String[] args) {
        System.out.println("Uebung 01: Ohne Lambda");

        Rechner addition = new Addition();
        Rechner multiplikation = new Multiplikation();

        System.out.println("10 + 5 = " + addition.berechne(10, 5));
        System.out.println("10 * 5 = " + multiplikation.berechne(10, 5));

        Rechner subtraktion = new Rechner() {
            @Override
            public int berechne(int a, int b) {
                return a - b;
            }
        };

        Rechner groessereZahl = new Rechner() {
            @Override
            public int berechne(int a, int b) {
                return Math.max(a, b);
            }
        };

        System.out.println("10 - 5 = " + subtraktion.berechne(10, 5));
        System.out.println("Groesser von 10 und 5 = " + groessereZahl.berechne(10, 5));

        ausfuehren("Division", new Rechner() {
            @Override
            public int berechne(int a, int b) {
                return a / b;
            }
        });

        // Aufgabe:
        // 1. Erstelle eine eigene Klasse Modulo, die Rechner implementiert.
        // 2. Erstelle eine anonyme Klasse, die die kleinere Zahl zurueckgibt.
        // 3. Warum ist diese Schreibweise fuer kleine Operationen sehr lang?
    }

    private static void ausfuehren(String name, Rechner rechner) {
        System.out.println(name + " mit 20 und 4 = " + rechner.berechne(20, 4));
    }
}
