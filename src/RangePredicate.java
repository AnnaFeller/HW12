import java.util.function.Predicate;

public class RangePredicate implements Predicate<Integer> {
public int max;
public int min;

public  RangePredicate(int min, int max){
    this.min = min;
    this.max=max;
}
    @Override
    public boolean test(Integer t) {
        return t>min && t<max;
    }
}
