package Array;
import HW.MyArray;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

import java.util.Arrays;

public class MyArrayTest {

    private MyArray<Integer> numbers;
    private MyArray<String> strings;

    private MyArray<Integer> other1_20;
    private MyArray<Integer> otherEven;

    private final Integer[] arNumbers = {10, 7, 11, -2, 13, 10, 2000};
    private final String[] arStrings = {"abc", "lmn", "fg", "abc"};
    private final Integer[] arEvenNumbers = {10, -2, 10, 2000};
    private final Integer[] arOddNumbers = {7, 11, 13};

    @Before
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

    // ================== BASIC & EXISTING TESTS ==================

    @Test
    public void setUpTest() {
        int sizeNumbers = numbers.size();
        int sizeStrings = strings.size();

        assertEquals(arNumbers.length, sizeNumbers);
        assertEquals(arStrings.length, sizeStrings);

        // проверяем содержимое numbers
        for (int i = 0; i < sizeNumbers; i++) {
            assertEquals(arNumbers[i], numbers.get(i));
        }

        // проверяем содержимое strings
        for (int i = 0; i < sizeStrings; i++) {
            assertEquals(arStrings[i], strings.get(i));
        }
    }

    @Test
    public void indexOfTest() {
        // для чисел
        assertEquals(0, numbers.indexOf(10));
        assertEquals(-1, numbers.indexOf(1000));

        // для строк
        assertEquals(0, strings.indexOf("abc"));
        assertEquals(-1, strings.indexOf("kuku"));

        // проверка с "новым" объектом String
        String abc = new String("abc");
        assertEquals(0, strings.indexOf(abc));

        // проверка поиска 2000
        assertEquals(6, numbers.indexOf(2000));
    }

    @Test
    public void removeAtIndexTest() {
        Integer[] arNumbersNo_2 = {10, 7, 11, 13, 10, 2000};

        assertNull("remove with invalid index should return null", numbers.remove(60));
        assertEquals("remove(3) should return -2",
                Integer.valueOf(-2), numbers.remove(3));

        Integer[] actual = new Integer[numbers.size()];
        for (int i = 0; i < actual.length; i++) {
            actual[i] = numbers.get(i);
        }

        assertArrayEquals("Array after removing element at index 3 is incorrect",
                arNumbersNo_2, actual);
    }

    @Test
    public void removeObjectTest() {
        Integer[] arNumbersNo_2 = {10, 7, 11, 13, 10, 2000};

        // важно: (Integer)(-2), чтобы вызвать remove(E obj), а не remove(int index)
        assertTrue("remove(-2) should return true", numbers.remove((Integer) (-2)));
        assertFalse("remove(-20) should return false", numbers.remove((Integer) (-20)));

        assertArrayEquals("Array after removing -2 is incorrect",
                arNumbersNo_2, numbers.toArray());

        String abc = new String("abc");
        assertTrue("remove(\"abc\") should return true", strings.remove(abc));
        assertFalse("remove(\"kuku\") should return false", strings.remove("kuku"));

        String[] arStrings_abc = {"lmn", "fg", "abc"};
        assertArrayEquals("Array after removing first \"abc\" is incorrect",
                arStrings_abc, strings.toArray());
    }

    @Test
    public void addAtIndexTest() {
        Integer[] arNumbers5 = {10, 7, 11, 5, -2, 13, 10, 2000};

        assertTrue("add(3, 5) should return true", numbers.add(3, 5));

        int sizeNumbers = numbers.size();
        for (int i = 0; i < sizeNumbers; i++) {
            assertEquals("Element at index " + i + " is incorrect",
                    arNumbers5[i], numbers.get(i));
        }

        // добавление за пределами size — должно вернуть false
        assertFalse("add(size+1, ...) should return false",
                numbers.add(numbers.size() + 1, 100));
    }

    @Test
    public void containsTest() {
        assertTrue("numbers should contain 2000", numbers.contains(2000));
        assertFalse("numbers should not contain 100", numbers.contains(100));

        assertTrue("strings should contain \"abc\"", strings.contains("abc"));
        assertFalse("strings should not contain \"kuku\"", strings.contains("kuku"));
    }

