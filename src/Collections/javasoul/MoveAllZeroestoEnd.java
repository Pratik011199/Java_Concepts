package Collections.javasoul;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MoveAllZeroestoEnd {
    public static void main(String[] args) {
        int[] arr = {3,6,0,9,4,2,0,8,1,0,2};
        int[] arr1 = Arrays.stream(arr).filter(e->e>0).distinct().toArray();
        long res = Arrays.stream(arr).filter(i-> i==0).count();
       int[] arr3 = IntStream.concat(Arrays.stream(arr1),Arrays.stream(new int[(int)res])).toArray();
        System.out.println(Arrays.toString(arr3));
       }

}
