package QUESTIONS;

import java.util.*;
//WAP to find the longest string from array in Java8
public class Question5 {
    public static void main(String[] args) {
        String[] names= {"sumit","rahul","Pratik","Yuvraj","Humayun"};
        //String longest = Arrays.stream(names).max(Comparator.comparingInt(String::length)).get();
        String longest1 = Arrays.stream(names).reduce((x,y)->x.length()>y.length()?x:y).get();
      //  System.out.print(longest);
        System.out.print(longest1);
    }

}