    @Test
    public void toArrayTest() {
        assertArrayEquals("numbers.toArray() is incorrect", arNumbers, numbers.toArray());
        assertArrayEquals("strings.toArray() is incorrect", arStrings, strings.toArray());
    }

    @Test
    public void lastIndexOfTest() {
        assertEquals("lastIndexOf(10) should return 5", 5, numbers.lastIndexOf(10));
        assertEquals("lastIndexOf(1000) should return -1", -1, numbers.lastIndexOf(1000));

        assertEquals("lastIndexOf(\"abc\") should return 3", 3, strings.lastIndexOf("abc"));
        assertEquals("lastIndexOf(\"kuku\") should return -1", -1, strings.lastIndexOf("kuku"));

        // доп. проверка indexOf(2000)
        assertEquals("indexOf(2000) should return 6", 6, numbers.indexOf(2000));
    }

    @Test
    public void addAllTest() {
        Integer[] arExpected = {
                10, 7, 11, -2, 13, 10, 2000,
                1, 2, 3, 4, 5, 6, 7, 8, 9, 10,
                11, 12, 13, 14, 15, 16, 17, 18, 19, 20
        };

        numbers.addAll(other1_20);

        assertArrayEquals("addAll(other1_20) should append 1..20 at the end",
                arExpected, numbers.toArray());
    }

    @Test
    public void addAllAtIndexTest() {
        Integer[] arExpected = {
                10, 7, 11,
                1, 2, 3, 4, 5, 6, 7, 8, 9, 10,
                11, 12, 13, 14, 15, 16, 17, 18, 19, 20,
                -2, 13, 10, 2000
        };

        numbers.addAll(3, other1_20);

        assertArrayEquals("addAll(3, other1_20) should insert 1..20 at index 3",
                arExpected, numbers.toArray());
    }

    @Test
    public void removeAllTest() {
        // сначала удаляем все элементы, которые содержатся в otherEven
        assertTrue("removeAll(otherEven) should return true", numbers.removeAll(otherEven));
        assertArrayEquals("After removeAll(otherEven) only odd numbers should remain",
                arOddNumbers, numbers.toArray());

        // второй вызов removeAll не должен ничего менять и должен вернуть false
        assertFalse("Second removeAll(otherEven) should return false", numbers.removeAll(otherEven));
    }

    // ================== EXTRA TESTS FOR INTEGER BULK METHODS ==================

    // --------- removeAllStrict (Integer) ---------

    @Test
    public void removeAllStrict_allElementsExist_shouldRemoveAndReturnTrue() {
        // otherEven: {10, -2, 10, 2000} — все присутствуют в numbers
        boolean changed = numbers.removeAllStrict(otherEven);

        assertTrue("removeAllStrict should return true when all elements exist", changed);
        assertArrayEquals("After removeAllStrict(otherEven) only odd numbers should remain",
                arOddNumbers, numbers.toArray());
        assertEquals("Size should be equal to oddNumbers.length",
                arOddNumbers.length, numbers.size());
    }

    @Test
    public void removeAllStrict_missingElements_shouldNotChangeAndReturnFalse() {
        // other1_20 содержит элементы, которых нет в numbers
        Integer[] original = Arrays.copyOf(arNumbers, arNumbers.length);

        boolean changed = numbers.removeAllStrict(other1_20);

        assertFalse("removeAllStrict should return false if at least one element is missing", changed);
        assertArrayEquals("Array should not change when precondition is not met",
                original, numbers.toArray());
    }

    @Test
    public void removeAllStrict_emptyOther_shouldReturnFalseAndNotChange() {
        Integer[] original = Arrays.copyOf(arNumbers, arNumbers.length);

        MyArray<Integer> empty = new MyArray<>();
        boolean changed = numbers.removeAllStrict(empty);

        assertFalse("removeAllStrict(empty) should return false", changed);
        assertArrayEquals("Array should not change when other is empty",
                original, numbers.toArray());
    }

    // --------- removeAllAndReturn (Integer) ---------

