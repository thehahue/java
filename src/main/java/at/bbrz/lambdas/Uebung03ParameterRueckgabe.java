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

        TextAktion rufzeichen = text -> text + "!";
        System.out.println(rufzeichen.anwenden("Fertig"));

        ZahlenPruefung istNegativ = zahl -> zahl < 0;
        ZahlenPruefung durchDreiTeilbar = zahl -> zahl % 3 == 0;

        pruefeUndDrucke(-8, istNegativ);
        pruefeUndDrucke(27, durchDreiTeilbar);

        System.out.println("bonus darf nach dem Lambda nicht veraendert werden, weil lokale Variablen im Lambda effektiv final sein muessen.");
    }

    private static void pruefeUndDrucke(int zahl, ZahlenPruefung pruefung) {
        System.out.println("Pruefung fuer " + zahl + ": " + pruefung.pruefe(zahl));
    }
}
