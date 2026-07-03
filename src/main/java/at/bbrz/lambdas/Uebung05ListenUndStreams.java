package at.bbrz.lambdas;

import java.util.Comparator;
import java.util.List;

public class Uebung05ListenUndStreams {

    public static void main(String[] args) {
        System.out.println("Uebung 05: Listen und Streams");

        List<String> namen = List.of("Anna", "Bernd", "Claudia", "David", "Eva", "Fatima");

        System.out.println("Alle Namen:");
        namen.forEach(name -> System.out.println("- " + name));

        System.out.println("Namen mit mehr als 4 Buchstaben:");
        namen.stream()
                .filter(name -> name.length() > 4)
                .forEach(name -> System.out.println("- " + name));

        System.out.println("Namen in Grossbuchstaben:");
        namen.stream()
                .map(name -> name.toUpperCase())
                .forEach(name -> System.out.println("- " + name));

        System.out.println("Alphabetisch rueckwaerts:");
        namen.stream()
                .sorted((name1, name2) -> name2.compareTo(name1))
                .forEach(name -> System.out.println("- " + name));

        List<Person> personen = List.of(
                new Person("Anna", 22, "Java"),
                new Person("Bernd", 17, "Java"),
                new Person("Claudia", 34, "Linux"),
                new Person("David", 29, "Java"),
                new Person("Eva", 19, "Office"),
                new Person("Fatima", 41, "Linux")
        );

        System.out.println("Volljaehrige Personen:");
        personen.stream()
                .filter(person -> person.alter() >= 18)
                .forEach(person -> System.out.println(person.name() + " (" + person.alter() + ")"));

        System.out.println("Java-Kursteilnehmer:");
        personen.stream()
                .filter(person -> person.kurs().equals("Java"))
                .forEach(person -> System.out.println(person.name()));

        System.out.println("Nach Alter sortiert:");
        personen.stream()
                .sorted(Comparator.comparing(person -> person.alter()))
                .forEach(person -> System.out.println(person.name() + ": " + person.alter()));

        double durchschnittsalter = personen.stream()
                .mapToInt(person -> person.alter())
                .average()
                .orElse(0);

        System.out.println("Durchschnittsalter: " + durchschnittsalter);

        long anzahlJava = personen.stream()
                .filter(person -> person.kurs().equals("Java"))
                .count();

        System.out.println("Anzahl Java-Kursteilnehmer: " + anzahlJava);

        System.out.println("Personen juenger als 30:");
        personen.stream()
                .filter(person -> person.alter() < 30)
                .forEach(person -> System.out.println(person.name() + " (" + person.alter() + ")"));

        System.out.println("Kursnamen:");
        personen.stream()
                .map(person -> person.kurs())
                .distinct()
                .forEach(kurs -> System.out.println("- " + kurs));

        System.out.println("Nach Namen sortiert:");
        personen.stream()
                .sorted(Comparator.comparing(person -> person.name()))
                .forEach(person -> System.out.println(person.name()));

        long anzahlLinux = personen.stream()
                .filter(person -> person.kurs().equals("Linux"))
                .count();

        System.out.println("Anzahl Linux-Kursteilnehmer: " + anzahlLinux);

        int hoechstesAlter = personen.stream()
                .mapToInt(person -> person.alter())
                .max()
                .orElse(0);

        System.out.println("Hoechstes Alter: " + hoechstesAlter);
    }
}
