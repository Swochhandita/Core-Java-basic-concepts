package src.inheritance;

public class RectangleSquareTest {
public static void main(String[] args) {
	Rectangle r= new Rectangle(2,4);
	
	r.printArea();
	r.printPerimeter();
	
	Square arr[]= new Square[10];
	for (int i=0;i<arr.length;i++) {
		Square s= new Square(i);
		s.printArea();
		s.printPerimeter();
		arr[i]=s;
	}
}
}
