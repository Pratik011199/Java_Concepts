package Collections.InterviewQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class convertListofStringstoUpperCase {
    public static void main(String[] args) {

        List<String> words = Arrays.asList("apple", "Banana", "Carrot");
        List<String> result  = words.stream().peek(word -> System.out.println("Original:"+ word)).map(String::toUpperCase).collect(Collectors.toList());
        System.out.println(result.toString());
    }
}
