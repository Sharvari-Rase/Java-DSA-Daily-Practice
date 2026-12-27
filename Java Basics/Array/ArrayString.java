
import java.util.*;

public class ArrayString {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Size of Array");
        int size = sc.nextInt();
        sc.nextLine();

        String arr[] = new String[size];

        System.out.println("Enter Array Elements:");

        for(int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextLine();
        }

        System.out.println("Array Elements:");

        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
