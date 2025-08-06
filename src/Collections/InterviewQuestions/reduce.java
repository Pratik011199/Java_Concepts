package Collections.InterviewQuestions;

import org.w3c.dom.ls.LSOutput;

import java.util.Arrays;
import java.util.List;

public class reduce {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1, 5, 3, 8, 5);
        Integer result = list.stream().reduce(0, Integer::sum);
        System.out.println(result);
    }
}
