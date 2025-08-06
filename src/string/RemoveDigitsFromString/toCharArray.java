package string.RemoveDigitsFromString;

public class toCharArray {
    public static void main(String[] args) {
        String str= "ABC2395DOE28CJ4";
        System.out.println(removeDigits(str));
    }
    public static String removeDigits(String s){
        char[] ch = s.toCharArray();
        String result = "";
        for(int i =0;i<s.length();i++){
            if(!Character.isDigit(s.charAt(i))){
                result += s.charAt(i);
            }
        }
        return result;
    }
}
