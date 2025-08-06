package Collections.javasoul;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class test{
    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(10, 20, 10, 30, 20, 40, 10,55,27);
        Map<Integer, Long> map = numbers.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        map.entrySet().stream().filter(entry->entry.getValue() > 1).forEach(entry -> System.out.println(entry.getKey() + " " + entry.getValue()));

    }
}
