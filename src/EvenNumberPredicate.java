import java.util.function.Predicate;

public class EvenNumberPredicate implements Predicate<Integer> {

    @Override
    public boolean test(Integer t) {

        return t%2 ==0;
    }
}
