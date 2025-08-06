package QUESTIONS;

import java.util.*;
import java.util.stream.Collectors;

//WAP to find elements from Array start with 2
public class Question4 {
    public static void main(String[] args) {
        int arr[] = {12,22,45,32,23,28,20};
        List<Integer> startsWith2 = Arrays.stream(arr).boxed().filter(n->String.valueOf(n)
                        .startsWith("2"))
                .collect(Collectors.toList());
        System.out.println(startsWith2);
    }
}
