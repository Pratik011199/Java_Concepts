package Collections.javasoul;

//Find Nth largest element in an array

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class NthlargestlementinanArray {
    public static void main(String[] args) {
        int[] arr = {4,7,9,3,2,16};
        System.out.println(Nthlargest(arr,2));

    }
    public static int Nthlargest(int[] arr, int n){

        List<Integer> list = Arrays.stream(arr).boxed().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        return list.get(n - 1);
    }
}
