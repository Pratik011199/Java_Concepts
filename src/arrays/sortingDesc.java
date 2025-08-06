package arrays;

import java.util.*;
import java.util.stream.Collectors;

public class sortingDesc {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,4,3,2,1);
        Set<Integer> set = new HashSet<>(list);
        System.out.println(set);
        List<Integer> result1 = list.stream().distinct().sorted().toList();
        List<Integer> result2 = list.stream().distinct().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(result1);
        System.out.println(result2);

        }
    }
