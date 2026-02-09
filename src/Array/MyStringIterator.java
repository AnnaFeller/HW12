package Array;

import java.util.Iterator;

public class MyStringIterator implements Iterator<Character> {
  private StringBuilder str;
  private int current;
  private int size;

    public MyStringIterator(StringBuilder str) {
        this.str = str;
        this.current = 0;
        this.size = str.length();
    }

    @Override
    public boolean hasNext() {
        return current<size;
    }

    @Override
    public Character next() {
//        Character ch = str.charAt(current);
//        current++;
        return str.charAt(current++);
    }
}
