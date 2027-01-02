//Find smallest Number from the Array Elements without using min function
import java.util.*;
public class FindMinimumElement{
    public static int findMin(int[] arr){
        int smallest=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]<smallest){
                smallest=arr[i];
            }
        }
        return smallest;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Array Size");
        int size=sc.nextInt();

        int[] arr=new int[size];

        System.out.println("Enter Array Element");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }

        System.out.println("Smallest Array Element="+findMin(arr));
    }
}