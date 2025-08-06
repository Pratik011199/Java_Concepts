package Collections.InterviewQuestions;

import java.util.Arrays;
import java.util.List;

public class CountTheElements {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,7,5,4,9);
        Long count = list.stream().count();
        System.out.println(count);
    }
}
