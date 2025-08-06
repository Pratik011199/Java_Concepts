package string;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//Method 1
public class ReverseString {
//        public static void main(String[] args) {
//        String s = "Pratik is a good boy";
//        String result = "";
//        for(int i =s.length()-1;i>=0;i--){
//                result += s.charAt(i);
//        }
//            System.out.println(result);
//    }
//}

//   Method 2
//      public static void main(String[] args) {
//        String s ="Pratik is a good boy";
//        String[] words = s.split(" ");
//        for(String str:words){
//            System.out.print(str+" ");
//        }
//        System.out.println("\n");
//        List<String> list = Arrays.stream(words).map((word) -> new StringBuilder(word).reverse().toString()).collect(Collectors.toList());
//        System.out.println(list);
//}

//Method 3

    public static String reverse(String str){
    return new StringBuilder(str).reverse().toString();
          }
        public static void main(String[] args) {
            System.out.println(reverse("hello"));
        }
}

