import java.util.*;
public class InvertedNumberTriangle{
	public static void printPattern(int n){
	for(int i=0;i<=n-1;i++){
	  for(int j=1;j<=n-i;j++){
       	System.out.print(j+" ");
	  }
	System.out.println();
	}
}

	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	printPattern(n);

	sc.close();
	}
}