    @Test
    public void removeAllAndReturn_removeEvenNumbersAndReturnThem() {
        // numbers: [10, 7, 11, -2, 13, 10, 2000]
        // otherEven: [10, -2, 10, 2000]

        MyArray<Integer> removed = numbers.removeAllAndReturn(otherEven);

        // проверяем оставшиеся числа
        assertArrayEquals("Remaining elements should be only odd numbers",
                arOddNumbers, numbers.toArray());
        assertEquals("Size should be equal to oddNumbers.length",
                arOddNumbers.length, numbers.size());

        // проверяем удалённые
        Integer[] expectedRemoved = {10, -2, 10, 2000};
        assertArrayEquals("Removed elements should appear in the original order",
                expectedRemoved, removed.toArray());
        assertEquals("Removed size should be equal to number of removed elements",
                expectedRemoved.length, removed.size());
    }

    @Test
    public void removeAllAndReturn_noMatches_returnsEmptyAndDoesNotChange() {
        Integer[] original = Arrays.copyOf(arNumbers, arNumbers.length);

        MyArray<Integer> other = new MyArray<>();
        other.add(999);

        MyArray<Integer> removed = numbers.removeAllAndReturn(other);

        assertEquals("Removed must be empty when no matches", 0, removed.size());
        assertArrayEquals("Array must not change when no matches",
                original, numbers.toArray());
    }

    @Test
    public void removeAllAndReturn_nullOrEmptyOther_returnsEmptyAndDoesNotChange() {
        Integer[] original = Arrays.copyOf(arNumbers, arNumbers.length);

        MyArray<Integer> removedNull = numbers.removeAllAndReturn(null);
        assertEquals("Removed for null other must be empty", 0, removedNull.size());
        assertArrayEquals("Array must not change for null other",
                original, numbers.toArray());

        MyArray<Integer> empty = new MyArray<>();
        MyArray<Integer> removedEmpty = numbers.removeAllAndReturn(empty);
        assertEquals("Removed for empty other must be empty", 0, removedEmpty.size());
        assertArrayEquals("Array must not change for empty other",
                original, numbers.toArray());
    }

    @Test
    public void removeAllAndReturn_withDuplicatesInSource() {
        // numbers: [10, 7, 11, -2, 13, 10, 2000]
        MyArray<Integer> other = new MyArray<>();
        other.add(10); // удаляем все 10

        MyArray<Integer> removed = numbers.removeAllAndReturn(other);

        Integer[] expectedRemaining = {7, 11, -2, 13, 2000};
        Integer[] expectedRemoved = {10, 10};

        assertArrayEquals("All occurrences of 10 should be removed from numbers",
                expectedRemaining, numbers.toArray());
        assertArrayEquals("Removed array should contain all removed duplicates in order",
                expectedRemoved, removed.toArray());
        assertEquals("Removed size should equal number of removed elements",
                2, removed.size());
    }

    // ================== STRING BULK METHODS TESTS ==================

    // --------- addAll / addAll(index) (String) ---------

    @Test
    public void stringAddAll_appendToEnd_success() {
        MyArray<String> other = new MyArray<>();
        other.add("zzz");
        other.add("yyy");

        boolean result = strings.addAll(other);

        assertTrue("addAll with non-empty other should return true", result);
        assertEquals("Size should increase by other.size()",
                arStrings.length + 2, strings.size());

        String[] expected = {"abc", "lmn", "fg", "abc", "zzz", "yyy"};
        assertArrayEquals("Elements should be appended at the end in correct order",
                expected, strings.toArray());
    }

    @Test
    public void stringAddAll_withNullOther_returnsFalseAndDoesNotChange() {
        String[] original = Arrays.copyOf(arStrings, arStrings.length);

        boolean result = strings.addAll(null);

        assertFalse("addAll(null) should return false", result);
        assertArrayEquals("Array must not change when other is null",
                original, strings.toArray());
    }

    @Test
    public void stringAddAll_withEmptyOther_returnsFalseAndDoesNotChange() {
        String[] original = Arrays.copyOf(arStrings, arStrings.length);

        MyArray<String> empty = new MyArray<>();
        boolean result = strings.addAll(empty);

        assertFalse("addAll(empty) should return false", result);
        assertArrayEquals("Array must not change when other is empty",
                original, strings.toArray());
    }

