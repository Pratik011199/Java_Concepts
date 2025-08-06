package QUESTIONS;

import java.util.Arrays;
import java.util.Comparator;

//WAP to find the second highest element from array
public class Question1 {
    public static void main(String[] args) {
        int [] numbers ={5,13, 41,88,99,77};
        Arrays.sort(numbers);
       // for(int data: numbers) System.out.print(" "+data);
        Integer SecondHighestElemnentinArray = Arrays.stream(numbers).boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.print(SecondHighestElemnentinArray);
    }

}
