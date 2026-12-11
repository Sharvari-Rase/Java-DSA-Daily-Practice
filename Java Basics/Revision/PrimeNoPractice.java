import java.util.*;
public class PrimeNoPractice{
	boolean isPrime;

	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number");
		int n=sc.nextInt();

		boolean isPrime=true;

		if(n<=1){
			isPrime=false;
		}

		for(int i=2;i<=n-1;i++){
			if(n%i==0){
				isPrime=false;
				break;
			}
		}

		if(isPrime==true){
			System.out.println("This is Prime Number");
		}else{
			System.out.println("This is not Prime Number");
		}


		sc.close();
	}
	
}