package Collections.javasoul;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

// Find missing number in an array using stream API

public class FindmissingnumberinArray {
    public static void main(String[] args) {
        int[] arr = {2, 3, 4, 5};
        List<Integer> list = Arrays.stream(arr).filter(i-> i>0).sorted().distinct().boxed().collect(Collectors.toList());
        int missingnumber = IntStream.rangeClosed(1,list.size()+1).filter(i-> list.contains(i)).findFirst().orElse(1);
        System.out.println(missingnumber);
    }
}
