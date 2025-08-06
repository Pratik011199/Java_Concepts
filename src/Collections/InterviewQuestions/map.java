package Collections.InterviewQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class map {
    public static void main(String[] args) {

    List<String> list = Arrays.asList("Apple","Banana","Carrot","Dosa");
    List<String> str = list.stream().map(String::toUpperCase).collect(Collectors.toList());
    System.out.println(str.toString());
}
}