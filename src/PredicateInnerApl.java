import java.util.Arrays;
import java.util.function.Predicate;

public class PredicateInnerApl {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] oddNumbers = getNumbers(array, new Predicate<Integer>() {
            @Override
            public boolean test(Integer t) {
                return t%2!=0;}});
        int[] evenNumbers = getNumbers(array, new Predicate<Integer>() {
            @Override
            public boolean test(Integer t) {
                return t%2==0;}});
        int[] numbersDivideBy3 = getNumbers(array, new Predicate<Integer>() {
            @Override
            public boolean test(Integer t) {
                return t%3==0;}});

        displayNumbers("oddNumbers", oddNumbers);
        displayNumbers("evenNumbers", evenNumbers);
        displayNumbers("numbersDivideBy3", numbersDivideBy3);


    }

    private static int[] getNumbers(int[] array, Predicate<Integer> p) {
        int count = counter(array,p);
        int[] res = new int[count];
        if (count > 0) {
            int iRes = 0;
            for (int i : array) {
                if (p.test(i))
                    res[iRes++] = i;
            }
        }
        return res;
    }

    private static int counter(int[] array, Predicate<Integer> p) {
        int count = 0;
        for (int i : array) {
            if (p.test(i))
                count++;
        }
        return count;
    }
    private static void displayNumbers(String string, int[] array) {
        System.out.println(string);
        System.out.println(Arrays.toString(array));
        System.out.println("=============================");

    }
}
