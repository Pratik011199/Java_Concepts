package QUESTIONS;

import java.util.Scanner;

public class Armstrong_Number {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = s.nextInt();
        boolean ans = checkArmstrongNumber(n);
        System.out.println(ans);
    }


    public static boolean checkArmstrongNumber(int n) {
       boolean flag = false;
            if(n<=1){
              flag =false;
        }
        int temp= n;
        int sum=0;
        while(temp>0)
    {
        int rem = temp % 10;
        sum+=(rem*rem*rem);
        temp = temp / 10;
    }
        if(sum==n) {
            flag = true;
        }
return flag;
        }
    }
