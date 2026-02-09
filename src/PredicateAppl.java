import CW.DivideBy3Predicate;

import java.util.Arrays;
import java.util.function.Predicate;

public class PredicateAppl {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] oddNumbers = getNumbers(array, new OddNumberPredicate());
        int[] evenNumbers = getNumbers(array,new EvenNumberPredicate());
        int[] numbersDivideBy3 = getNumbers(array,new DivideBy3Predicate());
        int[] rangeNumber = getNumbers(array, new RangePredicate(2,8));
//            @Override
//            public boolean test(Integer t) {
//                return t>2 && t<7;
//            }});
        displayNumbers("oddNumbers", oddNumbers);
        displayNumbers("evenNumbers", evenNumbers);
        displayNumbers("numbersDivideBy3", numbersDivideBy3);
        displayNumbers("ramgeNumber", rangeNumber);
        int[] rNumbers = getNumbers(array, new OddNumberPredicate().and(new RangePredicate(2,8)));
        displayNumbers("rNumber", rNumbers);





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

//    private static int[] getEvenNumbers(int[] array) {
//        int count = countEvenNumber(array);
//        int[] res = new int[count];
//        if (count > 0) {
//            int iRes = 0;
//            for (int i : array) {
//                if (i % 2 == 0)
//                    res[iRes++] = i;
//            }
//        }
//        return res;
//    }
//
//    private static int countEvenNumber(int[] array) {
//        int count = 0;
//        for (int i : array) {
//            if (i % 2 == 0)
//                count++;
//        }
//        return count;
//    }
//
//    private static int[] getOddNumbers(int[] array) {
//        int count = countOddNumber(array);
//        int[] res = new int[count];
//        if (count > 0) {
//            int iRes = 0;
//            for (int i : array) {
//                if (i % 2 != 0)
//                    res[iRes++] = i;
//            }
//        }
//        return res;
//    }
//
//    private static int countOddNumber(int[] array) {
//        int count = 0;
//        for (int i : array) {
//            if (i % 2 != 0)
//                count++;
//        }
//        return count;
//    }

    private static void displayNumbers(String string, int[] array) {
        System.out.println(string);
        System.out.println(Arrays.toString(array));
        System.out.println("=============================");

    }
}
