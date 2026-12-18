import java.util.*;
public class DiamondPattern{
	public static void printDiamondPattern(int n){
	//for 1st half 
	for(int i=1;i<=n;i++){
		for(int j=1;j<=n-i;j++){
			System.out.print(" ");
		}

		for(int j=1;j<=(2*i)-1;j++){
			System.out.print("*");
		}

	System.out.println();	
	}

	//for 2nd half
    //for(int i=n-i;i>=1;i--) without repeating middle row
	for(int i=n;i>=1;i--){
		for(int j=1;j<=n-i;j++){
			System.out.print(" ");
		}

		for(int j=1;j<=(2*i)-1;j++){
			System.out.print("*");
		}

	System.out.println();	
	}
}

	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	printDiamondPattern(n);

	sc.close();
	}
}