
public class ArrayInput{
	public static void modifyArray(int arr[]){
	arr[0]=100;
	}

	public static void main(String args[]){
	int marks[]={10,20,30};

    modifyArray(marks);

    for(int i=0;i<marks.length;i++)
    System.out.print(marks[i]+" ");

	}
	
}