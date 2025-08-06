package arrays;


import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class DuplicateElements {
    public static void main(String[] args) {

        IntStream.of( 1, 2, 3, 2, 1, 2, 3, 4, 2, 2, 2 )
                .boxed()
                .collect( Collectors.groupingBy( Function.identity(), Collectors.counting() ) )
                .entrySet()
                .stream()
                .filter( p -> p.getValue() > 1 )
                .map( Map.Entry::getKey )
                .collect( Collectors.toList() ).forEach(System.out::print);

    }
}
