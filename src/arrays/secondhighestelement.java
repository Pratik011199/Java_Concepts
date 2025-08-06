package arrays;
import java.util.*;
import java.util.stream.Collectors;

public class secondhighestelement {
    public static void main(String[] args) {
        int[] arr = {1,7,3,6,2,9,9};
        System.out.println(arr);
        List<Integer> list = Arrays.stream(arr).boxed().toList();
        Set<Integer> set = new HashSet<>(list);
        System.out.println(set.stream().skip(set.size()-2).findFirst().get());//.collect(Collectors.toList()).forEach(System.out::println);


    }
}
