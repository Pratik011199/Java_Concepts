package string;

public class ExtractDigitsAndSumofDigits {
    public static void main(String[] args) {
        String str = "AFFHHF284N0WD8RBS8";
        int sum = 0;
        for(int i =0;i<=str.length()-1;i++){
            char ch = str.charAt(i);
            if(Character.isDigit(ch)){
                sum += Integer.parseInt(String.valueOf(ch));
            }
        }
        System.out.println(sum);
    }

}
