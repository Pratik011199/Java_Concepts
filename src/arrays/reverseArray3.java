package arrays;

import org.w3c.dom.ls.LSOutput;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class reverseArray3 {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1, 2, 3, 8, 5, 2);
        Collections.reverse(list);
        System.out.println(list);
    }
}
