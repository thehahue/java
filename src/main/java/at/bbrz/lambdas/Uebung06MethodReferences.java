package at.bbrz.lambdas;

import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

public class Uebung06MethodReferences {

    public static void main(String[] args) {
        System.out.println("Uebung 06: Method References");

        List<String> namen = List.of("Anna", "Bernd", "Claudia", "David");

        System.out.println("Lambda:");
        namen.forEach(name -> System.out.println(name));

        System.out.println("Method Reference:");
        namen.forEach(System.out::println);

        Function<String, String> lambdaGross = text -> text.toUpperCase();
        Function<String, String> methodeGross = String::toUpperCase;

        System.out.println(lambdaGross.apply("lambda"));
        System.out.println(methodeGross.apply("method reference"));

        List<Person> personen = List.of(
                new Person("Anna", 22, "Java"),
                new Person("Bernd", 17, "Java"),
                new Person("Claudia", 34, "Linux"),
                new Person("David", 29, "Office")
        );

        System.out.println("Nach Name sortiert:");
        personen.stream()
                .sorted(Comparator.comparing(Person::name))
                .map(Person::name)
                .forEach(System.out::println);

        System.out.println("Nach Alter sortiert:");
        personen.stream()
                .sorted(Comparator.comparing(Person::alter))
                .forEach(Uebung06MethodReferences::personDrucken);

        Function<String, Person> personAusName = name -> new Person(name, 0, "Unbekannt");
        Function<String, Person> personAusNameKurz = Uebung06MethodReferences::neuePersonOhneDetails;

        System.out.println(personAusName.apply("Mira"));
        System.out.println(personAusNameKurz.apply("Noah"));

        // Aufgabe:
        // 1. Ersetze ein Lambda aus Uebung 05 durch eine Method Reference.
        // 2. Sortiere Personen nach Kurs mit Comparator.comparing(Person::kurs).
        // 3. Verwende String::length als Function<String, Integer>.
        // 4. Verwende System.out::println in einer eigenen Liste mit Zahlen.
    }

    private static void personDrucken(Person person) {
        System.out.println(person.name() + " ist " + person.alter() + " Jahre alt.");
    }

    private static Person neuePersonOhneDetails(String name) {
        return new Person(name, 0, "Unbekannt");
    }
}
