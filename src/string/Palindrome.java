package string;


//Method 1
public class Palindrome {
//    public static void main(String[] args) {
//        String str = "TENET";
//        String reversed = new StringBuilder(str).reverse().toString();
//        if(str.equals(reversed)){
//            System.out.println(str + " is a palindrome string");
//        }
//        else{
//            System.out.println(str + " is not a palindrome string");
//        }
//    }
//}

//Method 2
public static boolean isPalindrome(String str){
    return str.equals(new StringBuilder(str).reverse().toString());
}

public static void main(String[] args) {
    System.out.println(isPalindrome("TENET"));
}
}