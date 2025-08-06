package Collections.InterviewQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class toUppercase {
    public static void main(String[] args) {

        List<String> myList = Arrays.asList("Alice", "bob", "charles");
        List<String> result = myList.stream().map(String::toUpperCase).collect(Collectors.toList());
        System.out.println(result);
    }
}
