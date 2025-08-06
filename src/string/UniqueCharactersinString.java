package string;

public class UniqueCharactersinString {
    public static void main(String[] args) {
        String str = "swiss";
        String uniques = "";
        char[] ch = str.toCharArray();
        for(char c:ch){
            if(str.indexOf(c)==str.lastIndexOf(c)){
                   uniques+=c;
            }
        }
        System.out.println(uniques);
    }
}
