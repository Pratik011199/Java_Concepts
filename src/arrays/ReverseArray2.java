package arrays;

import java.util.stream.IntStream;

public class ReverseArray2 {
    public static void main(String[] args) {
        int[] arr = {1, 5, 7, 3, 4, 9};
        int[] reversedorder = IntStream.range(0, arr.length).map(i -> arr[arr.length-1 - i]).toArray();
        System.out.println(reversedorder.toString());
    }
}
