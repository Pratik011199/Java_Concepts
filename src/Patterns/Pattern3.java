package Patterns;

public class Pattern3 {
    public static void main(String[] args) {
        //int n=5;
        //int k=1;
        for(int i=1;i<=5;i++){
            for(int spaces=1;spaces<=5-i;spaces++){
                System.out.print(' ');
            }
            for(int stars=1;stars<=i;stars++){
                System.out.print("*");
            }
            System.out.println("\n");
        }
    }
}
