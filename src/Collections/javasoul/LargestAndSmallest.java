package Collections.javasoul;

import java.util.Arrays;
import java.util.List;

public class LargestAndSmallest {
    public static void main(String[] args) {
        int[] arr = {2, 5, 8, 3, 6, 1, 7, 34};
        int result = Arrays.stream(arr).min().orElseThrow(() -> new IllegalArgumentException("Empty Array"));
        System.out.println(result);
        int result1 = Arrays.stream(arr).max().orElseThrow(() -> new IllegalArgumentException("Empty Array"));
        System.out.println(result1);

        int min = arr[0];
        int max = arr[0];
        for(int i = 1;i < arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println("Minimum: "+min+"\t Maximum: "+max);
    }
}
