package string;

import java.util.HashMap;
import java.util.Map;

public class firstnonrepeating {
    public static int firstUniqChar(String s) {

            Map<Character, Integer> countMap = new HashMap<>();
            for (char c : s.toCharArray()){
                countMap.put(c, countMap.getOrDefault(c,0)+1);
            }
            for(int i =0;i<s.length();i++){
                if(countMap.get(s.charAt(i)) == 1){
                    return i;
                }
            }
            return -1;
        }
   public static void main (String[]args) {
       String s1 = "leetcode";
       String s2 = "aabbcc";

       System.out.println(firstUniqChar(s1)); // Output: 0
       System.out.println(firstUniqChar(s2)); // Output: -1
}
}
