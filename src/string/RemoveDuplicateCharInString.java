package string;

public class RemoveDuplicateCharInString {

    public static String removeDuplicates(String str){
return str.chars().distinct().collect(StringBuilder::new,StringBuilder::appendCodePoint,StringBuilder::append).toString();
    }
    public static void main(String[] args) {
        System.out.println(removeDuplicates("programming"));
    }
}
