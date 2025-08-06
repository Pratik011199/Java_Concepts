package Collections.javasoul;

import java.util.HashMap;
import java.util.Map;

// WAP to find the longest substring without repeating character
public class longestsubstringwithoutrepeating {
    public static void main(String[] args) {
        String str = "pwwkew";
        System.out.println(getSubstring(str));
    }
    public static String getSubstring(String str){
        int start = 0;
        int longestsubstringlength = 0;
        String longest = "";
        Map<Character,Integer> keyIndex  = new HashMap<>();
        for(int current = 0;current<str.length();current++){
            char currentchar = str.charAt(current);
            if(keyIndex.containsKey(currentchar) && keyIndex.get(currentchar) >= start){
start = keyIndex.get(currentchar)+1;
            }
            keyIndex.put(currentchar,current);
            int currentsubLength = current - start+1;
            if(currentsubLength>longestsubstringlength){
                longestsubstringlength=currentsubLength;
                longest=str.substring(start,current+1);
            }
        }
        return longest;



    }

}
