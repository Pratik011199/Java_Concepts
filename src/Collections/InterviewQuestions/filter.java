package Collections.InterviewQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class filter {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,4,7,3,9,9,6);
        List<Integer> result = list.stream().filter(n -> n > 5).collect(Collectors.toList());
        for(Integer e : result ) {
            System.out.println(e);
        }
    }
}
