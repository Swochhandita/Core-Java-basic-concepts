package src.oops;

public class AddDistanceTest {
public static void main(String[] args) {
	AddDistance d1= new AddDistance();
	AddDistance d2= new AddDistance();
	AddDistance result= new AddDistance();
	d1.feet= 3;
	d1.inch= 6;
	d2.feet= 7;
	d2.inch= 9;
	result.feet= d1.feet+ d2.feet;
	result.inch= d1.inch+ d2.inch;
	if(result.inch>=12) {
		result.feet+=result.inch/12;
		result.inch+=result.inch%12;
	}
	int totalfeet= result.feet;
	int totalinch= result.inch;
	System.out.println("The sum of the two distances with feet and inch is= "+totalfeet+" feet"+ " "+totalinch+" "+" inch");
}
}
