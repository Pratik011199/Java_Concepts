package QUESTIONS;

//WAP to find the highest paid salary employee from each department
public class Question3 {

    public static void main(String[] args) {
     String str = "Ja@*#v%a";
     for(int i = 0;i<str.length()-1;i++){
         char ch =str.charAt(i);
     }

     long count = str.chars().filter(ch-> !Character.isLetterOrDigit(ch) && !Character.isWhitespace(ch)).count();
     System.out.println(count);
    }
}
