package arrays;
import java.util.*;
public class Sorting {
  public static void BubbleSort(int[] arr){

  }

    public static void main(String[] args){
    int[] arr = {7,4,9,1,3,6};
   // Scanner s =new Scanner(System.in);
   // int n = s.nextInt();
   // System.out.println("Enter the elemnets of the array");
    //    for (int i = 0; i < arr.length; i++) {
    //        arr[i]=s.nextInt();
    //    }
        //BubbleSort(arr);
        Arrays.sort(arr);
        System.out.println("The sorted array is");
        for(int data:arr){
            System.out.print(" "+data);
        }
        System.out.print("\n");
        System.out.println("The min element is "+ arr[0]);
        System.out.println("The max element is "+arr[arr.length-1]);
       // printArray(arr);
    }
}
