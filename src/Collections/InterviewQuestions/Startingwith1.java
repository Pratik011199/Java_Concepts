package Collections.InterviewQuestions;

import java.util.Arrays;
import java.util.List;

public class Startingwith1 {
    public static void main(String[] args) {
       List<Integer> myList = Arrays.asList(10,15,8,49,25,98,32,11);
       System.out.println(myList);
              myList.stream()
              .map(s -> s + "") // Convert integer to String
              .filter(s -> s.startsWith("1"))
              .forEach(System.out::println);

        /* or can also try below method */
//        List<String> list = Arrays.stream(myList).boxed()
//                .map(s -> s + "")
//                .filter(s -> s.startsWith("1"))
//                .collect(Collectors.toList());
//        System.out.println(list);

    }
}

