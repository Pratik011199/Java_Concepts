package string;

import java.util.Arrays;
import java.util.HashMap;

public class practice {
    public static void main(String[] args) {
//        String str ="Interview";
//        StringBuilder reverse = new StringBuilder();
//        for(int i =str.length()-1;i>=0;i--){
//            reverse.append(str.charAt(i));
//        }
//
//        System.out.println(reverse);

//        String str1 = "lisften";
//        String str2 = "silent";
//        char[] arr1 = str1.toCharArray();
//        char[] arr2 = str2.toCharArray();
//        Arrays.sort(arr1);
//        Arrays.sort(arr2);
//        if(Arrays.equals(arr1,arr2)){
//            System.out.println("They are anagrams");
//        }
//        else{
//            System.out.println("They are not anagrams");
//        }
        String str = "Hello World";
        HashMap<Character,Integer> freq = new HashMap<>();
        for(char c:str.toCharArray()){
            freq.put(c,freq.getOrDefault(c,0)+1);
        }
        System.out.println(freq);
    }
}
