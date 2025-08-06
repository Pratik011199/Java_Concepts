package Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class iterableExample {
    public static void main(String[] args) {
        List<Integer> values = new ArrayList<>();
        for (int i = 1; i <= 4; i++) {
            values.add(i);
        }
        System.out.println("List of integers is " + values);
        Iterator<Integer> valueIterators = values.iterator();
        while (valueIterators.hasNext()) {
            int val = valueIterators.next();
            System.out.println(val);
            if (val == 3) {
                valueIterators.remove();
            }
        }
        System.out.println("Testing foreach loop");
        for (int val : values) {
            System.out.println(val);
        }
        System.out.println("testing forEach method");
        values.forEach((Integer val) -> System.out.println(val));
    }
}
