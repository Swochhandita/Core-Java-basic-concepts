package src.oops;

public class Area {
	int length;
	int breadth;

	void setDim(int l, int b) {
	 	length = l;
		breadth = b;

	}

	void getArea() {

		int area = length * breadth;
		System.out.println("The area of the rectangle is= " + area);

	}
}
