package Patterns;

public class Pattern2 {
    public static void main(String[] args) {
    //int n=5;
    //int k=1;
    for (int i = 1; i <= 5; i++) {
        for (int j = 5; j >= i; j--) {
            System.out.print("*");

        }
        System.out.println("\n");
        // k=k+1;
    }
}
}
