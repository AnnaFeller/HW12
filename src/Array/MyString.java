package Array;

import java.util.Iterator;

public class MyString implements Iterable<Character>
 {
    private StringBuilder str;
     public MyString(String str){
         this.str = new StringBuilder(str);
     }

    @Override
    public String toString() {
        return "MyString{" +
                "str=" + str +
                '}';
    }

    public StringBuilder getStr() {
        return str;
    }

    public void setStr(StringBuilder str) {
        this.str = str;
    }

    public static void main(String[] args) {
        MyString myStr = new MyString("two beer pr not two beer");
        System.out.println(myStr);
        for(Character ch: myStr){
            System.out.print("["+ch+"]");
        }
        Iterator<Character> it = myStr.iterator();
        while (it.hasNext()){
            System.out.print("["+it.next()+"]");
        }
    }

    public Iterator<Character>iterator(){
         return new MyStringIterator(str);
    }


}
