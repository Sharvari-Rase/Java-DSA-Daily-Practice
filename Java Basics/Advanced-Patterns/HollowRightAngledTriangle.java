/* Print  Hollow Right-Angled Triangle
 Expected output:

*
**
* *
*  *
***** 

*/
import java.util.*;
public class HollowRightAngledTriangle{

		public static void printHollowRightAngledTriangle(int rows){
			for(int i=1;i<=rows;i++){
				for(int j=1;j<=i;j++){
					if(j==1||i==rows||i==j){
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
			System.out.println("Enter rows");
			int rows=sc.nextInt();
			printHollowRightAngledTriangle(rows);
			sc.close();
		}
}
