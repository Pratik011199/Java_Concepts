package Collections.InterviewQuestions;

import java.util.Arrays;
import java.util.List;

public class distinct {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 4,6,6);
//       List<Integer> evennumbers = list.stream().filter(n -> n%2==0).collect(Collectors.toList());
//        for(Integer e : evennumbers ){
//            System.out.println(e);
//        }
        list.stream().distinct().forEach(System.out::println);
    }
}