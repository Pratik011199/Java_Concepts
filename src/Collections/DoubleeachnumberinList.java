package Collections;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DoubleeachnumberinList {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,3,5,7,9);
        List<Integer> result = list.stream().map(n -> n*2).collect(Collectors.toList());
        System.out.println(result);
    }
}
