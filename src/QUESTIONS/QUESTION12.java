package QUESTIONS;
import java.util.stream.*;
import java.util.*;
import java.util.function.*;


//WAP to find the frequency f elements in aa array
public class QUESTION12 {
    public static <Integer> Map<Integer, Long> frequencyMap(Stream<Integer> elements) {
        return elements.collect(
                Collectors.groupingBy(
                        Function.identity(),
                        HashMap::new, // can be skipped
                        Collectors.counting()
                )
        );
    }

    public static void main(String args[]) {
        int[] numbers = {1, 2, 2, 2, 3, 3};
        System.out.println(frequencyMap(Arrays.stream(numbers).boxed()));

    }
}