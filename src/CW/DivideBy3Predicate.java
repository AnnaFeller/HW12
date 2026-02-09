package CW;

import java.util.function.Predicate;

public class DivideBy3Predicate implements Predicate<Integer> {

    @Override
    public boolean test(Integer t) {
        return t%3 ==0;
    }
}
