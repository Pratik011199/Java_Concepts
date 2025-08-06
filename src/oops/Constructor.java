package oops;
import java.util.Scanner;


public class Constructor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the real part of the complex number");
        int num1 = sc.nextInt();
        System.out.println("Enter the imaginary part of the complex number");
        int num2 = sc.nextInt();
        System.out.println("Enter the real part of the complex number");
        int num3 = sc.nextInt();
        System.out.println("Enter the imaginary part of the complex number");
        int num4 = sc.nextInt();
        Complex obj1 = new Complex(num1,num2);
        Complex obj2 = new Complex(num3,num4);
        System.out.println("The first complex number is");
        obj1.print();
        System.out.println("The second complex number is");
        obj2.print();
        Complex obj3=obj1.add(obj2);
        System.out.println("The sum is");
        obj3.print();

    }
}
class Complex {
    int a;
    int b;

    public Complex(int c, int d) {
        this.a = c;
        this.b = d;
    }

    void print() {
        System.out.println(a+ " + " +b + "i");
    }
    Complex add(Complex obj2){
        Complex obj3 =new Complex(a+obj2.a,b+obj2.b);
        return obj3;
    }
}