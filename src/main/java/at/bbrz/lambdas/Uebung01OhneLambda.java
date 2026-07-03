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

        Rechner modulo = new Modulo();
        System.out.println("10 % 5 = " + modulo.berechne(10, 5));

        Rechner kleinereZahl = new Rechner() {
            @Override
            public int berechne(int a, int b) {
                return Math.min(a, b);
            }
        };

        System.out.println("Kleiner von 10 und 5 = " + kleinereZahl.berechne(10, 5));
        System.out.println("Anonyme Klassen brauchen fuer kleine Operationen viel Code, weil Klasse, Methode und Override ausgeschrieben werden.");
    }

    private static void ausfuehren(String name, Rechner rechner) {
        System.out.println(name + " mit 20 und 4 = " + rechner.berechne(20, 4));
    }
}
