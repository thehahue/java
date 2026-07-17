package at.bbrz.lambdas;

import java.util.function.*;

public class Uebung04StandardInterfaces {

    public static void main(String[] args) {
        System.out.println("Uebung 04: Standard-Interfaces");

        Predicate<Integer> istVolljaehrig = alter -> alter >= 18;
        Predicate<String> istLangGenug = passwort -> passwort.length() >= 8;
        Predicate<String> enthaeltZahl = text -> text.matches(".*\\d.*");

        System.out.println("Alter 17 volljaehrig? " + istVolljaehrig.test(17));
        System.out.println("Alter 18 volljaehrig? " + istVolljaehrig.test(18));
        System.out.println("Passwort lang genug? " + istLangGenug.test("geheim12"));
        System.out.println("Passwort enthaelt Zahl? " + enthaeltZahl.test("geheim12"));

        Consumer<String> drucken = text -> System.out.println("Ausgabe: " + text);
        Consumer<String> warnung = text -> System.out.println("WARNUNG: " + text.toUpperCase());

        drucken.accept("Lambdas sind Objekte mit Verhalten.");
        warnung.accept("passwort ist zu kurz");

        Supplier<Double> zufallszahl = () -> Math.random();
        Supplier<String> standardBenutzer = () -> "gast";

        System.out.println("Zufallszahl: " + zufallszahl.get());
        System.out.println("Standardbenutzer: " + standardBenutzer.get());

        Function<String, Integer> laenge = text -> text.length();
        Function<String, String> kuerzel = text -> text.substring(0, 3).toUpperCase();
        Function<Integer, String> bewertung = punkte -> punkte >= 50 ? "bestanden" : "nicht bestanden";
        BiFunction<Integer, Integer, String> addition = (wert1, wert2) -> String.valueOf(wert1 + wert2);

        System.out.println("Addition: " + addition.apply(10, 10));

        System.out.println("Laenge von Lambda = " + laenge.apply("Lambda"));
        System.out.println("Kuerzel von Daniel = " + kuerzel.apply("Daniel"));
        System.out.println("Bewertung fuer 73 Punkte = " + bewertung.apply(73));

        Predicate<String> gutesPasswort = istLangGenug.and(enthaeltZahl);
        System.out.println("Gutes Passwort geheim12? " + gutesPasswort.test("geheim12"));
        System.out.println("Gutes Passwort geheim? " + gutesPasswort.test("geheim"));

        // Aufgabe:
        // 1. Erstelle ein Predicate<String>, das E-Mail-Adressen mit @ erkennt.
        // 2. Erstelle einen Consumer<Integer>, der "Punkte: ..." ausgibt.
        // 3. Erstelle einen Supplier<String>, der ein fixes heutiges Thema liefert.
        // 4. Erstelle eine Function<Double, Double>, die Netto in Brutto umrechnet.
    }
}
