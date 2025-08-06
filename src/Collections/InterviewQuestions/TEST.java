package Collections.InterviewQuestions;
//Reverse string using Java 8
//
//String input = "how are you doing"
//
//output = "doing you are how"
public class TEST {
    public static void main(String[] args) {
        String input = "how are you doing";
        String res = "";
        for(int i=input.length()-1;i>0;i--){
            res+=input.charAt(i);
        }
        System.out.println(res);
    }

}
