import java.util.*;
public class CubeNumber{
	public static int printcubeofnumber(int n){
	int result=n*n*n;
	return result;
	}

	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter number");
	int n=sc.nextInt();
	System.out.print("Number Cube is "+printcubeofnumber(n));

	sc.close();
	}
}