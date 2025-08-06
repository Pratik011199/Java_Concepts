package Collections.InterviewQuestions;

// WAP Given a list of integers, find out all the even numbers that exist in the list using Stream functions

import java.util.Arrays;
import java.util.List;

public class FilterEvenNumbers {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,2,3,4,5,6);
//       List<Integer> evennumbers = list.stream().filter(n -> n%2==0).collect(Collectors.toList());
//        for(Integer e : evennumbers ){
//            System.out.println(e);
//        }
        list.stream().filter(n -> n%2==0).forEach(System.out::println);

    }
}
