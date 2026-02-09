package inter;
import HW.MyArray;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.Assert.*;

public class MyArrayTestInter {

    private MyArray<Integer> numbers;
    private MyArray<String> strings;

    private MyArray<Integer> other1_20;
    private MyArray<Integer> otherEven;

    private final Integer[] arNumbers     = {10, 7, 11, -2, 13, 10, 2000};
    private final String[]  arStrings     = {"abc", "lmn", "fg", "abc"};
    private final Integer[] arEvenNumbers = {10, -2, 10, 2000};
    private final Integer[] arOddNumbers  = {7, 11, 13};

    @BeforeEach
    public void setUp() {
        numbers = new MyArray<>(1);
        for (Integer n : arNumbers) {
            numbers.add(n);
        }

        strings = new MyArray<>();
        for (String s : arStrings) {
            strings.add(s);
        }

        other1_20 = new MyArray<>();
        for (int i = 1; i <= 20; i++) {
            other1_20.add(i);
        }

        otherEven = new MyArray<>();
        for (Integer n : arEvenNumbers) {
            otherEven.add(n);
        }
    }
@Test
public void testIter1() {
	int i=0;
	for (int j = 0; j < numbers.size(); j++) {
		i++;

	}
    assertEquals(i,numbers.size());
}
   
}
