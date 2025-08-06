package functions;

import java.util.Scanner;

class AdditionNum{
    int sum(int a,int b){
        int c = a+b;
        return c;
    }
}
// filename is the public lcass name and in one file the re caan be only 1 public class.
public class FunctionDemo {
 public static void main(String args[]) {

     AdditionNum obja =new AdditionNum();
     Scanner s = new Scanner(System.in);
     System.out.println("Enter the first number");
     int num1 = s.nextInt();
     System.out.println("Enter the second number");
     int num2 =s.nextInt();
     int result = obja.sum(num1,num2);
     System.out.println("The sum is "+result);
     }

    }


