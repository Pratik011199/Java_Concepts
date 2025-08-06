package QUESTIONS;

import java.util.Arrays;
import java.util.Comparator;

public class Question2 {

    //WAP to find the second lowest element from array
    public static void main(String[] args) {
        int [] numbers ={5,13, 41,88,99,77};
        Arrays.sort(numbers);
        // for(int data: numbers) System.out.print(" "+data);
        Integer SecondHighestElemnentinArray = Arrays.stream(numbers).distinct().boxed().sorted().skip(1).findFirst().get();
        System.out.print(SecondHighestElemnentinArray);
    }

}


