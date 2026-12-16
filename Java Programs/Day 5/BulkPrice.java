import java.util.Arrays;

public class BulkPrice {
    static double[] computeDailyBalances(double initialCapital, double[] factors) {
        double[] balances = Arrays.copyOf(factors, factors.length);

        Arrays.parallelPrefix(balances, (left, right) -> left * right);

        for (int i = 0; i < balances.length; i++) {
            balances[i] *= initialCapital;
        }

        boolean allFinite = Arrays.stream(balances).allMatch(Double::isFinite);
        if (!allFinite) {
            throw new ArithmeticException("A balance is not finite");
        }

        return balances;
    }

    public static void main(String[] args) {
        double[] factors = {1.01, 0.99, 1.02};
        double[] balances = computeDailyBalances(1000.0, factors);
        System.out.println(Arrays.toString(balances));
    }
}
