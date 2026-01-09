package src.methods;

public class MethodTest {
//------Method-------
//#Used for cod reusability.
//#lines or block of code which is use to perform some specific task in a program is known as method.
//#syntax:
//	return_type method_name(arg1, arg2,......,argn) {
//	//statements
//}
//#return_type:
//	a. void : no value(result) return from method.
//	b. non_void: value(result) return from method.
public static void main(String[] args) {
	add();
}
static void add() {
	int a= 34;
	int b= 56;
	int c= a+b;
	System.out.println("Total sum="+ c);
}
}

