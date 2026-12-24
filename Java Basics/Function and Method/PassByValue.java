public class PassByValue{
	public static void printPassByValue(int x){
	x=30;
	}

	public static void main(String args[]){
	int a=10;
	printPassByValue(a);
	System.out.print(a);
	} 
}