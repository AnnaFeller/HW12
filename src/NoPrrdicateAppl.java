import java.util.Arrays;

public class NoPrrdicateAppl {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] oddNumbers = getOddNumbers(array);
        int[] evenNumbers = getEvenNumbers(array);
        int[] numbersDivideBy3 = DivideBy3Numbers(array);
        displayNumbers("oddNumbers", oddNumbers);
        displayNumbers("evenNumbers", evenNumbers);
        displayNumbers("numbersDivideBy3", numbersDivideBy3);


    }

    private static int[] DivideBy3Numbers(int[] array) {
        int count = count3Number(array);
        int[] res = new int[count];
        if (count > 0) {
            int iRes = 0;
            for (int i : array) {
                if (i % 3 == 0)
                    res[iRes++] = i;
            }
        }
        return res;
    }

    private static int count3Number(int[] array) {
        int count = 0;
        for (int i : array) {
            if (i % 3 == 0)
                count++;
        }
        return count;
    }

    private static int[] getEvenNumbers(int[] array) {
        int count = countEvenNumber(array);
        int[] res = new int[count];
        if (count > 0) {
            int iRes = 0;
            for (int i : array) {
                if (i % 2 == 0)
                    res[iRes++] = i;
            }
        }
        return res;
    }

    private static int countEvenNumber(int[] array) {
        int count = 0;
        for (int i : array) {
            if (i % 2 == 0)
                count++;
        }
        return count;
    }

    private static int[] getOddNumbers(int[] array) {
        int count = countOddNumber(array);
        int[] res = new int[count];
        if (count > 0) {
            int iRes = 0;
            for (int i : array) {
                if (i % 2 != 0)
                    res[iRes++] = i;
            }
        }
        return res;
    }

    private static int countOddNumber(int[] array) {
        int count = 0;
        for (int i : array) {
            if (i % 2 != 0)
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
