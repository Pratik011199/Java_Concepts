package InterviewQuestions;

import java.util.*;
import java.util.stream.Collectors;

    public class IntegerListToMap {
        public static void main(String[] args) {
            List<Integer> intList = Arrays.asList(1, 2, 3, 4, 5,5);

            // Convert list to map using Stream API
//            Map<String, Integer> intMap = intList.stream()
//                    .collect(Collectors.toMap(String::valueOf, i -> i));

            Map<String, Integer> intMap = intList.stream()
                    .collect(Collectors.toMap(String::valueOf, i -> i, (existing, replacement) -> existing));

            // Print the resulting map
            System.out.println(intMap);
        }
    }