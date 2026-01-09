package src.ControlStatement.Selection;

public class IfElseTest {
//It is used to check exactly two conditions.
// #Syntax
//	if(condition) {
//		statement;
//	}
//	else(condition){
//		statement;
//	}
	public static void main(String[] args) {
		int a=90;
		if(a<0){
			System.out.println("The number "+ a +" is negative");
			
		}
		else{
			System.out.println("The number "+a+" is positive");
		}
	}
}
