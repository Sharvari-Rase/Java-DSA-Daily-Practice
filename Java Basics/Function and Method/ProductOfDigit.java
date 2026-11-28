import java.util.*;
public class ProductOfDigit{
	public static int product(int n){
		int product=1;
		//edge case
		if(n==0){
			return 0;
		}
	n = Math.abs(n);
	
	while(n>0){
	  int rem=n%10;
	  product=product*rem;
	  n=n/10;
	}
	return product;
}
	public static void main(String args[]){
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter a number ");
	int n=sc.nextInt();
	System.out.println("Product of Digit = "+product(n));
	sc.close();
	}
}