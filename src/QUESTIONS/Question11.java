package QUESTIONS;

//WAP to remove duplicates in a ArratList
import java.util.*;
public class Question11 {
    public static void main(String[] args) {
        List<Integer> list= new ArrayList<>();
        for(int i=1;i<=4;i++){
            list.add(i+2);
            list.add(i+3);
        }
        System.out.println(list);
        Set<Integer> set= new HashSet<>(list);
        System.out.print(set);
    }
}
