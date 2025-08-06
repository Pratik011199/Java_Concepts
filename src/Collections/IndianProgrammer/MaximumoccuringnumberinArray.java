package Collections.IndianProgrammer;

import java.util.NavigableMap;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MaximumoccuringnumberinArray {
    public static void main(String[] args) {
        int[] arr = {1,2,2,5,7,8,4,5,0,2,2,2,4,9,1,6,5,5,5,5};
        NavigableMap<Integer,Integer> result = IntStream.of(arr).boxed().collect(Collectors.groupingBy(i->i)).entrySet().stream().collect(Collectors.toMap(e->e.getValue().size(), e->e.getKey(), (a, b)->b, TreeMap::new));
        System.out.println(result.lastEntry().getValue()+" occurs maximum number of times " + result.lastKey());
    }
}
