package at.bbrz.lambdas;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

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

        System.out.println("Laenge von Lambda = " + laenge.apply("Lambda"));
        System.out.println("Kuerzel von Daniel = " + kuerzel.apply("Daniel"));
        System.out.println("Bewertung fuer 73 Punkte = " + bewertung.apply(73));

        Predicate<String> gutesPasswort = istLangGenug.and(enthaeltZahl);
        System.out.println("Gutes Passwort geheim12? " + gutesPasswort.test("geheim12"));
        System.out.println("Gutes Passwort geheim? " + gutesPasswort.test("geheim"));

        Predicate<String> istEmail = text -> text.contains("@");
        Consumer<Integer> punkteDrucken = punkte -> System.out.println("Punkte: " + punkte);
        Supplier<String> heutigesThema = () -> "Lambda-Ausdruecke";
        Function<Double, Double> nettoZuBrutto = netto -> netto * 1.20;

        System.out.println("Ist test@example.com eine E-Mail? " + istEmail.test("test@example.com"));
        punkteDrucken.accept(88);
        System.out.println("Heutiges Thema: " + heutigesThema.get());
        System.out.println("120 netto sind brutto: " + nettoZuBrutto.apply(120.0));
    }
}
