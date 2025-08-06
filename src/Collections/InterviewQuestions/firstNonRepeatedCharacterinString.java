package Collections.InterviewQuestions;

public class firstNonRepeatedCharacterinString {
    public static void main(String[] args) {
        String input = "swiss";
        Character res = input.chars().mapToObj(c->(char)c).filter(ch->input.indexOf(ch)==input.lastIndexOf(ch)).findFirst().orElse(null);
        System.out.println(res);
    }
}
