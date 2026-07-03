package at.bbrz.lambdas;

public class Modulo implements Rechner {

    @Override
    public int berechne(int a, int b) {
        return a % b;
    }
}
