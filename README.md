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
