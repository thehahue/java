# Lambda-Unterricht

Maven-Projekt für Java 21 mit langsam aufgebauten Lambda-Beispielen im Package `at.bbrz.lambdas`.

## Starten

Alle Übungen nacheinander:

```bash
mvn compile exec:java
```

Einzelne Übung starten:

```bash
mvn compile exec:java -Dexec.mainClass=at.bbrz.lambdas.Uebung01OhneLambda
mvn compile exec:java -Dexec.mainClass=at.bbrz.lambdas.Uebung02ErstesLambda
mvn compile exec:java -Dexec.mainClass=at.bbrz.lambdas.Uebung03ParameterRueckgabe
mvn compile exec:java -Dexec.mainClass=at.bbrz.lambdas.Uebung04StandardInterfaces
mvn compile exec:java -Dexec.mainClass=at.bbrz.lambdas.Uebung05ListenUndStreams
mvn compile exec:java -Dexec.mainClass=at.bbrz.lambdas.Uebung06MethodReferences
```

## Empfohlene Reihenfolge

1. `Uebung01OhneLambda`: Warum Lambdas hilfreich sind.
2. `Uebung02ErstesLambda`: Die erste Lambda-Schreibweise.
3. `Uebung03ParameterRueckgabe`: Parameter, Rückgabewerte und Blöcke.
4. `Uebung04StandardInterfaces`: `Predicate`, `Consumer`, `Supplier`, `Function`.
5. `Uebung05ListenUndStreams`: Lambdas in Listen und Streams.
6. `Uebung06MethodReferences`: Method References als Kurzform.

Jede Klasse enthält mehrere kleine Beispiele und kurze Aufgabenideen als Kommentare.

## Standard-Functional-Interfaces

Java bringt im Package `java.util.function` bereits viele fertige Functional Interfaces mit. Dadurch muss man fuer haeufige Lambda-Formen keine eigenen Interfaces schreiben.

### `Predicate<T>`

Ein `Predicate` prueft einen Wert und liefert `true` oder `false`.

```java
Predicate<Integer> istVolljaehrig = alter -> alter >= 18;
boolean ergebnis = istVolljaehrig.test(20);
```

Typische Verwendung: Filter, Validierungen, Bedingungen.

### `Consumer<T>`

Ein `Consumer` bekommt einen Wert, fuehrt eine Aktion aus und liefert nichts zurueck.

```java
Consumer<String> drucken = text -> System.out.println(text);
drucken.accept("Hallo Lambda");
```

Typische Verwendung: Ausgeben, Speichern, Loggen, Werte verarbeiten.

### `Supplier<T>`

Ein `Supplier` bekommt keinen Parameter und liefert einen Wert.

```java
Supplier<String> standardBenutzer = () -> "gast";
String benutzer = standardBenutzer.get();
```

Typische Verwendung: Standardwerte, Fabriken, spaete Erzeugung von Werten.

### `Function<T, R>`

Eine `Function` wandelt einen Wert vom Typ `T` in einen Wert vom Typ `R` um.

```java
Function<String, Integer> laenge = text -> text.length();
int zeichen = laenge.apply("Lambda");
```

Typische Verwendung: Umwandlungen, Berechnungen, Mapping in Streams.

### Merktabelle

| Interface        | Frage                     | Parameter | Rueckgabe | Methode  | Mini-Beispiel                      |
| ---------------- | ------------------------- | --------- | --------- | -------- | ---------------------------------- |
| `Predicate<T>`   | Stimmt das?               | `T`       | `boolean` | `test`   | `alter -> alter >= 18`             |
| `Consumer<T>`    | Was soll damit passieren? | `T`       | keine     | `accept` | `text -> System.out.println(text)` |
| `Supplier<T>`    | Was wird geliefert?       | keiner    | `T`       | `get`    | `() -> "gast"`                     |
| `Function<T, R>` | Was wird daraus?          | `T`       | `R`       | `apply`  | `text -> text.length()`            |
