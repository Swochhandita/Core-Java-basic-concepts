package src.looping;

public class Foreachloop {
public static void main(String[] args) {
//	------foreach--------------
//	#use to read data from collection (array, list, set)
//	#syntax:
//		for( data_type var: collection) {
//			//statement
//		}
	int data[]= {3,2,4,55,64,32,44,56,11};
	System.out.println(data[5]);
	int sum=0;
	for(int x: data) {
		System.out.println(x);
		sum=sum+x;
		
	}
	System.out.println("Total= "+ sum);
}
}