    @Test
    public void stringAddAll_atIndexMiddle_success() {
        MyArray<String> other = new MyArray<>();
        other.add("X");
        other.add("Y");

        boolean result = strings.addAll(1, other);

        assertTrue("addAll(1, other) should return true for valid index", result);
        assertEquals("Size must increase by other.size()",
                arStrings.length + 2, strings.size());

        String[] expected = {
                "abc",
                "X", "Y",
                "lmn", "fg", "abc"
        };
        assertArrayEquals("Elements must be correctly inserted at index 1",
                expected, strings.toArray());
    }

    @Test
    public void stringAddAll_withInvalidIndex_shouldReturnFalseAndNotChange() {
        String[] original = Arrays.copyOf(arStrings, arStrings.length);

        MyArray<String> other = new MyArray<>();
        other.add("X");

        boolean negative = strings.addAll(-1, other);
        boolean tooBig = strings.addAll(strings.size() + 1, other);

        assertFalse("addAll with negative index should return false", negative);
        assertFalse("addAll with index > size should return false", tooBig);
        assertArrayEquals("Array must not change for invalid indices",
                original, strings.toArray());
    }

    // --------- removeAll (String) ---------

    @Test
    public void stringRemoveAll_removeExistingElements() {
        // strings: ["abc", "lmn", "fg", "abc"]
        MyArray<String> other = new MyArray<>();
        other.add("abc");

        boolean changed = strings.removeAll(other);

        assertTrue("removeAll should return true when at least one element is removed", changed);
        String[] expectedRemaining = {"lmn", "fg"};
        assertArrayEquals("Array should contain only non-removed strings",
                expectedRemaining, strings.toArray());
    }

    @Test
    public void stringRemoveAll_noMatches_shouldReturnFalseAndNotChange() {
        String[] original = Arrays.copyOf(arStrings, arStrings.length);

        MyArray<String> other = new MyArray<>();
        other.add("zzz");

        boolean changed = strings.removeAll(other);

        assertFalse("removeAll should return false when no elements are removed", changed);
        assertArrayEquals("Array should not change when there are no matches",
                original, strings.toArray());
    }

    @Test
    public void stringRemoveAll_withNullOrEmptyOther_shouldReturnFalse() {
        String[] original = Arrays.copyOf(arStrings, arStrings.length);

        boolean changedNull = strings.removeAll(null);
        assertFalse("removeAll(null) should return false", changedNull);

        MyArray<String> empty = new MyArray<>();
        boolean changedEmpty = strings.removeAll(empty);
        assertFalse("removeAll(empty) should return false", changedEmpty);

        assertArrayEquals("Array must not change when other is null or empty",
                original, strings.toArray());
    }

    // --------- removeAllStrict (String) ---------

    @Test
    public void stringRemoveAllStrict_successWhenAllElementsExist() {
        // strings: ["abc", "lmn", "fg", "abc"]
        MyArray<String> other = new MyArray<>();
        other.add("abc");
        other.add("fg");

        boolean changed = strings.removeAllStrict(other);

        assertTrue("removeAllStrict should return true when all elements exist", changed);
        String[] expected = {"lmn"};
        assertArrayEquals("Only 'lmn' should remain after removeAllStrict",
                expected, strings.toArray());
    }

    @Test
    public void stringRemoveAllStrict_shouldNotChangeWhenAtLeastOneElementIsMissing() {
        String[] original = Arrays.copyOf(arStrings, arStrings.length);

        MyArray<String> other = new MyArray<>();
        other.add("abc");
        other.add("zzz"); // "zzz" нет в исходном массиве

        boolean changed = strings.removeAllStrict(other);

        assertFalse("removeAllStrict should return false when at least one element is missing",
                changed);
        assertArrayEquals("Array must not change when precondition is not met",
                original, strings.toArray());
    }

    @Test
    public void stringRemoveAllStrict_withEmptyOther_shouldReturnFalseAndNotChange() {
        String[] original = Arrays.copyOf(arStrings, arStrings.length);

        MyArray<String> empty = new MyArray<>();
        boolean changed = strings.removeAllStrict(empty);

        assertFalse("removeAllStrict(empty) should return false", changed);
        assertArrayEquals("Array must not change when other is empty",
                original, strings.toArray());
    }

