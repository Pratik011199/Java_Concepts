package Collections.javasoul;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class duplicateIntegers {

    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,5,2,8,4,6,9,2,5,8,9);
        Map<Integer, Long> resMap = list.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        resMap.entrySet().stream().filter(entry -> entry.getValue()>1).forEach(entry-> System.out.println(entry.getKey() + " "+entry.getValue()));
    }
}
