package arrays;

import java.util.Scanner;

public class Swap {

public static void main(String[] args) {
    Scanner s = new Scanner(System.in);
    //int[] arr1 = new int[5];
    int[] arr = {1,45,2,78,43};
   // System.out.println("Enter the elements");
   // for(int i=0;i<arr1.length;i++){
   //     arr1[i]=s.nextInt();
  //  }
    Swap(arr,1,2);
    for(int i=0;i<arr.length;i++){
        System.out.println(arr[i]);

    //for(int num: arr){
  //      System.out.println(num+" ");
    }

}
public static void Swap(int[] arr, int index1, int index2){
    int temp=arr[index1];
    arr[index1]=arr[index2];
    arr[index2]=temp;
}
}
