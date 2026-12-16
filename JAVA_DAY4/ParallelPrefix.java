import java.util.Arrays;

public class ParallelPrefix {

    public static double[] computeDailyBalances(
            double initialCapital, double[] factors) {

        double[] balances = Arrays.copyOf(factors, factors.length);

        Arrays.parallelPrefix(balances, (a, b) -> a * b);

        for (int i = 0; i < balances.length; i++) {
            balances[i] *= initialCapital;
        }

        boolean valid = Arrays.stream(balances)
                              .allMatch(Double::isFinite);

        if (!valid || !Double.isFinite(initialCapital)) {
            throw new ArithmeticException("Invalid balance");
        }

        return balances;
    }

    public static void main(String[] args) {

        double initialCapital = 1000;

        double[] factors = {1.01, 0.99, 1.02};

        double[] result =
            computeDailyBalances(initialCapital, factors);

        System.out.println(Arrays.toString(result));
    }
}