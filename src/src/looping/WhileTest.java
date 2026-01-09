package src.looping;

public class WhileTest {
//------while loop--------
//#syntax:
//	while(condition) {
//		//statements
//	}
	public static void main(String[] args) {
		int n=5;
		int fact=1;
		
		while(n>1) {
		fact=n*fact;
		n--;
		}
		System.out.println("The factorial of 5 is=  "+ fact);
	}
}
