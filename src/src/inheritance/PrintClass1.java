package src.inheritance;

public class PrintClass1 {
//	Create a class with a method that prints "This is parent class" and its subclass with another 
//	method that prints "This is child class". Now, create an object for each of the class and call 
//	1 - method of parent class by object of parent class 
//	2 - method of child class by object of child class 
//	3 - method of parent class by object of child class(For this we can use super as well)
	void Print() {// of we declare parent class private then we can't access its method.
		System.out.println("This is the Parent class.");
	}
}
