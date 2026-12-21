import java.util.function.Predicate;

public class SkudinaSam {
    public static void main(String[] args) {
        Predicate<Integer> isPositive = x -> x > 0;

        System.out.println(isPositive.test(5));   // число 5 - является положительным
        System.out.println(isPositive.test(-3));  // число -3 не является положительным
    }
}