    // --------- removeAllAndReturn (String) ---------

    @Test
    public void stringRemoveAllAndReturn_removeSomeAndReturnThem() {
        // strings: ["abc", "lmn", "fg", "abc"]
        MyArray<String> other = new MyArray<>();
        other.add("abc");
        other.add("fg");

        MyArray<String> removed = strings.removeAllAndReturn(other);

        String[] expectedRemaining = {"lmn"};
        String[] expectedRemoved = {"abc", "fg", "abc"};

        assertArrayEquals("Remaining elements should be only 'lmn'",
                expectedRemaining, strings.toArray());
        assertArrayEquals("Removed elements should appear in original order",
                expectedRemoved, removed.toArray());
        assertEquals("Removed size should equal number of removed elements",
                expectedRemoved.length, removed.size());
    }

    @Test
    public void stringRemoveAllAndReturn_noMatches_returnsEmptyAndDoesNotChange() {
        String[] original = Arrays.copyOf(arStrings, arStrings.length);

        MyArray<String> other = new MyArray<>();
        other.add("zzz");

        MyArray<String> removed = strings.removeAllAndReturn(other);

        assertEquals("Removed should be empty when there are no matches", 0, removed.size());
        assertArrayEquals("Array should not change when there are no matches",
                original, strings.toArray());
    }

    @Test
    public void stringRemoveAllAndReturn_nullOrEmptyOther_returnsEmptyAndDoesNotChange() {
        String[] original = Arrays.copyOf(arStrings, arStrings.length);

        MyArray<String> removedNull = strings.removeAllAndReturn(null);
        assertEquals("Removed for null other should be empty", 0, removedNull.size());
        assertArrayEquals("Array should not change for null other",
                original, strings.toArray());

        MyArray<String> empty = new MyArray<>();
        MyArray<String> removedEmpty = strings.removeAllAndReturn(empty);
        assertEquals("Removed for empty other should be empty", 0, removedEmpty.size());
        assertArrayEquals("Array should not change for empty other",
                original, strings.toArray());
    }

    @Test
    public void stringRemoveAllAndReturn_withDuplicatesInSource() {
        // strings: ["abc", "lmn", "fg", "abc"]
        MyArray<String> other = new MyArray<>();
        other.add("abc"); // удаляем все "abc"

        MyArray<String> removed = strings.removeAllAndReturn(other);

        String[] expectedRemaining = {"lmn", "fg"};
        String[] expectedRemoved = {"abc", "abc"};

        assertArrayEquals("All occurrences of 'abc' should be removed from strings",
                expectedRemaining, strings.toArray());
        assertArrayEquals("Removed array should contain all removed duplicates in order",
                expectedRemoved, removed.toArray());
        assertEquals("Removed size should equal number of removed elements",
                2, removed.size());
    }

    @Test
    public void removeIfPredicateTest() {
        boolean removed = numbers.removeIf(n -> n % 2 == 0);
        assertTrue("removeIf should return true when elements are removed", removed);

        Integer[] expected = {7, 11, 13};
        assertArrayEquals("Only odd numbers should remain after removeIf",
                expected, numbers.toArray());
    }

    @Test
    public void lastIndexOfPredicateTest() {
        int lastEven = numbers.lastIndexOf(n -> n % 2 == 0);
        assertEquals("Last even number should be 2000 at index 6", 6, lastEven);

        int lastTen = numbers.lastIndexOf(n -> n == 10);
        assertEquals("Last 10 should be at index 5", 5, lastTen);

        int lastNegativeBig = numbers.lastIndexOf(n -> n < -10);
        assertEquals("No numbers < -10, should return -1", -1, lastNegativeBig);
    }
    @Test
    public void indexOfPredicateTest() {
        int indexEven = numbers.indexOf(n -> n % 2 == 0);
        assertEquals("First even number should be at index 0", 0, indexEven);

        int indexGreaterThan100 = numbers.indexOf(n -> n > 100);
        assertEquals("First number > 100 should be 2000 at index 6", 6, indexGreaterThan100);

        int indexNegative = numbers.indexOf(n -> n < -10);
        assertEquals("No numbers < -10, should return -1", -1, indexNegative);
    }


}
