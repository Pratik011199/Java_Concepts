package string;

public class CountNumberOfVowelsAndConsonants {
    public static void main(String[] args) {
        String str = "Hello World";
        int vowels = 0;
        int consonants = 0;
        for(char c : str.toLowerCase().toCharArray()){
            if(c>='a' && c<='z'){
                if("aeiou".indexOf(c) != -1){
                    vowels++;
                }
                else{
                    consonants++;
                }
            }

        }
        System.out.println("Number of vowels in the string " + str + "is " + vowels);
        System.out.println("Number of consonants in the string " + str + "is " + consonants);
    }
}
