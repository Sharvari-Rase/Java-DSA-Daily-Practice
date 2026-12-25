//pass by value and pass by referance combo program

public class PassByValueAndArrayModification{
	public static void modifyArrayAndValue(int x[], int y){
	x[0]=800;
	y=70;
	}

	public static void main(String args[]){
	int a[]={10,20,30};

	int b=10;

	modifyArrayAndValue(a,b);
	for(int i=0;i<a.length;i++){
	System.out.print(a[i]+" ");

	}
	System.out.println();
	System.out.println("Value "+b);

	}
}