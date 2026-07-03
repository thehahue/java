package at.bbrz.lambdas;

public class Uebung03ParameterRueckgabe {

    public static void main(String[] args) {
        System.out.println("Uebung 03: Parameter und Rueckgabe");

        TextAktion gross = text -> text.toUpperCase();
        TextAktion klein = text -> text.toLowerCase();
        TextAktion begruessung = name -> "Hallo " + name + "!";
        TextAktion erstesZeichen = text -> text.substring(0, 1);

        System.out.println(gross.anwenden("lambda"));
        System.out.println(klein.anwenden("JAVA"));
        System.out.println(begruessung.anwenden("Sara"));
        System.out.println(erstesZeichen.anwenden("BBRZ"));

        ZahlenPruefung istGerade = zahl -> zahl % 2 == 0;
        ZahlenPruefung istPositiv = zahl -> zahl > 0;
        ZahlenPruefung istZweistellig = zahl -> zahl >= 10 && zahl <= 99;

        pruefeUndDrucke(12, istGerade);
        pruefeUndDrucke(-3, istPositiv);
        pruefeUndDrucke(42, istZweistellig);

        TextAktion mitBlock = text -> {
            String ohneLeerzeichen = text.trim();
            String ersterBuchstabeGross = ohneLeerzeichen.substring(0, 1).toUpperCase();
            String rest = ohneLeerzeichen.substring(1).toLowerCase();
            return ersterBuchstabeGross + rest;
        };

        System.out.println(mitBlock.anwenden("  mAxImIlIaN  "));

        int bonus = 10;
        Rechner mitLokalerVariable = (a, b) -> a + b + bonus;
        System.out.println("5 + 6 + Bonus = " + mitLokalerVariable.berechne(5, 6));

        // Aufgabe:
        // 1. Erstelle eine TextAktion, die am Ende ein Rufzeichen anhaengt.
        // 2. Erstelle eine ZahlenPruefung fuer negative Zahlen.
        // 3. Erstelle eine ZahlenPruefung fuer Zahlen, die durch 3 teilbar sind.
        // 4. Warum darf die Variable bonus nach dem Lambda nicht veraendert werden?
    }

    private static void pruefeUndDrucke(int zahl, ZahlenPruefung pruefung) {
        System.out.println("Pruefung fuer " + zahl + ": " + pruefung.pruefe(zahl));
    }
}
