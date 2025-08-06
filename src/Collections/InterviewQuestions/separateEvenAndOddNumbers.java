package Collections.InterviewQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class separateEvenAndOddNumbers {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 5, 3, 8, 5);
        Map<Boolean,List<Integer>> result = list.stream().collect(Collectors.partitioningBy(n->n%2==0));
        System.out.println(result);
    }
}
