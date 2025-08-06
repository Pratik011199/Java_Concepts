package Collections.InterviewQuestions;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class sort {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("John", "Jack", "Bibek", "Anand", "Pratik");
       // List<String> duplicateString =list.stream().sorted().collect((Collectors.toList()));
        List<String> duplicateString =list.stream().sorted(Comparator.reverseOrder()).collect((Collectors.toList()));
        System.out.println(duplicateString);
    }
}