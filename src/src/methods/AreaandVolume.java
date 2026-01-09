package src.methods;

public class AreaandVolume {
//	 Q> Find area and volume as :
//		   *    a> getArea :
//		   *       ->  pass l and b as parameters
//		   *       ->  calculate area
//		   *       ->  return area
//		   *       ->  call this method in main
//		   *       
//		   *   b> volume :
//		   *      -> pass area and h as param
//		   *      -> calculate volume
//		   *      -> print area
//		   *      -> print volume
//		   *      -> call this method in main    
	public static void main(String[] args) {
		int result1= area(2,4);
		System.out.println("The area is= "+ result1);
		int result2= volume(result1, 5);
		System.out.println("The volume is= "+ result2);
		
	}
static int area(int l, int b) {//void cannot return the number so we use int return type.
	
	int area= l*b;
	return area;
	
	}
static int volume(int area, int h) {
	int volume = area *h;
	return volume;
}
}
