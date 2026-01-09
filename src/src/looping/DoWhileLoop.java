package src.looping;

public class DoWhileLoop {
public static void main(String[] args) {
//	-------do while--------(gives one chance to run the code)
//	syntax:
//		do {
//			//statement
// 
//		}while(condition);
	int n= 7;
	int i= 1;
	do {
		System.out.println(n+" * " +i+" = "+ (n*i));
		i++;
	}while(i<=10);
}
}
