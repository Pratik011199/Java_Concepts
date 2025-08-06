package string.RemoveDigitsFromString;

public class replaceAll {
    public static void main(String[] args) {
        String str = "ABC2395DOE28CJ4";
        System.out.println(removeDigits(str));

    }
public static String removeDigits(String s){
        return s.replaceAll("\\d","");
}
}

