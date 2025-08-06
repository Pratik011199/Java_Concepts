package Collections.InterviewQuestions;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class UniqueIntegers {
    public static void main(String[] args) {
        List<Integer> myList = Arrays.asList(1, 1, 85, 6, 2, 3, 65, 6, 45, 45, 5662, 2582, 2, 2, 266,
                666, 656);
     List<Integer> list = myList.stream().distinct().sorted().collect(Collectors.toList());
        System.out.println(list);

        Set<Integer> set1 = new HashSet<>(myList);
        List<Integer> result = set1.stream().collect(Collectors.toList());
        System.out.println(list);




    }
}
