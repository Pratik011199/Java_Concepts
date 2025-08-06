package Collections.InterviewQuestions;
import java.util.*;
public class Iterrator {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<Integer>();
        for(int i =1;i<=5;i++){
            list.add(i*5);
        }
        System.out.print("Display using Iterator:");
        Iterator<Integer> itr =list.iterator();
        while(itr.hasNext()){
            Integer ele= itr.next();
            System.out.print(" "+ele);
        }

    }
}
