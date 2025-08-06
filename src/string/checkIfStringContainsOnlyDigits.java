package string;

public class checkIfStringContainsOnlyDigits {
    public static boolean containsOnlyDigits(String str){
        return str.matches("\\d+");
    }
    public static void main(String[] args) {
        System.out.println(containsOnlyDigits("1a2345"));
    }
}
