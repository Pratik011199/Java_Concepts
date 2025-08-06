package QUESTIONS;

import java.util.Scanner;



public class All3digitsArmstrongNumbers extends Armstrong_Number{
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("All the armstrong numbers are");
        for (int i = 100; i < 1000; i++) {
            if (checkArmstrongNumber(i)) {
                System.out.println(i);
            }
        }

    }
    }