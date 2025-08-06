package Collections;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class test123 {
    public static void main(String[] args) {
        int[] arr = {3,2,1,0};
        List<Integer> list = Arrays.stream(arr).boxed().distinct().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        if (list.size() >= 3) {
            System.out.println("Third largest is " + list.get(2));
        } else if (!list.isEmpty()) {
            System.out.println("Less than 3 distinct elemnts. Max is " + list.get(0));
        } else {
            System.out.println("Array is empty.");
        }

    }
}
