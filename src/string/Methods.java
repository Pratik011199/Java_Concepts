package string;

public class Methods {
    public static void main(String[] args) {
//    String s ="genie ashwani";
//    System.out.println(s.length());
//    for(int i=0;i<s.length();i++){
//        System.out.print(s.charAt(i));
//    }

    // creating objects outside string pool in heap memory
        StringBuilder builder = new StringBuilder();
        for(int i=0;i<=26;i++){
            char ch = (char)('a'+i);
            builder.append(ch);
        }
        System.out.println(builder.toString());
//        System.out.println(s3);
////    System.out.println(s3.charAt(1));
////    int res =s1.compareTo(s2);
////    System.out.println(res);
////    String s4 = "Sonu Panda is a good boy";
////    System.out.println(s4.contains("is"));
////    System.out.println(s4.indexOf('i'));
////    System.out.println(s4.lastIndexOf('i'));
    }
}
