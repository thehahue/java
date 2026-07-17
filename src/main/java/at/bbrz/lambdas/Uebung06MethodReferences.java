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
                //.sorted(Comparator.comparing(person -> person.name()))
                .map(Person::name)
                //.map(person -> person.name())
                .forEach(System.out::println);
                //.forEach(name -> System.out.println(name));

        System.out.println("Nach Alter sortiert:");
        personen.stream()
                .sorted(Comparator.comparing(Person::alter))
                .forEach(Uebung06MethodReferences::personDrucken);

        Function<String, Person> personAusName = name -> new Person(name, 0, "Unbekannt");
        Function<String, Person> personAusNameKurz = Uebung06MethodReferences::neuePersonOhneDetails;

        System.out.println(personAusName.apply("Mira"));
        System.out.println(personAusNameKurz.apply("Noah"));

        System.out.println("Namen in Grossbuchstaben mit Method Reference:");
        namen.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);

        System.out.println("Nach Kurs sortiert:");
        personen.stream()
                .sorted(Comparator.comparing(Person::kurs))
                .forEach(Uebung06MethodReferences::personDrucken);

        Function<String, Integer> laenge = String::length;
        System.out.println("Laenge von Lambda: " + laenge.apply("Lambda"));

        List<Integer> zahlen = List.of(3, 6, 9, 12);
        zahlen.forEach(System.out::println);

        // nicht mit Method Reference darstellbar
        Function<Person, Person> demo = person -> {
            System.out.println(person.name()); // Method Reference auf das?
            personDrucken(person);             // Oder Method Reference auf das?
            return person;
        };
    }

    private static void personDrucken(Person person) {
        System.out.println(person.name() + " ist " + person.alter() + " Jahre alt." +", Kurs:"+ person.kurs());
    }

    private static Person neuePersonOhneDetails(String name) {
        return new Person(name, 0, "Unbekannt");
    }
}
