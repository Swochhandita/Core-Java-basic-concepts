package src.constructor;

public class Rectangle {
//	Write a program to print the area of two rectangles having sides (4,5) and (5,8) respectively
//	by creating a class named 'Rectangle' with a method named 'Area' which returns theand
//	length and breadth passed as parameters to its constructor. 
	int length;
	int breadth;
Rectangle(int l, int b){
	length = l;
	breadth = b;
}

	int Area() {
		return length*breadth;
	}
	public static void main(String[] args) {
		Rectangle r1= new Rectangle(4,5);
		Rectangle r2= new Rectangle(5,8);
		r1.Area();
		r2.Area();
		System.out.println("The area of first rectangle is "+ r1.Area()+" and second is "+r2.Area());
		
	}
	}

