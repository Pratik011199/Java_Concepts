package Collections.InterviewQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DuplicateCharactersinString {
    public static void main(String[] args) {

    String input= "dinodance";

    // Map<Integer,Map<String,Long>> collect = Arrays.stream(input);collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream().filter(ele -> ele.getValue() > 1).map(Map.Entry ::getKey).collect((Collectors.toList()))
  List<String> duplicateString = Arrays.stream(input.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream().filter(ele -> ele.getValue() > 1).map(Map.Entry ::getKey).collect((Collectors.toList()));
           System.out.println(duplicateString);
}
}