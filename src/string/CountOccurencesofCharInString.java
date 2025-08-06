package string;

public class CountOccurencesofCharInString {
    public static int countChar(String  str, char ch){
        return (int) str.chars().filter(c -> c == ch).count();
    }

    public static void main(String[] args) {
        System.out.println("the occurences of l " + "in the string hello is "+ countChar("hello",'l') );
    }
}
