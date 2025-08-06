package Collections.CodewithRoy;

import java.util.Scanner;

//Print all numbers from 0 to 10 without using for loop
public class question3 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the number upto which elements will be printed");
        int n =s.nextInt();
        System.out.println(printNumbers(n));
    }
    static int printNumbers(int n){
        if(n==0){
            return n;
        }
        System.out.println(n);
            return printNumbers(n-1);
        }


}
