package Collections.InterviewQuestions;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class NumberofCharactersinString {

        public static void main(String args[]){

            String input= "dinodance";

//            Map<Character, List<Integer>> char = IntStream.range(0.str.length()).boxed().collect(Collectors.groupingBy(str::charAt());
//            char.entrySet().getValues().size() > 1).forEach(entry -> entry.getValues().size() > 1).forEach(entry -> { char ch = entry.getKey()
//                List<Integer> indices = entry.getValues();
//                system.out.println(ch + indices.size() + indices);});
//        }

           Map<String, Long> collect = Arrays.stream(input.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
            System.out.println(collect);
    }
}
