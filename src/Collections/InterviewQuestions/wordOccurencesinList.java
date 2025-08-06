package Collections.InterviewQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class wordOccurencesinList {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Alice","bob","charles","Alice","charles");
        Map<String,Long> map = list.stream().collect(Collectors.groupingBy(w->w,Collectors.counting()));
        System.out.println(map);
    }
}
