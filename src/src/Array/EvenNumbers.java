package src.Array;

public class EvenNumbers {
public static void main(String[] args) {
	//3.WAP to store and print even and odd numbers from 1 to 100.
	int even[]= new int[50];
	int index=0;
	for(int i=1;i<=100;i++) {
		if(i%2==0) {
			even[index]=i;//here index is given to show that the element i will be stored in given index.
			index++;//here we need to increase the index so that even array can store next value.
		}
	}
	for(int i=0;i<even.length;i++) {
		System.out.print(even[i]+ " ");
	}
	System.out.println();
	int odd[]= new int[50];
	int index1= 0;
	for(int i= 1;i<=100;i++) {
		if(i%2!=0) {
			odd[index1]=i;
			index1++;
		}
	}
	for(int i=0;i<odd.length;i++) {
		System.out.print(odd[i]+" ");
	}
	
}
}
