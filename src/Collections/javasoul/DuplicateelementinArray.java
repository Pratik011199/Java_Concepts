package Collections.javasoul;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DuplicateelementinArray {
    public static void main(String[] args) {
        int[] arr = {2,4,8,3,4,9,9,6};
      Map<Integer,Long> map =  Arrays.stream(arr).boxed().collect(Collectors.groupingBy(e-> e, Collectors.counting()));
      List<Integer> list = map.entrySet().stream().filter(e-> e.getValue()>1).map(e->e.getKey()).collect(Collectors.toList());
      list.forEach(e-> System.out.println(e));
    }
}
