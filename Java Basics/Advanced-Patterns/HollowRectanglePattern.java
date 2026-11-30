import java.util.*;
public class HollowRectanglePattern{
	public static void hollowRectangle(int totalRows, int totalColumns){
	//outer loop
	for(int i=1;i<=totalRows;i++){
		//inner loop
		for(int j=1;j<=totalColumns;j++){
			if(i==1||i==totalRows||j==1||j==totalColumns){
			System.out.print("*");
			}else{
				System.out.print(" ");

			}
		}
					System.out.println();

	}
}
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter Number of Rows = ");
	int totalRows=sc.nextInt();
	System.out.println("Enter Number of  Columns = ");
	int totalColumns=sc.nextInt();
	hollowRectangle(totalRows,totalColumns);

	sc.close();
	}
}