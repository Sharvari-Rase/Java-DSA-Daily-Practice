import java.util.*;
public class InvertedHalfPyramidWithNumber{
	public static void printInvertedHalfPyramidWithNumber(int n){
	for(int i=1;i<=n;i++){
	for(int j=1;j<=n-i+1;j++){
	System.out.print(j+" ");
	}
	System.out.println();
	} 
	}
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter number=");
	int n=sc.nextInt();
	printInvertedHalfPyramidWithNumber(n);
	sc.close();
	}
}