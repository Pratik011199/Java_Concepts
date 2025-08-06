package Collections.InterviewQuestions;

import java.util.Arrays;
import java.util.List;

//WAP Given the list of integers, find the first element of the list using Stream functions?
public class FirstElementinList {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,7,5,4,2,9);
        list.stream().findFirst().ifPresent(System.out::println);
    }
}
