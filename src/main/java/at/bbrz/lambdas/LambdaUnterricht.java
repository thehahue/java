package at.bbrz.lambdas;

public class LambdaUnterricht {

    public static void main(String[] args) {
        System.out.println("Lambda-Unterricht Java 21");
        System.out.println("==========================\n");

        Uebung01OhneLambda.main(args);
        trennung();
        Uebung02ErstesLambda.main(args);
        trennung();
        Uebung03ParameterRueckgabe.main(args);
        trennung();
        Uebung04StandardInterfaces.main(args);
        trennung();
        Uebung05ListenUndStreams.main(args);
        trennung();
        Uebung06MethodReferences.main(args);
    }

    private static void trennung() {
        System.out.println("\n----------------------------------------\n");
    }
}
