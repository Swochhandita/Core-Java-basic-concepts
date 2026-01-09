package src.constructor;

public class Triangle {
//	Write a program to print the area and perimeter of a triangle having sides of 3, 4 and 
//	5 units by creating a class named 'Triangle' without any parameter in its constructor.Also
//	Write a program to print the area and perimeter of a triangle having sides of 3, 4 and 5 
//	units by creating a class named 'Triangle' with constructor having the three sides as its parameters.
int a;
int b;
int c;
double area;
double s;
double perimeter;
//Triangle(){
//	a=2;
//	b=2;
//	c=2;
//}
Triangle(int p, int q, int r){
	a=p;
	b=q;
	c=r;
}

void printAreaPerimeter() {
	s= (a+b+c)/2;
	area=Math.sqrt(s*(s-a)*(s-b)*(s-c));
	perimeter= a+b+c;
	System.out.println("The area is= "+area);
	System.out.println("The perimeter is= "+perimeter);
	
}
public static void main(String[] args) {
Triangle t= new Triangle(3,4,5);
	t.printAreaPerimeter();
	
}

	}
