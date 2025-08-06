package Collections.InterviewQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class flatmap {
    public static void main(String[] args) {
        List<List<Integer>> nestedList = Arrays.asList(Arrays.asList(1,6,4),Arrays.asList(2,9,7),Arrays.asList(3,5,8));
        List<Integer> result = nestedList.stream().flatMap(List::stream).collect(Collectors.toList());
        System.out.println(result);
    }
}
