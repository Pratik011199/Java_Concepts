package Collections.InterviewQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class groupingBy {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("alice","bob","charles");
        Map<Integer, List<String>> result = list.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(result);
    }
}
