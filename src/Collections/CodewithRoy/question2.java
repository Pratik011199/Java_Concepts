package Collections.CodewithRoy;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

//input:- mohan, debjeet, harsh, debjeet
// Name of the person- no of times repeated
// Sorted in descending order
public class question2 {
    public static void main(String[] args) {
//        List<String> list = List.of("mohan","debjeet","harsh","debjeet");
//       Map<String,Long> map = list.stream().collect(Collectors.groupingBy(s->s,Collectors.counting())).entrySet().stream().sorted((m1,m2)->Long.compare(m2.getValue(),m1.getValue())).collect(Collectors.toMap(m->m.getKey(),m->m.getValue()));
//        System.out.println(map);
//
//    }

        String input = "Java Groovy Scala Kotlin Java Environment";
   Arrays.stream(input.split(" "))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .forEach(entry -> System.out.println(entry.getKey() + " :  " + entry.getValue()));
    }
}