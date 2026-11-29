import java.util.*;
public class InvertedRotatedHalfPyramid {
    public static void printInvertedRotatedHalfPyramid(int n ){
       //Outer loop
        for(int i=1;i<=n;i++){
            //inner loop for space
            for(int j=1;j<=n-i;j++){
                System.out.print("");
            }

            //inner loop for *
            
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number");
        int n=sc.nextInt();
        printInvertedRotatedHalfPyramid(n);

        sc.close();
    }
}

