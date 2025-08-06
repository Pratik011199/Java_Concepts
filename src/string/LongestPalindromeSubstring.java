package string;

public class LongestPalindromeSubstring {
    public static void main(String[] args) {
        String str = "babad";
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            for (int j = i; j < str.length(); j++) {
                String sub = str.substring(i, j + 1);
                if (isPalindrome(sub) && sub.length() > result.length()) {
                    result = sub;
                }
            }
        }
        System.out.println("Longest Palindrome substring is " +result);
    }

    private static boolean isPalindrome(String s) {
       return s.equals(new StringBuilder(s).reverse().toString());
    }
}
