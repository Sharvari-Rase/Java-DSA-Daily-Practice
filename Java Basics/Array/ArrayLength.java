import java.util.*;
public class ArrayLength{
	public static void printArrayElementsAndLength(int n[]){
	for(int i=0;i<n.length;i++){
		System.out.println("Array Element = "+n[i]);
	}
	System.out.print("Array Length="+n.length);
	}
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter Size of Array");
	int size=sc.nextInt();
	int n[]=new int[size];

	System.out.println("Enter Array Element=");
	for(int i=0;i<n.length;i++){
		n[i]=sc.nextInt();
	}

	printArrayElementsAndLength(n);

	sc.close();
	}
}